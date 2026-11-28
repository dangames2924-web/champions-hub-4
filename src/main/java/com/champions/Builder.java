package com.champions;

import com.google.gson.Gson;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.LevelResource;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;

/**
 * Constroi o mundo aos poucos (20 ms por tick) para nao travar o jogo:
 * estadio (funcoes) -> cupula do shopping (Java) -> campo rural (funcoes) -> ligacoes.
 * Os chunks da area sao carregados a forca antes de construir, entao nada falha por "area nao carregada".
 */
final class Builder {
    static class WS {
        boolean anchored = false;
        boolean done = false;
        int ax, ay, az;
    }

    // posicao do shopping e do campo em relacao ao centro do estadio
    static final int MALL_DZ = 110;
    static final int FIELD_DX = 105;

    private final Path file;
    private WS ws = new WS();
    private final ArrayDeque<Runnable> queue = new ArrayDeque<>();
    private boolean planned = false;
    private int tc = 0;

    Builder(MinecraftServer s) {
        file = s.getWorldPath(LevelResource.ROOT).resolve("champions_world.json");
        try {
            if (Files.exists(file)) {
                try (Reader r = Files.newBufferedReader(file)) {
                    WS w = new Gson().fromJson(r, WS.class);
                    if (w != null) ws = w;
                }
            }
        } catch (Exception e) {
            ChampionsMod.LOG.error("Erro lendo champions_world.json", e);
        }
        if (ws.done) activateField();
    }

    private void save() {
        try { Files.writeString(file, new Gson().toJson(ws)); } catch (Exception e) { ChampionsMod.LOG.error("Erro salvando champions_world.json", e); }
    }

    private void activateField() {
        ChampionsMod.spawner.setField(ws.ax + FIELD_DX, ws.ay, ws.az + MALL_DZ);
    }

    boolean ready() { return ws.done; }

    /** Centro de uma arena (indice 0..3) em coordenadas do mundo. */
    int[] padPos(int i) {
        return new int[]{ws.ax + Mall.PADS[i][0], ws.ay, ws.az + MALL_DZ + Mall.PADS[i][1]};
    }

    void rebuildAt(MinecraftServer s, ServerPlayer p) {
        BlockPos b = p.blockPosition();
        queue.clear();
        ws = new WS();
        ws.anchored = true;
        ws.ax = b.getX(); ws.ay = b.getY(); ws.az = b.getZ();
        save();
        planned = false;
        plan(s);
    }

    void tick(MinecraftServer s) {
        if (!queue.isEmpty()) {
            long t0 = System.nanoTime();
            do {
                try { queue.poll().run(); } catch (Throwable t) { ChampionsMod.LOG.error("Erro em tarefa de construcao", t); }
            } while (!queue.isEmpty() && System.nanoTime() - t0 < 25_000_000L);
            return;
        }
        if (ws.done || !ChampionsMod.cfg.autoBuild) return;
        if (++tc % 20 != 0) return;
        if (!ws.anchored) {
            for (ServerPlayer p : s.getPlayerList().getPlayers()) {
                if (p.onGround()) {
                    BlockPos b = p.blockPosition();
                    ws.ax = b.getX(); ws.ay = b.getY(); ws.az = b.getZ();
                    ws.anchored = true;
                    save();
                    break;
                }
            }
            if (!ws.anchored) return;
        }
        if (!planned) plan(s);
    }

    private void say(MinecraftServer s, String text) {
        s.getPlayerList().broadcastSystemMessage(Component.literal(text).withStyle(ChatFormatting.YELLOW), false);
    }

    private void plan(MinecraftServer s) {
        planned = true;
        final ServerLevel lv = s.overworld();
        final int ax = ws.ax, ay = ws.ay, az = ws.az;
        final int x0 = (ax - 62) >> 4, x1 = (ax + 158) >> 4, z0 = (az - 52) >> 4, z1 = (az + 162) >> 4;

        queue.add(() -> say(s, "Construindo o Champions: carregando a área... (pode levar alguns minutos)"));
        for (int cx = x0; cx <= x1; cx++) {
            for (int cz = z0; cz <= z1; cz++) {
                final int fx = cx, fz = cz;
                queue.add(() -> { lv.setChunkForced(fx, fz, true); lv.getChunk(fx, fz); });
            }
        }
        queue.add(() -> Util.cmd(s, "scoreboard objectives add champions dummy"));
        queue.add(() -> say(s, "Construindo o estádio..."));
        queue.add(() -> Util.cmd(s, "execute positioned " + ax + " " + ay + " " + az + " run function stadium:build_all"));
        queue.add(() -> say(s, "Construindo o shopping..."));
        Mall mall = new Mall(s, lv, ax, ay, az + MALL_DZ, -MALL_DZ);
        queue.addAll(mall.tasks());
        queue.add(() -> say(s, "Construindo o campo rural..."));
        queue.add(() -> Util.cmd(s, "execute positioned " + (ax + FIELD_DX) + " " + ay + " " + (az + MALL_DZ) + " run function champions:field_build"));
        queue.add(() -> mall.fieldLink(FIELD_DX));
        for (int cx = x0; cx <= x1; cx++) {
            for (int cz = z0; cz <= z1; cz++) {
                final int fx = cx, fz = cz;
                queue.add(() -> lv.setChunkForced(fx, fz, false));
            }
        }
        queue.add(() -> {
            ws.done = true;
            save();
            activateField();
            s.getPlayerList().broadcastSystemMessage(Component.literal("★ Champions construído! Estádio, shopping e campo rural prontos.").withStyle(ChatFormatting.GOLD), false);
        });
    }
}
