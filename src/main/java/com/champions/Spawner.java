package com.champions;

import net.minecraft.server.MinecraftServer;

import java.util.List;
import java.util.Random;

/** Faz nascer Pokemon selvagens no campo rural (unica fonte de Pokemon), usando a lista do mes. */
public class Spawner {
    private final Random rnd = new Random();
    private int t = 0;
    int fx, fy, fz;
    boolean active = false;

    void setField(int x, int y, int z) { fx = x; fy = y; fz = z; active = true; }

    void tickSecond(MinecraftServer s) {
        if (!active) return;
        Config c = ChampionsMod.cfg;
        if (++t < Math.max(1, c.wildIntervalSeconds)) return;
        t = 0;
        List<String> pool = ChampionsMod.season.wildPool();
        if (pool == null || pool.isEmpty()) return;
        Util.cmd(s, "execute positioned " + fx + " " + fy + " " + fz
                + " store result score #n champions if entity @e[type=cobblemon:pokemon,distance=..60]");
        String species = pool.get(rnd.nextInt(pool.size()));
        int sx = fx - 34 + rnd.nextInt(69), sz = fz - 30 + rnd.nextInt(61);
        int lvl = c.wildLevelMin + rnd.nextInt(Math.max(1, c.wildLevelMax - c.wildLevelMin + 1));
        Util.cmd(s, "execute if score #n champions matches ..." + (c.wildMax - 1)
                + " positioned " + fx + " " + fy + " " + fz + " if entity @a[distance=..110]"
                + " positioned " + sx + " " + fy + " " + sz
                + " run spawnpokemonat ~ ~ ~ " + species + " level=" + lvl);
    }
}
