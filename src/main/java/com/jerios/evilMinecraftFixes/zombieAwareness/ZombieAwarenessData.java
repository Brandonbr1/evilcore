package com.jerios.evilMinecraftFixes.zombieAwareness;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;

import java.util.HashMap;
import java.util.Map;

public class ZombieAwarenessData {

    public long lastWorldTime;
    public int lastZombieCount;
    public int lastMobsCountSurface;
    public int lastMobsCountCaves;
    public long lastSpawnTime;
    public long lastSpawnSysTime;


    private static final Int2ObjectOpenHashMap<ZombieAwarenessData> DATA = new Int2ObjectOpenHashMap<>();


    public static ZombieAwarenessData getDataWorld(int dimension) {
        if (!DATA.containsKey(dimension)) {
            DATA.put(dimension, new ZombieAwarenessData());
        }
        return DATA.get(dimension);
    }


}
