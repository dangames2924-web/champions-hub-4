package com.champions;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Shopping em cupula. Centro (cx,cy,cz); cy = nivel dos pes; piso no bloco cy-1.
 * Coordenadas "d*" sao relativas ao centro. Entrada a LESTE (campo rural), saida ao NORTE (corredor ate o estadio).
 */
final class Mall {
    static final int R = 48;      // raio da cupula
    static final int H = 28;      // altura da cupula

    private final ServerLevel lv;
    private final MinecraftServer server;
    private final int cx, cy, cz;
    private final int stadiumDz;  // z do centro do estadio em relacao ao centro do shopping (negativo)
    private final Map<String, BlockState> cache = new HashMap<>();

    Mall(MinecraftServer server, ServerLevel lv, int cx, int cy, int cz, int stadiumDz) {
        this.server = server;
        this.lv = lv;
        this.cx = cx;
        this.cy = cy;
        this.cz = cz;
        this.stadiumDz = stadiumDz;
    }

    private BlockState bs(String id) {
        return cache.computeIfAbsent(id, k -> BuiltInRegistries.BLOCK.get(ResourceLocation.tryParse("minecraft:" + k)).defaultBlockState());
    }

    private BlockPos pos(int dx, int dy, int dz) { return new BlockPos(cx + dx, cy + dy, cz + dz); }

    private void set(int dx, int dy, int dz, String id) { lv.setBlock(pos(dx, dy, dz), bs(id), 2); }

    private void setIfAir(int dx, int dy, int dz, String id) {
        BlockPos p = pos(dx, dy, dz);
        if (lv.getBlockState(p).isAir()) lv.setBlock(p, bs(id), 2);
    }

    List<Runnable> tasks() {
        List<Runnable> t = new ArrayList<>();
        for (int dz = -R - 1; dz <= R + 1; dz++) { final int z = dz; t.add(() -> baseRow(z)); }
        for (int dz = -R - 1; dz <= R + 1; dz++) { final int z = dz; t.add(() -> clearRow(z)); }
        for (int dz = -R; dz <= R; dz++) { final int z = dz; t.add(() -> domeRow(z)); }
        t.add(this::corridor);
        t.add(this::pads);
        t.add(this::screen);
        t.add(this::terminals);
        return t;
    }

    // ---------- piso e fundacao ----------
    private String floor(int dx, int dz, double d) {
        if (d <= 7.5) {
            int r2 = dx * dx + dz * dz;
            if (r2 >= 40) return "black_concrete";
            if (r2 <= 3) return "white_concrete";
            if (r2 <= 8) return "black_concrete";
            return dz < 0 ? "red_concrete" : dz > 0 ? "white_concrete" : "black_concrete";
        }
        if (d <= 12.5) return "smooth_quartz";
        if (d <= 13.5) return "yellow_concrete";
        if (dx > 0 && Math.abs(dz) <= 3) return "light_gray_concrete";
        if (dz < 0 && Math.abs(dx) <= 3) return "light_gray_concrete";
        if (d >= R - 1) return "smooth_quartz";
        return ((dx + dz) & 1) == 0 ? "polished_andesite" : "smooth_stone";
    }

    private void baseRow(int dz) {
        for (int dx = -R - 1; dx <= R + 1; dx++) {
            double d = Math.hypot(dx, dz);
            if (d > R + 1) continue;
            for (int y = -6; y <= -2; y++) set(dx, y, dz, "stone_bricks");
            set(dx, -1, dz, d > R ? "smooth_quartz" : floor(dx, dz, d));
        }
    }

    private void clearRow(int dz) {
        for (int dx = -R - 1; dx <= R + 1; dx++) {
            if (Math.hypot(dx, dz) > R + 1) continue;
            for (int y = 0; y <= 7; y++) set(dx, y, dz, "air");
        }
    }

