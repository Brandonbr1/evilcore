package com.jerios.evilMinecraftFixes.mixins.late.zombieAwareness;

import CoroUtil.util.CoroUtilEntity;
import ZombieAwareness.ZAUtil;
import ZombieAwareness.ZombieAwareness;
import ZombieAwareness.config.ZAConfigFeatures;
import ZombieAwareness.config.ZAConfigPlayerLists;
import ZombieAwareness.config.ZAConfigSpawning;
import com.jerios.evilMinecraftFixes.zombieAwareness.ZombieAwarenessData;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.HashMap;
import java.util.Random;

import static ZombieAwareness.ZAUtil.spawnWaypoint;


@Mixin(ZAUtil.class)
public class MixinZAUtil {

    @Shadow public static HashMap<String, Integer> lastHealths = new HashMap();
    @Shadow public static HashMap<String, Long> lastBleedTimes = new HashMap();
    @Shadow public static Random rand = new Random();

    /**
     * @author Jerios
     * @reason Use fastutil maps and make it work across multiple worlds
     */
    @Overwrite(remap = false)
    public static void playerTick(EntityPlayer player) {
        if (ZAConfigFeatures.wanderingHordes && rand.nextInt(100) == 0) {
            spawnWaypoint(player);
        }

        if (!ZAConfigPlayerLists.whiteListUsedExtraSpawning || ZAConfigPlayerLists.whitelistExtraSpawning.contains(CoroUtilEntity.getName(player))) {
            if (ZAConfigFeatures.extraSpawningSurface && !player.worldObj.isDaytime() && ZombieAwarenessData.getDataWorld(player.worldObj.provider.dimensionId).lastMobsCountSurface < ZAConfigSpawning.extraSpawningSurfaceMaxCount && (ZAConfigSpawning.extraSpawningSurfaceRandomPool <= 0 || rand.nextInt(ZAConfigSpawning.extraSpawningSurfaceRandomPool) == 0)) {
                spawnNewMobSurface(player);
            }

            if (ZAConfigFeatures.extraSpawningCave && ZombieAwarenessData.getDataWorld(player.worldObj.provider.dimensionId).lastMobsCountCaves < ZAConfigSpawning.extraSpawningCavesMaxCount && (ZAConfigSpawning.extraSpawningCavesRandomPool <= 0 || rand.nextInt(ZAConfigSpawning.extraSpawningCavesRandomPool) == 0)) {
                spawnNewMobCave(player);
            }
        }

        int lastHealth = lastHealths.containsKey(CoroUtilEntity.getName(player)) ? (Integer)lastHealths.get(CoroUtilEntity.getName(player)) : 0;
        Long lastBleedTime = lastBleedTimes.containsKey(CoroUtilEntity.getName(player)) ? (Long)lastBleedTimes.get(CoroUtilEntity.getName(player)) : 0L;
        if ((int)player.getHealth() != lastHealth) {
            if (player.getHealth() < (float)lastHealth) {
                spawnScent(player);
            }

            lastHealth = (int)player.getHealth();
        }

        lastHealths.put(CoroUtilEntity.getName(player), lastHealth);
        if (player.getHealth() / player.getMaxHealth() < 0.6F && lastBleedTime < System.currentTimeMillis()) {
            lastBleedTime = System.currentTimeMillis() + 30000L;
            lastBleedTimes.put(CoroUtilEntity.getName(player), lastBleedTime);
            spawnScent(player);
        }

    }

    @Shadow
    public static void spawnNewMobSurface(EntityPlayer player) {}
    @Shadow
    public static void spawnScent(Entity var0) {}
    @Shadow
    public static void spawnNewMobCave(EntityPlayer player) {}
}
