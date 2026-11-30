package com.jerios.evilMinecraftFixes.mixins.late.zombieAwareness;

import ZombieAwareness.ZAEventHandlerFML;
import ZombieAwareness.ZombieAwareness;
import ZombieAwareness.config.ZAConfig;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;


import ZombieAwareness.ZAUtil;

@Mixin(ZAEventHandlerFML.class)
public class MixinZAEventHandlerFML {


    /**
     * @author Jerios
     * @reason Redirect to World Ticker Instead
     */
    @Overwrite(remap = false)
    @SubscribeEvent
    public void tickServer(TickEvent.ServerTickEvent event) {

    }

    @SubscribeEvent
    public void tickPlayer(TickEvent.PlayerTickEvent event) {
        if (event.player.worldObj.isRemote || event.phase == TickEvent.Phase.END) return;

        if (event.player.worldObj.getTotalWorldTime() % ZAConfig.tickRatePlayerLoop == 0) {
            ZAUtil.playerTick(event.player);
        }

    }

    @SubscribeEvent
    public void tickWorld(TickEvent.WorldTickEvent event) {
        if (event.world.isRemote || event.phase == TickEvent.Phase.END) return;

        ZombieAwareness.instance.worldTick(event.world);
    }

}
