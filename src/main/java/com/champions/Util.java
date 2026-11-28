package com.champions;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

final class Util {
    private Util() { }

    static boolean ok(MinecraftServer s, CommandSourceStack src, String cmd) {
        try {
            // No 1.21.1, /function nao roda com dispatcher.execute: precisa passar pelo executor do jogo.
            if (cmd.startsWith("function ") || cmd.contains(" run function ")) {
                ChampionsMod.LOG.info("Executando funcao: {}", cmd);
                s.getCommands().performPrefixedCommand(src, cmd);
                return true;
            }
            s.getCommands().getDispatcher().execute(cmd, src);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /** Comando silencioso com permissao maxima, executado pelo servidor. */
    static boolean cmd(MinecraftServer s, String cmd) {
        return ok(s, s.createCommandSourceStack().withSuppressedOutput(), cmd);
    }

    static boolean asPlayer(MinecraftServer s, ServerPlayer p, String cmd) {
        return ok(s, p.createCommandSourceStack().withPermission(4).withSuppressedOutput(), cmd);
    }

    static void msg(ServerPlayer p, String text, ChatFormatting color) {
        p.displayClientMessage(Component.literal(text).withStyle(color), false);
    }

    static void bar(ServerPlayer p, String text) {
        p.displayClientMessage(Component.literal(text).withStyle(ChatFormatting.GOLD), true);
    }

    static Path configFile(String name, String resource) throws IOException {
        Path p = FabricLoader.getInstance().getConfigDir().resolve(name);
        if (!Files.exists(p)) {
            try (InputStream in = ChampionsMod.class.getResourceAsStream(resource)) {
                if (in == null) throw new IOException("Recurso nao encontrado: " + resource);
                Files.copy(in, p);
            }
        }
        return p;
    }

    /** Texto seguro para dentro de JSON/SNBT entre aspas simples. */
    static String esc(String s) {
        return s.replace("\\", "").replace("\"", "").replace("'", "");
    }
}