    // ---------- cupula ----------
    private void domeRow(int dz) {
        for (int dx = -R; dx <= R; dx++) {
            double d = Math.hypot(dx, dz);
            if (d > R) continue;
            int top = (int) Math.floor(H * Math.sqrt(Math.max(0, 1 - (d / R) * (d / R))));
            double d2 = d + 1;
            int next = d2 >= R ? 0 : (int) Math.floor(H * Math.sqrt(Math.max(0, 1 - (d2 / R) * (d2 / R))));
            double ang = Math.atan2(dz, dx) * 24 / (2 * Math.PI);
            boolean rib = d > 2 && Math.abs(ang - Math.round(ang)) * (2 * Math.PI * d / 24) < 0.9;
            for (int y = Math.max(0, next); y <= top; y++) {
                String id = (y <= 1 || rib || y % 12 == 0) ? "smooth_quartz" : "glass";
                if (dx > 0 && d >= R - 3 && Math.abs(dz) <= 6 && y <= 8) {          // entrada leste
                    if (Math.abs(dz) <= 4 && y <= 6) continue;
                    id = "smooth_quartz";
                }
                if (dz < 0 && d >= R - 3 && Math.abs(dx) <= 6 && y <= 8) {          // saida norte
                    if (Math.abs(dx) <= 4 && y <= 6) continue;
                    id = "smooth_quartz";
                }
                set(dx, y, dz, id);
            }
        }
    }

    // ---------- corredor coberto ate o estadio ----------
    private void corridor() {
        int zStart = stadiumDz + 14;          // borda interna do estadio (pista)
        int zEnd = -R + 4;                    // dentro da cupula
        for (int z = zStart; z <= zEnd; z++) {
            for (int x = -4; x <= 4; x++) {
                for (int y = 0; y <= 5; y++) set(x, y, z, "air");
                set(x, -1, z, "polished_blackstone");
                setIfAir(x, 6, z, "glass");
            }
            for (int y = 0; y <= 5; y++) { setIfAir(-5, y, z, "smooth_quartz"); setIfAir(5, y, z, "smooth_quartz"); }
            setIfAir(-5, 6, z, "smooth_quartz");
            setIfAir(5, 6, z, "smooth_quartz");
            if (z % 6 == 0) { set(-5, 4, z, "sea_lantern"); set(5, 4, z, "sea_lantern"); }
        }
    }

    // ---------- arenas dos NPCs ----------
    static final int[][] PADS = {{30, -12}, {23, -24}, {11, -31}, {-11, -31}};

    private void pads() {
        for (int[] p : PADS) {
            for (int x = -5; x <= 5; x++) {
                for (int z = -5; z <= 5; z++) {
                    double d = Math.hypot(x, z);
                    if (d <= 4.5) set(p[0] + x, -1, p[1] + z, d <= 1.5 ? "yellow_concrete" : ((x + z) & 1) == 0 ? "red_concrete" : "white_concrete");
                    else if (d <= 5.5) set(p[0] + x, -1, p[1] + z, "sea_lantern");
                }
            }
        }
    }

    // ---------- telao ----------
    private void screen() {
        int fz = 35;
        for (int x = -14; x <= 14; x++) {
            for (int y = 3; y <= 13; y++) {
                set(x, y, fz + 1, "black_concrete");
                boolean edge = x == -14 || x == 14 || y == 3 || y == 13;
                set(x, y, fz, edge ? "sea_lantern" : "black_concrete");
            }
        }
        for (int y = 0; y <= 2; y++) { set(-13, y, fz + 1, "smooth_quartz"); set(13, y, fz + 1, "smooth_quartz"); }
        server.execute(() -> {
            summonText(0, 9.5, fz - 0.6, 3.4, "telao", "[{\"text\":\"TEMPORADA\",\"color\":\"gold\",\"bold\":true}]");
            summonText(0, 5.2, fz - 0.6, 2.0, "board", "[{\"text\":\"TOP 5 DO MÊS\",\"color\":\"gold\",\"bold\":true}]");
        });
    }

