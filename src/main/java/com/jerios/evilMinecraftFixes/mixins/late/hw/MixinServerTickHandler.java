package com.jerios.evilMinecraftFixes.mixins.late.hw;

import hostileworlds.ServerTickHandler;
import hostileworlds.ai.WorldDirectorMultiDim;
import net.minecraft.world.World;
import net.minecraftforge.common.DimensionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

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
