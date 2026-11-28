package com.champions;

import net.minecraft.ChatFormatting;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

/** Compras e acoes das estacoes. Se o comando/item falhar, o VP nao e cobrado. */
final class Shop {
    private Shop() { }

    static void buy(MinecraftServer s, ServerPlayer p, Catalog.Entry e) {
        String label = e.label == null ? String.valueOf(e.item) : e.label;
        if (ChampionsMod.eco.get(p.getUUID()) < e.cost) {
            Util.msg(p, "✖ VP insuficiente para " + label + " (" + e.cost + " VP).", ChatFormatting.RED);
            return;
        }
        boolean ok;
        if (e.cmd != null) {
            String cmd = e.cmd.replace("{player}", p.getScoreboardName());
            ok = e.asPlayer ? Util.asPlayer(s, p, cmd) : Util.cmd(s, cmd);
        } else {
            ok = Util.cmd(s, "give " + p.getScoreboardName() + " " + e.item + " " + e.count);
        }
        if (!ok) {
            Util.msg(p, "✖ " + label + " indisponível nesta versão (VP não cobrado).", ChatFormatting.RED);
            return;
        }
        ChampionsMod.eco.spend(p.getUUID(), e.cost);
        Util.msg(p, "✔ " + label + (e.cost > 0 ? " · -" + e.cost + " VP" : ""), ChatFormatting.GREEN);
        Util.bar(p, "Saldo: " + ChampionsMod.eco.get(p.getUUID()) + " VP");
        p.playNotifySound(SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 0.6f, 1.3f);
    }

    static void heal(MinecraftServer s, ServerPlayer p) {
        if (Util.asPlayer(s, p, "healpokemon")) {
            Util.msg(p, "✔ Sua equipe foi curada!", ChatFormatting.GREEN);
            p.playNotifySound(SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 0.6f, 1.3f);
        } else {
            Util.msg(p, "✖ Não foi possível curar agora (em batalha?).", ChatFormatting.RED);
        }
    }
}