    // ---------- terminais ----------
    private void terminals() {
        terminal(-22, 18, "t_items", "LOJA DE ITENS", "Bolas, curas, itens de batalha e treino", "cobblemon:life_orb");
        terminal(-30, 0, "t_tm", "LOJA DE TMs", "Todos os golpes por tipo", "cobblemon:technical_machine");
        terminal(-22, -18, "t_mega", "LOJA DE MEGAS", "Keystone, pulseiras e Mega Stones", "mega_showdown:keystone");
        terminal(22, 18, "t_heal", "CENTRO POKÉMON", "Cura grátis da equipe", "minecraft:golden_apple");
        terminal(0, 24, "t_rank", "MEU RANK", "Veja seu rank e a temporada", "minecraft:nether_star");
        for (int i = 0; i < PADS.length; i++) {
            terminal(PADS[i][0], PADS[i][1], "t_arena_" + (i + 1), "ARENA " + (i + 1), "Batalha contra NPC", "cobblemon:poke_ball");
        }
    }

    private void terminal(int dx, int dz, String id, String title, String sub, String icon) {
        for (int x = -2; x <= 2; x++) for (int z = -2; z <= 2; z++) {
            if (id.startsWith("t_arena")) continue;
            set(dx + x, -1, dz + z, "quartz_block");
        }
        set(dx, 0, dz, "quartz_pillar");
        set(dx, 1, dz, "quartz_pillar");
        set(dx, 2, dz, "chiseled_quartz_block");
        final double x = cx + dx + 0.5, z = cz + dz + 0.5, y0 = cy;
        server.execute(() -> {
            String tr = "transformation:{translation:[0f,0f,0f],left_rotation:[0f,0f,0f,1f],scale:[1.3f,1.3f,1.3f],right_rotation:[0f,0f,0f,1f]}";
            Util.cmd(server, String.format(Locale.ROOT,
                    "summon minecraft:item_display %.1f %.1f %.1f {Tags:[\"champ_hub\"],item:{id:\"%s\",count:1},item_display:\"ground\",billboard:\"center\",%s}",
                    x, y0 + 3.6, z, icon, tr));
            Util.cmd(server, String.format(Locale.ROOT,
                    "summon minecraft:text_display %.1f %.1f %.1f {Tags:[\"champ_hub\"],text:'[{\"text\":\"%s\",\"color\":\"gold\",\"bold\":true},{\"text\":\"\\\\n%s\",\"color\":\"gray\"}]',billboard:\"center\",transformation:{translation:[0f,0f,0f],left_rotation:[0f,0f,0f,1f],scale:[1.5f,1.5f,1.5f],right_rotation:[0f,0f,0f,1f]}}",
                    x, y0 + 4.9, z, title, sub));
            Util.cmd(server, String.format(Locale.ROOT,
                    "summon minecraft:interaction %.1f %.1f %.1f {Tags:[\"champ_hub\",\"champ_btn\",\"%s\"],width:1.6f,height:4.0f,response:1b}",
                    x, y0, z, id));
        });
    }

    private void summonText(double dx, double dy, double dz, double scale, String tag, String json) {
        Util.cmd(server, String.format(Locale.ROOT,
                "summon minecraft:text_display %.1f %.1f %.1f {Tags:[\"champ_hub\",\"%s\"],text:'%s',billboard:\"center\",transformation:{translation:[0f,0f,0f],left_rotation:[0f,0f,0f,1f],scale:[%.1ff,%.1ff,%.1ff],right_rotation:[0f,0f,0f,1f]}}",
                cx + dx + 0.5, cy + dy, cz + dz + 0.5, tag, json, scale, scale, scale));
    }

    /** Abre o caminho entre a entrada leste e o campo rural. */
    void fieldLink(int fieldDx) {
        for (int x = R - 6; x <= fieldDx - 40; x++) {
            for (int z = -3; z <= 3; z++) {
                for (int y = 0; y <= 4; y++) set(x, y, z, "air");
                set(x, -1, z, x < fieldDx - 46 ? "light_gray_concrete" : "dirt_path");
            }
        }
    }
}
