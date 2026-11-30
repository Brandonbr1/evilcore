package com.jerios.evilMinecraftFixes.mixins.late.hw;

import CoroUtil.entity.EnumJobState;
import com.jerios.evilMinecraftFixes.hw.HWServerTickHandler;
import hostileworlds.HostileWorlds;
import hostileworlds.ServerTickHandler;
import hostileworlds.ai.WorldDirectorMultiDim;
import hostileworlds.ai.invasion.InvasionCaves;
import hostileworlds.ai.invasion.WorldEvent;
import hostileworlds.config.ModConfigFields;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChunkCoordinates;
import net.minecraftforge.common.DimensionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import java.util.ArrayList;
import java.util.Random;

@Mixin(InvasionCaves.class)
public class MixinHWInvasionCaves extends WorldEvent {




    /**
     * @author Jerios
     * @reason
     */
    @Overwrite(remap = false)
    public void tick() {
        super.tick();
        EnumJobState var10001 = this.state;
        if (this.state == EnumJobState.IDLE) {
            this.updateCursedPlayersList(false);
            this.updatePlayerStates();
            this.calculatePlayerRatingData();
            this.currentWaveSpawnedInvaders = (int)((float) ModConfigFields.invasionBaseInvaderCount + this.currentWaveDifficultyRating / 3.0F);
            if (HWServerTickHandler.getWorldDirectorFromDimension(this.dimensionID).spawnGroup(DimensionManager.getWorld(this.dimensionID), this.coordDestination, this.coordSource, this, this.currentWaveSpawnedInvaders)) {
                HostileWorlds.dbg("spawned cave group!");
                if (!this.mainPlayerName.equals("")) {
                    NBTTagCompound nbt = WorldDirectorMultiDim.getPlayerNBT(this.mainPlayerName);
                    nbt.setInteger("numOfWavesSpawned", nbt.getInteger("numOfWavesSpawned") + 1);
                }

                var10001 = this.state;
                this.setState(EnumJobState.W1);
            } else {
                HostileWorlds.dbg("failed to spawn cave group, trying another cave");
                if (((ArrayList)WorldDirectorMultiDim.coordCaves.get(this.dimensionID)).size() > 0) {
                    new ArrayList();
                    ArrayList<ChunkCoordinates> invasionSources = HWServerTickHandler.getWorldDirectorFromDimension(dimensionID).getUnusedInvasionSourcesInRange((ArrayList)WorldDirectorMultiDim.coordCaves.get(this.dimensionID), this.coordDestination, this.dimensionID, (float)ModConfigFields.meteorCrashDistFromPlayerMax);
                    if (invasionSources.size() > 0) {
                        Random rand = new Random((long)invasionSources.size());
                        this.coordSource = (ChunkCoordinates)invasionSources.get(rand.nextInt(invasionSources.size()));
                    } else {
                        this.invasionEnd();
                    }
                } else {
                    this.invasionEnd();
                }
            }
        } else {
            var10001 = this.state;
            if (this.state == EnumJobState.W1 && !this.checkForActiveInvadersCached()) {
                this.invasionEnd();
            }
        }

    }
}
