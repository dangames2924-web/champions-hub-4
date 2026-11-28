package com.champions;

import com.google.gson.Gson;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.server.MinecraftServer;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** Temporada mensal: reset do rank no dia 1, formato do mes (em loop), telao e quadro de ranking. */
public class Season {
    public static class Fmt {
        public String id;
        public String name;
        public String rules;
        public List<String> species = new ArrayList<>();   // vazio = usa a lista padrao do campo
    }

    static class Root {
        List<Fmt> formats = new ArrayList<>();
        List<String> wildDefault = new ArrayList<>();
    }

    public List<Fmt> formats = new ArrayList<>();
    public List<String> wildDefault = new ArrayList<>();
    private int sec = 0;

    void load() {
        try {
            Path p = Util.configFile("champions_formats.json", "/champions_defaults/formats.json");
            try (Reader r = Files.newBufferedReader(p)) {
                Root root = new Gson().fromJson(r, Root.class);
                if (root != null) {
                    formats = root.formats;
                    wildDefault = root.wildDefault;
                }
            }
        } catch (Exception e) {
            ChampionsMod.LOG.error("Erro lendo champions_formats.json", e);
        }
    }

    public Fmt current() {
        if (formats == null || formats.isEmpty()) return null;
        String start = ChampionsMod.rank.data.start;
        long months = 0;
        try { months = YearMonth.parse(start).until(YearMonth.now(), ChronoUnit.MONTHS); } catch (Exception ignored) { }
        return formats.get((int) Math.floorMod(months, (long) formats.size()));
    }

    /** Especies que podem aparecer no campo neste mes. */
    public List<String> wildPool() {
        Fmt f = current();
        if (f != null && f.species != null && !f.species.isEmpty()) return f.species;
        return wildDefault;
    }

    public String countdown() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime next = LocalDate.now().plusMonths(1).withDayOfMonth(1).atStartOfDay();
        Duration d = Duration.between(now, next);
        long days = d.toDays();
        long h = d.toHours() % 24, m = d.toMinutes() % 60, s = d.getSeconds() % 60;
        return String.format("%dd %02d:%02d:%02d", days, h, m, s);
    }

    void tickSecond(MinecraftServer s) {
        sec++;
        Rank rank = ChampionsMod.rank;
        String ym = YearMonth.now().toString();
        if (rank.data.start == null || rank.data.start.isEmpty()) { rank.data.start = ym; rank.markDirty(); }
        if (!ym.equals(rank.data.season)) {
            boolean first = rank.data.season == null || rank.data.season.isEmpty();
            if (first) { rank.data.season = ym; rank.markDirty(); }
            else {
                rank.resetSeason(ym);
                Fmt f = current();
                s.getPlayerList().broadcastSystemMessage(Component.literal("★ Nova temporada " + ym + "! Rank reiniciado (seus Pokémon e VP foram mantidos)."
                        + (f != null ? " Formato do mês: " + f.name : "")).withStyle(ChatFormatting.GOLD), false);
            }
        }
        updateTelao(s);
        if (sec % 10 == 0) updateBoard(s);
    }

    void updateTelao(MinecraftServer s) {
        Fmt f = current();
        String name = f == null ? "-" : Util.esc(f.name);
        String rules = f == null || f.rules == null ? "" : Util.esc(f.rules);
        if (rules.length() > 70) rules = rules.substring(0, 67) + "...";
        String txt = "[{\"text\":\"TEMPORADA " + ChampionsMod.rank.data.season + "\",\"color\":\"gold\",\"bold\":true},"
                + "{\"text\":\"\\\\nO rank reinicia em \",\"color\":\"gray\"},{\"text\":\"" + countdown() + "\",\"color\":\"yellow\"},"
                + "{\"text\":\"\\\\nFormato do mês: \",\"color\":\"gray\"},{\"text\":\"" + name + "\",\"color\":\"aqua\",\"bold\":true},"
                + "{\"text\":\"\\\\n" + rules + "\",\"color\":\"dark_gray\"}]";
        Util.cmd(s, "data modify entity @e[type=minecraft:text_display,tag=telao,limit=1] text set value '" + txt + "'");
    }

    void updateBoard(MinecraftServer s) {
        StringBuilder sb = new StringBuilder("[{\"text\":\"TOP 5 DO MÊS\",\"color\":\"gold\",\"bold\":true}");
        List<Rank.P> top = ChampionsMod.rank.top(5);
        if (top.isEmpty()) sb.append(",{\"text\":\"\\\\nNinguém pontuou ainda\",\"color\":\"gray\"}");
        int i = 1;
        for (Rank.P p : top) {
            int lvl = Math.min(Rank.MAX_LEVEL, p.wins / Math.max(1, ChampionsMod.cfg.winsPerStep));
            sb.append(",{\"text\":\"\\\\n").append(i++).append(". ").append(Util.esc(p.name)).append(" · ")
              .append(Rank.levelName(lvl)).append(" (").append(p.wins).append(" vitórias)\",\"color\":\"white\"}");
        }
        sb.append("]");
        Util.cmd(s, "data modify entity @e[type=minecraft:text_display,tag=board,limit=1] text set value '" + sb + "'");
    }
}
