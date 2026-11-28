package com.champions;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.UUID;

/**
 * Escuta o fim das batalhas do Cobblemon por reflexao (sem depender do Cobblemon para compilar).
 * Vitoria/derrota contra NPC ou outro jogador gera VP e rank. Batalhas contra Pokemon selvagem sao ignoradas.
 * Se a API mudar de nome, o mod continua funcionando e voce pode usar /champions result.
 */
final class CobblemonHook {
    private CobblemonHook() { }

    private static volatile MinecraftServer current;
    private static boolean registered = false;

    static void release() { current = null; }

    static void register(MinecraftServer server) {
        current = server;
        if (registered) return;
        try {
            Class<?> events = Class.forName("com.cobblemon.mod.common.api.events.CobblemonEvents");
            Object instance = events.getField("INSTANCE").get(null);
            Object observable = events.getMethod("getBATTLE_VICTORY").invoke(instance);

            Class<?> prio = Class.forName("com.cobblemon.mod.common.api.Priority");
            Object normal = null;
            for (Object c : prio.getEnumConstants()) if (c.toString().equals("NORMAL")) normal = c;
            Class<?> fn = Class.forName("kotlin.jvm.functions.Function1");
            Object unit = Class.forName("kotlin.Unit").getField("INSTANCE").get(null);

            InvocationHandler h = (proxy, m, args) -> {
                if (m.getDeclaringClass() == Object.class) {
                    return switch (m.getName()) {
                        case "hashCode" -> System.identityHashCode(proxy);
                        case "equals" -> proxy == args[0];
                        default -> "ChampionsBattleHook";
                    };
                }
                try {
                    MinecraftServer s = current;
                    if (s != null) onVictory(s, args[0]);
                } catch (Throwable t) {
                    ChampionsMod.LOG.warn("Falha ao processar resultado de batalha", t);
                }
                return unit;
            };
            Object handler = Proxy.newProxyInstance(CobblemonHook.class.getClassLoader(), new Class<?>[]{fn}, h);

            Method sub = null;
            for (Method m : observable.getClass().getMethods()) {
                if (m.getName().equals("subscribe") && m.getParameterCount() == 2 && m.getParameterTypes()[0] == prio) sub = m;
            }
            if (sub == null) throw new IllegalStateException("metodo subscribe nao encontrado");
            sub.invoke(observable, normal, handler);
            registered = true;
            ChampionsMod.LOG.info("Hook de batalhas do Cobblemon ativo.");
        } catch (Throwable t) {
            ChampionsMod.LOG.warn("Nao consegui ligar o hook de batalhas do Cobblemon ({}). Use /champions result win|loss <jogador>.", t.toString());
        }
    }

    private static void onVictory(MinecraftServer s, Object event) throws Exception {
        List<?> winners = (List<?>) event.getClass().getMethod("getWinners").invoke(event);
        List<?> losers = (List<?>) event.getClass().getMethod("getLosers").invoke(event);
        if (allWild(winners) || allWild(losers)) return;
        s.execute(() -> {
            try {
                for (Object a : winners) {
                    ServerPlayer p = player(s, a);
                    if (p != null) ChampionsMod.recordResult(s, p, true);
                }
                for (Object a : losers) {
                    ServerPlayer p = player(s, a);
                    if (p != null) ChampionsMod.recordResult(s, p, false);
                }
            } catch (Throwable t) {
                ChampionsMod.LOG.warn("Falha ao registrar resultado", t);
            }
        });
    }

    private static boolean allWild(List<?> actors) {
        if (actors == null || actors.isEmpty()) return false;
        for (Object a : actors) if (!a.getClass().getSimpleName().equals("PokemonBattleActor")) return false;
        return true;
    }

    private static ServerPlayer player(MinecraftServer s, Object actor) throws Exception {
        Object u = actor.getClass().getMethod("getUuid").invoke(actor);
        return u instanceof UUID id ? s.getPlayerList().getPlayer(id) : null;
    }
}
