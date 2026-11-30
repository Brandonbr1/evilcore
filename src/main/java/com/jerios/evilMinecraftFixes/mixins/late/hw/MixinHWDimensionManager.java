package com.jerios.evilMinecraftFixes.mixins.late.hw;

import com.jerios.evilMinecraftFixes.hw.HWServerTickHandler;
import hostileworlds.HostileWorlds;
import hostileworlds.ai.CursedAreaCoordinates;
import hostileworlds.ai.WorldDirectorMultiDim;
import hostileworlds.ai.invasion.WorldEvent;
import hostileworlds.dimension.HWDimensionManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChunkCoordinates;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Mixin(HWDimensionManager.class)
public class MixinHWDimensionManager {



    @Inject(method = "readDimension", at=@At("HEAD"), cancellable = true, remap = false)
    private static void evil$readDim(int dimID, NBTTagCompound dimData, CallbackInfo ci) {

        //if (HWServerTickHandler.getWorldDirectorFromDimension(0) == null) {
        //     HWServerTickHandler.getWorldDirectorFromDimension(0).
        // }
        //  if (ServerTickHandler.wd == null) {
        //      ServerTickHandler.wd = new WorldDirectorMultiDim();
        //  }

        //    WorldDirectorMultiDim var10000 = ServerTickHandler.wd;
        HWServerTickHandler.getWorldDirectorFromDimension(0).initDimData(dimID);
        NBTTagCompound listData = dimData.getCompoundTag("invasionData");

        for(String tagName : listData.func_150296_c()) {
            NBTTagCompound data = listData.getCompoundTag(tagName);
            WorldEvent invasion = WorldEvent.newInvasionFromNBT(data);
            HostileWorlds.dbg("starting loaded invasion: " + invasion.type + " - player name: " + invasion.mainPlayerName);
            ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).curInvasions.get(dimID)).add(invasion);
        }

        listData = dimData.getCompoundTag("curseData");

        for(String tagName : listData.func_150296_c()) {
            NBTTagCompound data = listData.getCompoundTag(tagName);
            CursedAreaCoordinates curse = new CursedAreaCoordinates();
            curse.readNBT(data);
            ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordCurses.get(dimID)).add(curse);
        }

        listData = dimData.getCompoundTag("surfaceCaves");

        for(String tagName : listData.func_150296_c()) {
            NBTTagCompound data = listData.getCompoundTag(tagName);
            ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordSurfaceCaves.get(dimID)).add(HostileWorlds.readChunkCoords("coord", data));
        }

        listData = dimData.getCompoundTag("caves");

        for(String tagName : listData.func_150296_c()) {
            NBTTagCompound data = listData.getCompoundTag(tagName);
            ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordCaves.get(dimID)).add(HostileWorlds.readChunkCoords("coord", data));
        }

        listData = dimData.getCompoundTag("invasionSources");

        for(String tagName : listData.func_150296_c()) {
            NBTTagCompound data = listData.getCompoundTag(tagName);
            ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordInvasionSources.get(dimID)).add(HostileWorlds.readChunkCoords("coord", data));
        }

        HostileWorlds.dbg("dim: " + dimID + " - LOADED coordInvasionSources size: " + ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordInvasionSources.get(dimID)).size());

        ci.cancel();

    }


    @Inject(method = "writeDimension", at=@At("HEAD"), cancellable = true, remap = false)
    private static void evil$w(int dimID, NBTTagCompound dimData, CallbackInfo ci) {
        if (HWServerTickHandler.getWorldDirectorFromDimension(0).curInvasions.get(dimID) != null) {
            NBTTagCompound invasionList = new NBTTagCompound();

            for(int j = 0; j < ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).curInvasions.get(dimID)).size(); ++j) {
                WorldEvent invasion = (WorldEvent)((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).curInvasions.get(dimID)).get(j);
                NBTTagCompound invasionData = new NBTTagCompound();
                invasion.writeNBT(invasionData);
                invasionList.setTag("invasion_" + j, invasionData);
            }

            NBTTagCompound curseList = new NBTTagCompound();

            for(int j = 0; j < ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordCurses.get(dimID)).size(); ++j) {
                CursedAreaCoordinates curse = (CursedAreaCoordinates)((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordCurses.get(dimID)).get(j);
                NBTTagCompound curseData = new NBTTagCompound();
                curse.writeNBT(curseData);
                curseList.setTag("curse_" + j, curseData);
            }

            NBTTagCompound surfaceCaveList = new NBTTagCompound();

            for(int j = 0; j < ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordSurfaceCaves.get(dimID)).size(); ++j) {
                ChunkCoordinates coords = (ChunkCoordinates)((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordSurfaceCaves.get(dimID)).get(j);
                NBTTagCompound coordData = new NBTTagCompound();
                HostileWorlds.writeChunkCoords("coord", coords, coordData);
                surfaceCaveList.setTag("surfaceCave_" + j, coordData);
            }

            NBTTagCompound caveList = new NBTTagCompound();

            for(int j = 0; j < ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordCaves.get(dimID)).size(); ++j) {
                ChunkCoordinates coords = (ChunkCoordinates)((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordCaves.get(dimID)).get(j);
                NBTTagCompound coordData = new NBTTagCompound();
                HostileWorlds.writeChunkCoords("coord", coords, coordData);
                caveList.setTag("cave_" + j, coordData);
            }

            NBTTagCompound invasionSourceList = new NBTTagCompound();

            for(int j = 0; j < ((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordInvasionSources.get(dimID)).size(); ++j) {
                ChunkCoordinates coords = (ChunkCoordinates)((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(0).coordInvasionSources.get(dimID)).get(j);
                NBTTagCompound coordData = new NBTTagCompound();
                HostileWorlds.writeChunkCoords("coord", coords, coordData);
                invasionSourceList.setTag("invasionSource_" + j, coordData);
            }

            dimData.setInteger("dimID", dimID);
            dimData.setTag("invasionData", invasionList);
            dimData.setTag("curseData", curseList);
            dimData.setTag("surfaceCaves", surfaceCaveList);
            dimData.setTag("caves", caveList);
            dimData.setTag("invasionSources", invasionSourceList);
        }

        ci.cancel();
    }


    @Inject(method = "loadAndRegisterDimensions", at=@At("HEAD"), remap = false, cancellable = true)
    private static void he(CallbackInfo ci) {
        HWServerTickHandler.getWorldDirectorFromDimension(0).resetDimData();
        //     WorldDirectorMultiDim.resetDimData();
        HostileWorlds.readGameNBT();
        ci.cancel();
    }


}
