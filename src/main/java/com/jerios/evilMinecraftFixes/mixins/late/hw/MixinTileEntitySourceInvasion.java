package com.jerios.evilMinecraftFixes.mixins.late.hw;

import com.jerios.evilMinecraftFixes.hw.HWServerTickHandler;
import hostileworlds.ServerTickHandler;
import hostileworlds.ai.WorldDirectorMultiDim;
import hostileworlds.block.TileEntitySourceInvasion;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChunkCoordinates;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.ArrayList;

@Mixin(TileEntitySourceInvasion.class)
public class MixinTileEntitySourceInvasion extends TileEntity {

   @Shadow
   public long lastCoordCheckTime;
    /**
     * @author
     * @reason
     */
    @Overwrite(remap = false)
    public void checkCoordAdd() {
        if (this.lastCoordCheckTime < System.currentTimeMillis() && HWServerTickHandler.getWorldDirectorFromDimension(worldObj.provider.dimensionId) != null) {
            this.lastCoordCheckTime = System.currentTimeMillis() + 30000L;
            boolean found = false;
            int i = 0;

            while(true) {
                if (i >= ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(worldObj.provider.dimensionId).coordCurses.get(this.worldObj.provider.dimensionId)).size()) {
                    break;
                }

                ChunkCoordinates cc = (ChunkCoordinates)((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(worldObj.provider.dimensionId).coordCurses.get(this.worldObj.provider.dimensionId)).get(i);
                if (cc.posX == this.xCoord && cc.posY == this.yCoord && cc.posZ == this.zCoord) {
                    found = true;
                    break;
                }

                ++i;
            }

            if (!found) {
                System.out.println("FIX CURSE COORD REGISTRATION - checkCoordAdd()");
            }
        }

    }




}
