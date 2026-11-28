package com.champions;

import com.google.gson.Gson;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Ranking da temporada. 4 ranks x 4 sub-ranks = 16 niveis (Poke Ball 1 ... Master Ball 4).
 * Cada winsPerStep vitorias sobe 1 nivel; derrota nao rebaixa. Zera todo dia 1.
 */
public class Rank {
    public static class P {
        public String name = "?";
        public int wins = 0;
        public int losses = 0;
    }

    static class Data {
        String season = "";
        String start = "";   // primeiro mes (YYYY-MM): base da rotacao de formatos
        Map<String, P> players = new HashMap<>();
    }

    public static final String[] TIERS = {"Poké Ball", "Great Ball", "Ultra Ball", "Master Ball"};
    public static final int MAX_LEVEL = 15;

    private final Gson gson = new Gson();
    private final Path file;
    Data data = new Data();
    private boolean dirty = false;

    Rank(MinecraftServer server) {
        file = server.getWorldPath(LevelResource.ROOT).resolve("champions_rank.json");
        try {
            if (Files.exists(file)) {
                try (Reader r = Files.newBufferedReader(file)) {
                    Data d = gson.fromJson(r, Data.class);
                    if (d != null) data = d;
                }
            }
        } catch (Exception e) {
            ChampionsMod.LOG.error("Erro lendo champions_rank.json", e);
        }
    }

    private P get(UUID u, String name) {
        P p = data.players.computeIfAbsent(u.toString(), k -> new P());
        if (name != null) p.name = name;
        return p;
    }

    public int level(UUID u) {
        P p = data.players.get(u.toString());
        if (p == null) return 0;
        return Math.min(MAX_LEVEL, p.wins / Math.max(1, ChampionsMod.cfg.winsPerStep));
    }

    public static String levelName(int level) {
        return TIERS[level / 4] + " " + (level % 4 + 1);
    }

    /** "poke" | "great" | "ultra" | "master" para a dificuldade das arenas. */
    public String tierKey(UUID u) {
        return new String[]{"poke", "great", "ultra", "master"}[level(u) / 4];
    }

    public int wins(UUID u) {
        P p = data.players.get(u.toString());
        return p == null ? 0 : p.wins;
    }

    public int losses(UUID u) {
        P p = data.players.get(u.toString());
        return p == null ? 0 : p.losses;
    }

    /** Retorna true se subiu de nivel. */
    public boolean win(UUID u, String name) {
        int before = level(u);
        get(u, name).wins++;
        dirty = true;
        return level(u) > before;
    }

    public void loss(UUID u, String name) {
        get(u, name).losses++;
        dirty = true;
    }

    public void resetSeason(String newSeason) {
        for (P p : data.players.values()) { p.wins = 0; p.losses = 0; }
        data.season = newSeason;
        dirty = true;
    }

    public List<P> top(int n) {
        List<P> l = new ArrayList<>(data.players.values());
        l.removeIf(p -> p.wins == 0 && p.losses == 0);
        l.sort(Comparator.comparingInt((P p) -> -p.wins).thenComparingInt(p -> p.losses));
        return l.subList(0, Math.min(n, l.size()));
    }

    void save() {
        if (!dirty) return;
        try {
            Files.writeString(file, gson.toJson(data));
            dirty = false;
        } catch (Exception e) {
            ChampionsMod.LOG.error("Erro salvando champions_rank.json", e);
        }
    }

    void markDirty() { dirty = true; }
}
