package com.jerios.evilMinecraftFixes.mixins.late.hw;

import com.jerios.evilMinecraftFixes.ducks.IHW;
import com.jerios.evilMinecraftFixes.zombieAwareness.ZombieAwarenessData;
import hostileworlds.ServerTickHandler;
import hostileworlds.ai.WorldDirectorMultiDim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.HashMap;
import java.util.Map;

@Mixin(ServerTickHandler.class)
public class MixinServerTickHandler {


  //  public static WorldDirectorMultiDim wd;
  //  public static World lastWorld = null;





    /**
     * @author
     * @reason

    @Overwrite
    public static void onTickInGame() {
        throw new RuntimeException("I am being called");
    }

     */


}
