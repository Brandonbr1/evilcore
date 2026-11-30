package com.jerios.evilMinecraftFixes.mixins.late.zombieAwareness;

import CoroUtil.componentAI.ICoroAI;
import ZombieAwareness.ZombieAwareness;
import ZombieAwareness.config.ZAConfigPlayerLists;
import com.jerios.evilMinecraftFixes.zombieAwareness.ZombieAwarenessData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import ZombieAwareness.ZAUtil;
import org.spongepowered.asm.mixin.Shadow;

import java.util.ArrayList;
import java.util.List;


@Mixin(ZombieAwareness.class)
public class MixinZombieAwareness {

    //TODO: REMOVE THREADED PATHFINDER CODE IN ZA

  @Shadow  public static int lastZombieCount;
    @Shadow    public static int lastMobsCountSurface;
    @Shadow   public static int lastMobsCountCaves;
    @Shadow   public static long lastSpawnTime;
    @Shadow   public static long lastSpawnSysTime;

    /**
     * @author Jerios
     * @reason Use 1.12.2 zombie awareness style code to allow it to work across multiple dims
     */
    @Overwrite(remap = false)
    public void worldTick(World world) {
        if (!world.isRemote) {

            if (world.provider.dimensionId == 0)
            {
                manageCallbackQueue();
            }



            int lastCountZombies = 0;
            int lastCountMobsSurface = 0;
            int lastCountMobsCaves = 0;
            ZombieAwarenessData data =  ZombieAwarenessData.getDataWorld(world.provider.dimensionId);

                final List<Entity> ents = world.loadedEntityList;
                int size = ents.size();
                int i = 0;
                for(i = 0; i < size; ++i) {
                    Entity ent = world.loadedEntityList.get(i);
                    if (ent instanceof EntityMob && !(ent instanceof ICoroAI) && (ZAConfigPlayerLists.blacklistUsedAITick && (EntityList.getEntityString(ent) == null || !ZAConfigPlayerLists.forceListUsedAITickAsWhitelist && !ZAConfigPlayerLists.blacklistAITick.toLowerCase().contains(EntityList.getEntityString(ent).toLowerCase()) || ZAConfigPlayerLists.forceListUsedAITickAsWhitelist && ZAConfigPlayerLists.blacklistAITick.toLowerCase().contains(EntityList.getEntityString(ent).toLowerCase())) || !ZAConfigPlayerLists.blacklistUsedAITick && !(ent instanceof EntityEnderman) && !(ent instanceof EntityWolf) && !(ent instanceof EntityCreeper) && !(ent instanceof EntityPigZombie))) {


                            int x = MathHelper.floor_double(ent.posX);
                            int z = MathHelper.floor_double(ent.posZ);
                            if (ZAUtil.isInDarkCave(world, x, (int)(ent.boundingBox.minY - 0.3), z, false)) {
                                ++lastCountMobsCaves;
                            } else {
                                ++lastCountMobsSurface;
                            }

                            if (ent instanceof EntityZombie) {
                                ++lastCountZombies;
                            }




                    }




                }

            data.lastZombieCount = lastCountZombies;
            data.lastMobsCountSurface = lastCountMobsSurface;
            data.lastMobsCountCaves = lastCountMobsCaves;




        }

    }

    /**
     * @author Jerios
     * @reason use 1.12.2 multi-world code from zombie awareness

    @Overwrite(remap = false)
    public void worldTick(World world) {

      //  this.manageCallbackQueue();

        int lastCountZombies = 0;
        int lastCountMobsSurface = 0;
        int lastCountMobsCaves = 0;

        int dimID = world.provider.dimensionId;

        if (world.getTotalWorldTime() % 40 == 0) {
            for (int i = 0; i < world.loadedEntityList.size(); i++) {
                Entity ent = world.loadedEntityList.get(i);

                int x = MathHelper.floor_double(ent.posX);
                int z = MathHelper.floor_double(ent.posZ);

                    if (ent instanceof EntityZombie) {
                        lastCountZombies++;
                    }

                    //not subtracting 0.5 incase of slab
                    if (ZAUtil.isInDarkCave(world, x, (int)(ent.boundingBox.minY - 0.3D), z, false)) {
                        lastCountMobsCaves++;
                    } else {
                        lastCountMobsSurface++;
                    }


                if (i + 1 == world.loadedEntityList.size()) {


                    ZombieAwarenessData.getDataWorld(dimID).lastZombieCount = lastCountZombies;
                    ZombieAwarenessData.getDataWorld(dimID).lastMobsCountSurface = lastCountMobsSurface;
                    ZombieAwarenessData.getDataWorld(dimID).lastMobsCountCaves = lastCountMobsCaves;

                    System.out.println("LC " + ZombieAwarenessData.getDataWorld(dimID).lastZombieCount);

                }
            }



        }
    }

     */


    @Shadow(remap = false)
    public void manageCallbackQueue() {

    }


}
