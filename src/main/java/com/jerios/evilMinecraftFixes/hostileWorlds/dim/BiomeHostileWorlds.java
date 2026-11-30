package com.jerios.evilMinecraftFixes.hostileWorlds.dim;

import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

import java.util.Random;

public class BiomeHostileWorlds extends BiomeGenBase {

    public BiomeHostileWorlds(int p_i1971_1_) {
        super(p_i1971_1_);
        this.setBiomeName("Catacombs");
        this.setDisableRain();
        this.spawnableCreatureList.clear();
        this.spawnableMonsterList.clear();
        this.spawnableWaterCreatureList.clear();
        this.spawnableCaveCreatureList.clear();
    }


    @Override
    public void decorate(World p_76728_1_, Random p_76728_2_, int p_76728_3_, int p_76728_4_) {
      //  super.decorate(p_76728_1_, p_76728_2_, p_76728_3_, p_76728_4_);
    }
}
