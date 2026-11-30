package com.jerios.evilMinecraftFixes.mixins.late.hw;

import com.jerios.evilMinecraftFixes.hw.HWServerTickHandler;
import hostileworlds.HostileWorlds;
import hostileworlds.ServerTickHandler;
import hostileworlds.ai.WorldDirectorMultiDim;
import hostileworlds.ai.invasion.InvasionPortalCatacombs;
import hostileworlds.ai.invasion.WorldEvent;
import hostileworlds.config.ModConfigFields;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.DimensionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import java.util.ArrayList;

@Mixin(InvasionPortalCatacombs.class)
public class MixinInvasionPortalCatacombs extends WorldEvent {

    /**
     * @author Jerios
     * @reason
     */
    @Overwrite(remap = false)
    public void tick() {
        super.tick();
        if (this.coordSource != null && (this.waveCount == 0 || !this.checkForActiveInvadersCached())) {
            if (this.curCooldown > 0) {
                --this.curCooldown;
            }

            if (this.waveCount == ModConfigFields.invasionWaveCountMax || this.curCooldown <= 0) {
                this.updateCursedPlayersList(false);
                this.updatePlayerStates();
                this.calculatePlayerRatingData();
                TileEntity tEnt = DimensionManager.getWorld(this.dimensionID).getTileEntity(this.coordSource.posX, this.coordSource.posY, this.coordSource.posZ);
                if (tEnt == null) {
                    HostileWorlds.dbg("portal broke, end!");
                    ((ArrayList) HWServerTickHandler.getWorldDirectorFromDimension(dimensionID).coordInvasionSources.get(this.dimensionID)).remove(this.coordSource);
                    this.invasionEnd();
                    return;
                }

                if (this.waveCount < ModConfigFields.invasionWaveCountMax) {
                    this.currentWaveSpawnedInvaders = (int)((float)ModConfigFields.invasionBaseInvaderCount + this.currentWaveDifficultyRating / 3.0F);
                    HostileWorlds.dbg("trying to spawn group of: " + this.currentWaveSpawnedInvaders);
                    if (ServerTickHandler.wd.spawnGroup(DimensionManager.getWorld(this.dimensionID), this.coordDestination, this.coordSource, this, this.currentWaveSpawnedInvaders)) {
                        if (!this.mainPlayerName.equals("")) {
                            NBTTagCompound nbt = WorldDirectorMultiDim.getPlayerNBT(this.mainPlayerName);
                            nbt.setInteger("numOfWavesSpawned", nbt.getInteger("numOfWavesSpawned") + 1);
                        }

                        ++this.waveCount;
                    }
                } else {
                    HostileWorlds.dbg("max waves hit, ending invasion");
                    this.invasionEnd();
                }
            }
        }

    }

}
