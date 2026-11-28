package com.champions;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.UUID;

public class ChampionsMod implements ModInitializer {
    public static final String ID = "champions";
    public static final Logger LOG = LoggerFactory.getLogger(ID);

    public static Config cfg = new Config();
    public static Economy eco;
    public static Rank rank;
    public static Season season = new Season();
    public static Spawner spawner = new Spawner();
    public static Catalog catalog = new Catalog();
    public static Builder builder;
    private static int ticks = 0;

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            cfg = Config.load();
            eco = new Economy(server);
            rank = new Rank(server);
            spawner = new Spawner();
            season = new Season();
            season.load();
            catalog = new Catalog();
            catalog.load();
            Util.cmd(server, "scoreboard objectives add champions dummy");
            builder = new Builder(server);
            CobblemonHook.register(server);
            LOG.info("Champions Hub 2.0 carregado.");
        });
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> {
            if (eco != null) eco.save();
            if (rank != null) rank.save();
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> CobblemonHook.release());
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            if (eco != null) eco.welcome(handler.getPlayer());
        });
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (builder == null || eco == null) return;
            builder.tick(server);
            ticks++;
            if (ticks % 20 == 0) {
                season.tickSecond(server);
                spawner.tickSecond(server);
            }
            if (ticks % 1200 == 0) { eco.save(); rank.save(); }
        });
        UseEntityCallback.EVENT.register(ChampionsMod::onUse);
        registerCommands();
    }

    // ---------- resultado de batalha ----------
    public static void recordResult(MinecraftServer s, ServerPlayer p, boolean win) {
        UUID u = p.getUUID();
        String name = p.getScoreboardName();
        if (win) {
            boolean up = rank.win(u, name);
            eco.add(u, cfg.winVp);
            Util.msg(p, "★ Vitória! +" + cfg.winVp + " VP · Rank: " + Rank.levelName(rank.level(u)) + (up ? "  ⬆ VOCÊ SUBIU DE RANK!" : ""), ChatFormatting.GOLD);
        } else {
            rank.loss(u, name);
            eco.add(u, cfg.lossVp);
            Util.msg(p, "Derrota. +" + cfg.lossVp + " VP · Rank: " + Rank.levelName(rank.level(u)), ChatFormatting.YELLOW);
        }
        Util.bar(p, "Saldo: " + eco.get(u) + " VP");
    }

    private static void showRank(ServerPlayer p) {
        UUID u = p.getUUID();
        int lvl = rank.level(u);
        int step = Math.max(1, cfg.winsPerStep);
        String next = lvl >= Rank.MAX_LEVEL ? "rank máximo!" : "faltam " + (step - rank.wins(u) % step) + " vitória(s) para " + Rank.levelName(lvl + 1);
        Util.msg(p, "Rank: " + Rank.levelName(lvl) + " · " + rank.wins(u) + " vitórias · " + rank.losses(u) + " derrotas · " + next, ChatFormatting.AQUA);
        Util.msg(p, "Temporada " + rank.data.season + " · o rank reinicia em " + season.countdown() + " (VP e Pokémon são mantidos).", ChatFormatting.GRAY);
    }

    private static void arena(MinecraftServer s, ServerPlayer p, int n) {
        if (!builder.ready()) return;
        String cmd = cfg.npcCommands.get(rank.tierKey(p.getUUID()));
        if (cmd == null || cmd.isBlank()) {
            Util.msg(p, "Arena " + n + ": nenhum NPC configurado para o seu rank (" + rank.tierKey(p.getUUID()) + "). Edite npcCommands em config/champions.json.", ChatFormatting.YELLOW);
            return;
        }
        int[] pos = builder.padPos(n - 1);
        cmd = cmd.replace("{player}", p.getScoreboardName()).replace("{x}", String.valueOf(pos[0]))
                 .replace("{y}", String.valueOf(pos[1])).replace("{z}", String.valueOf(pos[2]));
        if (!Util.cmd(s, cmd)) Util.msg(p, "✖ Não foi possível iniciar a batalha (verifique o comando em npcCommands).", ChatFormatting.RED);
    }

    private static void openNode(ServerPlayer p, String id) {
        Catalog.Node n = catalog.find(id);
        if (n == null) { Util.msg(p, "Loja indisponível: " + id, ChatFormatting.RED); return; }
        ShopMenu.open(p, n, 0, new ArrayList<>());
    }

    private static InteractionResult onUse(Player p, Level w, InteractionHand hand, Entity e, EntityHitResult hit) {
        if (e.getType() != EntityType.INTERACTION || !e.getTags().contains("champ_btn")) return InteractionResult.PASS;
        if (w.isClientSide() || hand != InteractionHand.MAIN_HAND || !(p instanceof ServerPlayer sp)) return InteractionResult.SUCCESS;
        MinecraftServer s = sp.getServer();
        if (s == null || eco == null) return InteractionResult.SUCCESS;
        for (String t : e.getTags()) {
            switch (t) {
                case "t_items" -> { openNode(sp, "items"); return InteractionResult.SUCCESS; }
                case "t_tm" -> { openNode(sp, "tm"); return InteractionResult.SUCCESS; }
                case "t_mega" -> { openNode(sp, "mega"); return InteractionResult.SUCCESS; }
                case "t_heal" -> { Shop.heal(s, sp); return InteractionResult.SUCCESS; }
                case "t_rank" -> { showRank(sp); return InteractionResult.SUCCESS; }
                default -> {
                    if (t.startsWith("t_arena_")) {
                        try { arena(s, sp, Integer.parseInt(t.substring(8))); } catch (NumberFormatException ignored) { }
                        return InteractionResult.SUCCESS;
                    }
                }
            }
        }
        return InteractionResult.SUCCESS;
    }

    // ---------- comandos ----------
    private static void registerCommands() {
        CommandRegistrationCallback.EVENT.register((dispatcher, access, env) -> {
            dispatcher.register(Commands.literal("vp")
                .executes(c -> {
                    ServerPlayer p = c.getSource().getPlayerOrException();
                    Util.msg(p, "Seu saldo: " + eco.get(p.getUUID()) + " VP", ChatFormatting.GOLD);
                    return 1;
                })
                .then(Commands.literal("add").requires(s -> s.hasPermission(2))
                    .then(Commands.argument("player", EntityArgument.player())
                        .then(Commands.argument("amount", IntegerArgumentType.integer())
                            .executes(c -> {
                                ServerPlayer t = EntityArgument.getPlayer(c, "player");
                                eco.add(t.getUUID(), IntegerArgumentType.getInteger(c, "amount"));
                                Util.msg(t, "Seu saldo: " + eco.get(t.getUUID()) + " VP", ChatFormatting.GOLD);
                                return 1;
                            }))))
                .then(Commands.literal("set").requires(s -> s.hasPermission(2))
                    .then(Commands.argument("player", EntityArgument.player())
                        .then(Commands.argument("amount", IntegerArgumentType.integer(0))
                            .executes(c -> {
                                ServerPlayer t = EntityArgument.getPlayer(c, "player");
                                eco.set(t.getUUID(), IntegerArgumentType.getInteger(c, "amount"));
                                Util.msg(t, "Seu saldo: " + eco.get(t.getUUID()) + " VP", ChatFormatting.GOLD);
                                return 1;
                            })))));

            dispatcher.register(Commands.literal("rank").executes(c -> {
                showRank(c.getSource().getPlayerOrException());
                return 1;
            }));

            dispatcher.register(Commands.literal("formato").executes(c -> {
                ServerPlayer p = c.getSource().getPlayerOrException();
                Season.Fmt f = season.current();
                Util.msg(p, "Formato do mês: " + (f == null ? "-" : f.name), ChatFormatting.AQUA);
                if (f != null && f.rules != null) Util.msg(p, f.rules, ChatFormatting.GRAY);
                Util.msg(p, "Espécies no campo neste mês: " + season.wildPool().size() + " · próximo reinício em " + season.countdown(), ChatFormatting.GRAY);
                return 1;
            }));

            dispatcher.register(Commands.literal("champions").requires(s -> s.hasPermission(2))
                .then(Commands.literal("build").executes(c -> {
                    builder.rebuildAt(c.getSource().getServer(), c.getSource().getPlayerOrException());
                    return 1;
                }))
                .then(Commands.literal("reload").executes(c -> {
                    cfg = Config.load();
                    season.load();
                    catalog.load();
                    return 1;
                }))
                .then(Commands.literal("result")
                    .then(Commands.argument("resultado", StringArgumentType.word())
                        .then(Commands.argument("player", EntityArgument.player())
                            .executes(c -> {
                                String r = StringArgumentType.getString(c, "resultado");
                                recordResult(c.getSource().getServer(), EntityArgument.getPlayer(c, "player"), r.equals("win"));
                                return 1;
                            })))));
        });
    }
}
