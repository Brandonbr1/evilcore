package com.jerios.evilMinecraftFixes.mixins.late.zombieAwareness;

import CoroUtil.componentAI.ICoroAI;
import CoroUtil.util.CoroUtilBlock;
import CoroUtil.util.CoroUtilEntity;
import ZombieAwareness.ZAEventHandler;
import ZombieAwareness.ZAUtil;
import ZombieAwareness.ZombieAwareness;
import ZombieAwareness.config.ZAConfig;
import ZombieAwareness.config.ZAConfigFeatures;
import ZombieAwareness.config.ZAConfigPlayerLists;
import ZombieAwareness.config.ZAConfigSpawning;
import com.jerios.evilMinecraftFixes.zombieAwareness.ZombieAwarenessData;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraftforge.event.entity.living.LivingEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.Random;

@Mixin(ZAEventHandler.class)
public class MixinZAEventHandler {

    @Unique
    @SubscribeEvent
    public void tickEntity(LivingEvent.LivingUpdateEvent updateEvent) {
        if (!updateEvent.entityLiving.worldObj.isRemote) {
            entityTicker(updateEvent.entityLiving);
        }
    }


    public void entityTicker(EntityLivingBase entityLivingBase) {
        boolean spawned = false;
        Random rand = new Random();
        if (ZombieAwarenessData.getDataWorld(entityLivingBase.worldObj.provider.dimensionId).lastSpawnTime - 1000L > entityLivingBase.worldObj.getWorldTime()) {
            ZombieAwarenessData.getDataWorld(entityLivingBase.worldObj.provider.dimensionId).lastSpawnTime = 0L;
        }



        //  System.out.println(ZombieAwarenessData.getDataWorld(entityLivingBase.worldObj.provider.dimensionId).lastZombieCount);

        if (entityLivingBase.worldObj.getWorldTime() % (long) ZAConfig.tickRateAILoop == 0L) {

            EntityLivingBase ent = entityLivingBase;
            if (ent instanceof EntityMob && !(ent instanceof ICoroAI) && (ZAConfigPlayerLists.blacklistUsedAITick && (EntityList.getEntityString(ent) == null || !ZAConfigPlayerLists.forceListUsedAITickAsWhitelist && !ZAConfigPlayerLists.blacklistAITick.toLowerCase().contains(EntityList.getEntityString(ent).toLowerCase()) || ZAConfigPlayerLists.forceListUsedAITickAsWhitelist && ZAConfigPlayerLists.blacklistAITick.toLowerCase().contains(EntityList.getEntityString(ent).toLowerCase())) || !ZAConfigPlayerLists.blacklistUsedAITick && !(ent instanceof EntityEnderman) && !(ent instanceof EntityWolf) && !(ent instanceof EntityCreeper) && !(ent instanceof EntityPigZombie))) {
                //TODO: REMOVE THREADED AI THAT CAUSES MORE ISSUES THAN IT SOLVES
                //   ZAUtil.aiTick((EntityLiving)ent);
                //  if (!((EntityLiving)ent).getNavigator().noPath() && ent.onGround && ent.isCollidedHorizontally) {
                //  }

                int x = MathHelper.floor_double(ent.posX);
                int y = MathHelper.floor_double(ent.posY);
                int z = MathHelper.floor_double(ent.posZ);


                if (ent instanceof EntityZombie) {
                    if (ZombieAwarenessData.getDataWorld(entityLivingBase.worldObj.provider.dimensionId).lastSpawnTime < ent.worldObj.getWorldTime() && !spawned && ent.worldObj.getClosestPlayerToEntity(ent, (double)32.0F) == null && rand.nextInt(ZAConfigSpawning.maxZombiesNightBaseRarity + ZombieAwarenessData.getDataWorld(ent.worldObj.provider.dimensionId).lastZombieCount * 4 / Math.max(1, ZAConfig.tickRateAILoop)) == 0) {
                        if (!ent.worldObj.isDaytime() && ZombieAwarenessData.getDataWorld(entityLivingBase.worldObj.provider.dimensionId).lastZombieCount < ZAConfigSpawning.maxZombiesNight && ent.worldObj.canBlockSeeTheSky(x, y, z) && ent.worldObj.getBlockLightValue(x, y, z) < 5) {
                            EntityZombie entZ = new EntityZombie(ent.worldObj);
                            entZ.setPosition(ent.posX, ent.posY, ent.posZ);
                            entZ.onSpawnWithEgg((IEntityLivingData)null);
                            ZAUtil.giveRandomSpeedBoost(entZ);
                            ent.worldObj.spawnEntityInWorld(entZ);
                            spawned = true;
                            ZombieAwarenessData.getDataWorld(entityLivingBase.worldObj.provider.dimensionId).lastSpawnTime = (long)ZAConfigSpawning.zombieSpawnTickDelay + ent.worldObj.getWorldTime();
                            ZombieAwarenessData.getDataWorld(entityLivingBase.worldObj.provider.dimensionId).lastSpawnSysTime = System.currentTimeMillis();

                        } else if (ZAConfigFeatures.extraSpawningCave && ZombieAwarenessData.getDataWorld(ent.worldObj.provider.dimensionId).lastZombieCount < ZAConfigSpawning.maxZombiesNight) {
                            EntityPlayer closestPlayer = ent.worldObj.getClosestVulnerablePlayerToEntity(ent, (double)ZAConfigSpawning.extraSpawningDistMax);
                            if (closestPlayer != null && (!ZAConfigPlayerLists.whiteListUsedExtraSpawning || ZAConfigPlayerLists.whitelistExtraSpawning.contains(CoroUtilEntity.getName(closestPlayer))) && closestPlayer.getDistanceSqToEntity(ent) > (double)ZAConfigSpawning.extraSpawningDistMin && !ent.worldObj.canBlockSeeTheSky(x, y, z) && ent.worldObj.getBlockLightValue(x, y, z) < 5) {
                                Block id = ent.worldObj.getBlock(x, (int)(ent.boundingBox.minY - (double)0.5F), z);
                                if (!CoroUtilBlock.isAir(id) && (id != Blocks.grass || id.getMaterial() == Material.grass)) {
                                    EntityZombie entZ = new EntityZombie(ent.worldObj);
                                    entZ.setPosition(ent.posX, ent.posY, ent.posZ);
                                    entZ.onSpawnWithEgg((IEntityLivingData)null);
                                    ZAUtil.giveRandomSpeedBoost(entZ);
                                    ent.worldObj.spawnEntityInWorld(entZ);
                                    if (ZAConfigSpawning.extraSpawningAutoTarget) {
                                        entZ.setAttackTarget(closestPlayer);
                                    }

                                    spawned = true;
                                    ZombieAwarenessData.getDataWorld(ent.worldObj.provider.dimensionId).lastSpawnTime = (long)ZAConfigSpawning.zombieSpawnTickDelay + ent.worldObj.getWorldTime();
                                    ZombieAwarenessData.getDataWorld(ent.worldObj.provider.dimensionId).lastSpawnSysTime = System.currentTimeMillis();

                                }
                            }
                        }
                    }
                }

            }

        }



    }
}
