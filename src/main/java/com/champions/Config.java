package com.champions;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

/** config/champions.json (criado na primeira execucao). */
public class Config {
    public boolean autoBuild = true;        // constroi estadio, shopping e campo sozinho
    public int startVp = 3000;
    public int winVp = 750;
    public int lossVp = 350;
    public int winsPerStep = 3;             // vitorias para subir 1 sub-rank
    public int wildMax = 13;                // Pokemon selvagens simultaneos no campo
    public int wildIntervalSeconds = 10;
    public int wildLevelMin = 15;
    public int wildLevelMax = 40;
    // Comando que inicia a batalha com NPC em cada arena. Placeholders: {player} {x} {y} {z}
    public Map<String, String> npcCommands = new LinkedHashMap<>();

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public Config() {
        npcCommands.put("poke", "");
        npcCommands.put("great", "");
        npcCommands.put("ultra", "");
        npcCommands.put("master", "");
    }

    public static Config load() {
        Path p = FabricLoader.getInstance().getConfigDir().resolve("champions.json");
        try {
            if (Files.exists(p)) {
                try (Reader r = Files.newBufferedReader(p)) {
                    Config c = GSON.fromJson(r, Config.class);
                    if (c != null) return c;
                }
            }
            Config c = new Config();
            Files.writeString(p, GSON.toJson(c));
            return c;
        } catch (Exception e) {
            ChampionsMod.LOG.error("Erro lendo config", e);
            return new Config();
        }
    }
}
