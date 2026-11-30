package com.jerios.evilMinecraftFixes.hw;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import hostileworlds.ai.WorldDirectorMultiDim;
import org.spongepowered.asm.mixin.Unique;

import java.util.HashMap;
import java.util.Map;

public class HWServerTickHandler {

    @SubscribeEvent

    public void tickO(TickEvent.WorldTickEvent tickEvent) {
        if (!tickEvent.world.isRemote) {
            tickWorld(tickEvent.world.provider.dimensionId);
        }
    }

    @Unique
    private static Map<Integer, WorldDirectorMultiDim> DIM_ID_WD = new HashMap<>();

    public static WorldDirectorMultiDim getWorldDirectorFromDimension(int dimension) {
        if (!DIM_ID_WD.containsKey(dimension)) {
            DIM_ID_WD.put(dimension, new WorldDirectorMultiDim());
        }
        return DIM_ID_WD.get(dimension);
    }

    public void tickWorld(int dim) {
        if (dim == 0) {
            getWorldDirectorFromDimension(dim).onTick();
        }
    }


}
