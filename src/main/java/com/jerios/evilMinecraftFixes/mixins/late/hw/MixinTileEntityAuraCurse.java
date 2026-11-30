package com.jerios.evilMinecraftFixes.mixins.late.hw;

import com.jerios.evilMinecraftFixes.ducks.IHW;
import com.jerios.evilMinecraftFixes.hw.HWServerTickHandler;
import hostileworlds.ServerTickHandler;
import hostileworlds.block.TileEntityAuraCurse;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ChunkCoordinates;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(TileEntityAuraCurse.class)
public class MixinTileEntityAuraCurse extends TileEntity {

   @Shadow
   public long lastCoordCheckTime;


    /**
     * @author Jerios
     * @reason Don't use static
     */
    @Overwrite(remap = false)
    public void checkCoordAdd() {
        if (lastCoordCheckTime < System.currentTimeMillis()) {
            if (ServerTickHandler.wd != null) {
                lastCoordCheckTime = System.currentTimeMillis() + 30000;
                boolean found = false;

                for (int i = 0; i < HWServerTickHandler.getWorldDirectorFromDimension(worldObj.provider.dimensionId).coordCurses.get(worldObj.provider.dimensionId).size(); i++) {
                    ChunkCoordinates cc = HWServerTickHandler.getWorldDirectorFromDimension(worldObj.provider.dimensionId).coordCurses.get(worldObj.provider.dimensionId).get(i);
                    if (cc.posX == xCoord && cc.posY == yCoord && cc.posZ == zCoord) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("FIX CURSE COORD REGISTRATION - checkCoordAdd()");
                    //ServerTickHandler.wd.coordCurses.get(worldObj.provider.dimensionId).add(new ChunkCoordinates(xCoord, yCoord, zCoord));
                }
            }
        }
    }



}
