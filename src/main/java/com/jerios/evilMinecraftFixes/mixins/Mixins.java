package com.jerios.evilMinecraftFixes.mixins;

import javax.annotation.Nonnull;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;
import com.jerios.evilMinecraftFixes.cfg.ConfigASM;

public enum Mixins implements IMixins {

    LOOKHELPER(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.math)
        .addCommonMixins("math.MixinEntityLookHelper")),

    BETA_FIRE(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.betaFireSpread)
        .addCommonMixins("hard.MixinBlockFire")),

    DRAGON(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.jeanHarder)
        .addCommonMixins("MixinDragon")),

    BEDROCK_ENDERMEN(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.harderEndermen)
        .addCommonMixins("hard.MixinHarderEndermen")),

    AGRESSIVE_PLAYER_ZOMBIES(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.agressiveZombies)
        .addCommonMixins("hard.MixinEntityZombie")),

    /**  HARDER_SPAWNERS(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.rareSpawners)
        .addCommonMixins("hard.MixinEvilMobSpawnerBaseLogic")),
     **/

  /**  RARE_SPAWNERS(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.rareSpawners)
        .addCommonMixins("hard.MixinTileEntityMobSpawner")),
   **/


       MOVEHELPER(new MixinBuilder().setPhase(Phase.EARLY)
           .setApplyIf(() -> ConfigASM.math)
           .addCommonMixins("math.MixinMoveHelper")),

       LIVINGBASE(new MixinBuilder().setPhase(Phase.EARLY)
           .setApplyIf(() -> ConfigASM.math)
           .addCommonMixins("math.MixinEntityLivingBase")),

      LIVING(new MixinBuilder().setPhase(Phase.EARLY)
          .setApplyIf(() -> ConfigASM.math)
          .addCommonMixins("math.MixinEntityLiving")),


           CREATURE(new MixinBuilder().setPhase(Phase.EARLY)
               .setApplyIf(() -> ConfigASM.math)
        .addCommonMixins("math.MixinEntityCreature")),


    BAT(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.math)
        .addCommonMixins("math.MixinEntityBat")),


    SQUID(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.math)
        .addCommonMixins("math.MixinEntitySquid")),


    GHAST(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.math)
        .addCommonMixins("math.MixinEntityGhast")),


    BLAZE(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.math)
        .addCommonMixins("math.MixinEntityBlaze")),


    BLOCKLIQUID(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.math)
        .addCommonMixins("math.MixinBlockLiquid")),





   BEDROCKWITHER(new MixinBuilder().setPhase(Phase.EARLY)
       .setApplyIf(() -> ConfigASM.athenaWither)
        .addCommonMixins("wither.MixinBedrockWither")),

    HARDER_CREEPERS(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.hardCreeper)
       .addCommonMixins("hard.MixinCreeperEntity")),

    DEMISE(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.athenaWither)
        .addClientMixins("wither.MixinRenderWitherBoss")),

    HARDER_WITHER_SKULLS(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.athenaWither)
        .addCommonMixins("wither.MixinEntityWitherSkull")),

    GHASTS(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.hardGhast)
        .addCommonMixins("hard.MixinHarderGhasts")),

    LONGER_SLEEP(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.longerSleep)
        .addCommonMixins("hard.MixinLongerSleepTime")),

    CREEPER_MINION(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.bomby)
        .addCommonMixins("MixinNotAttacked")),


    ACESSOR1(new MixinBuilder().setPhase(Phase.EARLY)
        .addCommonMixins("IEntityPigmenAccessor")),

    HARDERSKEKE(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.hardSkele)
        .addClientMixins("hard.MixinHarderSkeletons")),

    REACE(new MixinBuilder().setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.playerRaces)
        .addClientMixins("race.MixinIronGolem")),



    SRCINVASION(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.invasionBlock)
        .addCommonMixins("hw.MixinBlockSourceInvasion")),

    FIREWORM(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.fireWormHPIncrease)
        .addCommonMixins("hw.MixinFireWorm")),


    EXTEND_TILE_HW(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.tileHW)
        .addCommonMixins("hw.MixinHWTile")),

    ZA_FASTUTIL(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ZA)
        .setApplyIf(() -> ConfigASM.multiWorldZombieAwareness)
        .addCommonMixins("zombieAwareness.MixinZAUtil")),


  //  GRAVESTONE_CORPSE(new MixinBuilder().setPhase(Phase.LATE)
      //  .addRequiredMod(TargetMods.GRAVESTONE)
    //    .setApplyIf(() -> ConfigASM.gravestoneAdditions)
     //   .addCommonMixins("gravestone.MixinCorpseHelper")),


  //  GRAVESTONE_CORPSE2(new MixinBuilder().setPhase(Phase.LATE)
     //   .addRequiredMod(TargetMods.GRAVESTONE)
     //   .setApplyIf(() -> ConfigASM.gravestoneAdditions)
     //   .addClientMixins("gravestone.MixinItemGSCorpseRenderer")),


    ZA_ZOMBIEAWARENESS(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ZA)
        .setApplyIf(() -> ConfigASM.multiWorldZombieAwareness)
        .addCommonMixins("zombieAwareness.MixinZombieAwareness")),


    ZA_EVENT(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ZA)
        .setApplyIf(() -> ConfigASM.multiWorldZombieAwareness)
        .addCommonMixins("zombieAwareness.MixinZAEventHandlerFML")),

    ZA_EVENT2(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ZA)
        .setApplyIf(() -> ConfigASM.multiWorldZombieAwareness)
        .addCommonMixins("zombieAwareness.MixinZAEventHandler")),


    PM_THIRST_DEPLETION(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.PM)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.PGGloveThirst)
        .addCommonMixins("pg.MixinItemParticleGlove")),

    SPECIAL_AI_DDS(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.SPEC_AI)
        .setApplyIf(() -> ConfigASM.specialAIDDS)
        .addCommonMixins("specialAI.MixinAIHandler")),

    HEE_RENDER(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.HeeTweaks)
        .addClientMixins("hee.MixinRenderBossDradon")),

    ENDER_DEAMON(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.HeeTweaks)
        .addCommonMixins("hee.MixinEnderDeamon")),

    CRYSTALS(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.HeeTweaks)
        .addCommonMixins("hee.MixinEnderCrystal")),

    REDUCEXP(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ORE)
        .setApplyIf(() -> ConfigASM.nerfXPLevelOres)
        .addCommonMixins("fakeOres.MixinEntityOres")),

    BW(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.blockWilderBuff)
        .addCommonMixins("hw.MixinBlockWeilder")),


    HW_1(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.hwInvasionBug)
        .addCommonMixins("hw.MixinBlockWeilder")),


    HW_2(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.hwInvasionBug)
        .addCommonMixins("hw.MixinEntityMetorite")),


    HW_3(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.hwInvasionBug)
        .addCommonMixins("hw.MixinHWDimensionManager")),

    HW_4(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.hwInvasionBug)
        .addCommonMixins("hw.MixinHWInvasionCaves")),

    HW_5(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.hwInvasionBug)
        .addCommonMixins("hw.MixinInvasionPortalCatacombs")),

    HW_6(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.hwInvasionBug)
        .addCommonMixins("hw.MixinJobGroupHorde")),


    HW_7(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.hwInvasionBug)
        .addCommonMixins("hw.MixinTileEntityAuraCurse")),

    HW_8(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.hwInvasionBug)
        .addCommonMixins("hw.MixinTileEntitySourceInvasion")),


    OREBOSS(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ORE)
        .setApplyIf(() -> ConfigASM.newOreBossPhase)
        .addCommonMixins("fakeOres.MixinOreBoss")),

    PLANT(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ORE)
        .setApplyIf(() -> ConfigASM.dangerousPlantFix)
        .addCommonMixins("fakeOres.MixinDangerousPlant")),

    REMOVE_GLOBAL_REGISTRY_FAKE_ORES(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ORE)
        .setApplyIf(() -> ConfigASM.removeGlobalEntityRegOres)
        .addCommonMixins("fakeOres.MixinFakeOresRemoveGlobalReg")),

    ALL_FAKE_ORES_ATTACK(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ORE)
        .setApplyIf(() -> ConfigASM.oreAttack)
        .addCommonMixins("fakeOres.MixinBlockFakeOresVanilla")),

    MOVE_PLUS_FIXES(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.MP)
        .setApplyIf(() -> ConfigASM.movePlusFix)
        .addClientMixins("mp.MixinClientTicker")),

    CQ_TURTLE_ARMOUR_NERF(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.CQ)
        .setApplyIf(() -> ConfigASM.nerfCQArmor)
        .addCommonMixins("CQ.MixinItemArmorTurtle")),

    ENDER_DRAGON_NO_KNOCKBACK(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.hardDragom)
        .addCommonMixins("hee.MixinEnderDragon")),

    BLOOD_LUST(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.hardDragom)
        .addCommonMixins("hee.DragonAttackBloodlustMixin")),

    DEFAULT_SPECIAL_ATTACK(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.hardDragom)
        .addCommonMixins("hee.DragonAttackDefaultMixin")),

    THIRST_ACCOSSOR(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.PoisionLogicAccessor")),

    SUMMON_ATTACK(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.hardDragom)
        .addCommonMixins("hee.DragonAttackSummoningMixin")),

    BASE_SPECIAL_ATTACK(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.hardDragom)
        .addCommonMixins("hee.DragonSpecialAttackBaseMixin")),

    DISABLE_UPDATE_CHECKER_2(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.DI)
        .setApplyIf(() -> ConfigASM.DIUpCheck)
        .addClientMixins("damageInd.MixinDIProxy")),

    DISABLE_UPDATE_CHECKER(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.DI)
        .setApplyIf(() -> ConfigASM.DIUpCheck)
        .addClientMixins("damageInd.MixinG")),

    FIX_ORE_GEN(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ORE)
        .setApplyIf(() -> ConfigASM.fixOreGen)
        .addCommonMixins("fakeOres.MixinWorldGen")),

   SPM_CREEPER(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.SPM)
        .setApplyIf(() -> ConfigASM.hardCreeper)
        .addCommonMixins("specialMobs.MixinEntity_SpecialCreeper")),

    SPM_CREEPER1(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.SPM)
        .setApplyIf(() -> ConfigASM.hardCreeper)
        .addCommonMixins("specialMobs.MixinEntityDirtCreeper")),

    SPM_CREEPER2(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.SPM)
        .setApplyIf(() -> ConfigASM.hardCreeper)
        .addCommonMixins("specialMobs.MixinEntityDrowningCreeper")),


    SPM_CREEPER3(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.SPM)
        .setApplyIf(() -> ConfigASM.hardCreeper)
        .addCommonMixins("specialMobs.MixinEntityGravelCreeper")),


    SPM_CREEPER4(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.SPM)
        .setApplyIf(() -> ConfigASM.hardCreeper)
        .addCommonMixins("specialMobs.MixinEntityLightningCreeper")),

    SPM_CREEPER5(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.SPM)
        .setApplyIf(() -> ConfigASM.hardCreeper)
        .addCommonMixins("specialMobs.MixinEntity_DarkCreeper")),

    SPM_CREEPER6(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.SPM)
        .setApplyIf(() -> ConfigASM.hardCreeper)
        .addCommonMixins("specialMobs.MixinEntity_EntityDirtCreeper")),


    BETTER_JUNGLES_BIOME(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.BETTERJUNGLES)
        .setApplyIf(() -> ConfigASM.betterJungleBugFix)
        .addCommonMixins("jungles.MixinBJBiome")),

    BETTER_JUNGLES_SAPLING(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.BETTERJUNGLES)
        .setApplyIf(() -> ConfigASM.betterJungleBugFix)
        .addCommonMixins("jungles.MixinItemMahogonySappling")),

    BETTER_JUNGLES_CONFIG(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.BETTERJUNGLES)
        .setApplyIf(() -> ConfigASM.betterJungleBugFix)
        .addCommonMixins("jungles.MixinBetterJungles")),

    CLOUD_BOOTS(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.CQ)
        .setApplyIf(() -> ConfigASM.buffClouldBoots)
        .addCommonMixins("CQ.MixinBuffClouldBoots")),

    SHUTUP_HW_SPAM(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HWINVASION)
        .setApplyIf(() -> ConfigASM.hwSpam)
        .addCommonMixins("hw.MixinAreaScanner")),

    THIRST_MOD_SPAM(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinThirstMod")),


    THIRST_PACKET3(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinPacketUpdateClient")),

    THIRST_PACKET2(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinPacketMovement")),

    THIRST_PACKET(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinT")),

    THIRST_CLIENTSTATS_CRASHES(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addClientMixins("thirst.MixinClientStats")),

    THIRST_PACKET_CLIENT(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinPacketMovement")),

    CP_THIRST(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addClientMixins("thirst.MixinClientProxy")),

    THIRST_DRINK_INTERNAL(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinItemInternalDrink")),


    THIRST_GUI(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addClientMixins("thirst.MixinGuiRenderBar")),

    THIRST_LOADER(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinItemLoader")),

    THIRST_SHOW_SAT(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinItemDrink")),

    ORE_BOSS_RENDER(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ORE)
        .setApplyIf(() -> ConfigASM.newOreBossPhase)
        .addClientMixins("fakeOres.RenderRenderOresBoss")),

    ORE_BOSS_DISABLE_FULL_HP_REGEN(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.ORE)
        .setApplyIf(() -> ConfigASM.disableOreBossInstaHp)
        .addCommonMixins("fakeOres.MixinEntityBossTeleporter")),

    CHEM_X_SPECIAL_MOBS_WORKS(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.MUTANT)
        .addRequiredMod(TargetMods.SPM)
        .setApplyIf(() -> ConfigASM.chemXSpecialMobsWorks)
        .addCommonMixins("mutantCreatures.MixinChemicalX")),

    ZOMBIES_STRENGTH(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.MUTANT)
        .setApplyIf(() -> ConfigASM.buffMutants)
        .addCommonMixins("mutantCreatures.MixinZombie")),

    HIGHER_SPAWN_RATE(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.MUTANT)
        .setApplyIf(() -> ConfigASM.increasedSpawning)
        .addCommonMixins("mutantCreatures.MixinMutantCreatures")),

    ENCHANCED_ISLAND_DECORATOR(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.decoratorEnchancedIsland)
        .addCommonMixins("hee.MixinBiomeDecoratorHardcoreEnd")),

    SNOWBALL_FIRE(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.HeeTweaks)
        .addCommonMixins("hee.MixinEntityProjectileDragonFireball")),

    BLOODLUST_CAP(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.HeeTweaks)
        .addCommonMixins("hee.MixinDragonAttackBloodlust")),

   /** MOBS_NO_INSTA_EAT(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.SPM)
        .setApplyIf(() -> ConfigASM.hungeyMobsNerf)
        .addCommonMixins("specialMobs.MixinMobHelper")), **/

    CREEPER_MUTANT_HIGHERCHANCE_CHARGED(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.MUTANT)
        .setApplyIf(() -> ConfigASM.buffMutants)
        .addCommonMixins("mutantCreatures.MixinMutantCreeper")),

    EXPLODE_ON_HIT(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.MUTANT)
        .setApplyIf(() -> ConfigASM.buffMutants)
        .addCommonMixins("mutantCreatures.MixinMCAIAttackOnCollide")),

    HARDER_ENDERMEN_SCREAM(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.MUTANT)
        .setApplyIf(() -> ConfigASM.buffMutants)
        .addCommonMixins("mutantCreatures.MixinMCAIEnderScream")),

    ENDERMEN_CLONE(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.MUTANT)
        .setApplyIf(() -> ConfigASM.buffMutants)
        .addCommonMixins("mutantCreatures.MixinMCAIEnderClone")),


    BOMBY_DO_NOT_DESPAWN_ON_PEACEFUL(new MixinBuilder()
        .setPhase(Phase.EARLY)
        .setApplyIf(() -> ConfigASM.bomby)
        .addCommonMixins("bomby.MixinEntityMob")),

    MUTANT_CRAZIER_THROW(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.MUTANT)
        .setApplyIf(() -> ConfigASM.buffMutants)
        .addCommonMixins("mutantCreatures.MixinMCAIZombieThrow")),

    MUTANT_ZOMBIE_HARDER(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.MUTANT)
        .setApplyIf(() -> ConfigASM.buffMutants)
        .addCommonMixins("mutantCreatures.MixinMutantZombie")),

    WITHER_APPLE(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HARDCORE_WITHER)
        .setApplyIf(() -> ConfigASM.hardcoreApple)
        .addCommonMixins("adInfernos.MixinWitherApple")),

    MUSIC_FIXES(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.hEEMusicFix)
        .addClientMixins("hee.MixinCustomMusicTicker")),

    ENDER_DRAGON_ALWAYS_EFFECTS(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.HEE)
        .setApplyIf(() -> ConfigASM.alwaysEffects)
        .addClientMixins("hee.MixinDragonAttackManager")),

    INFERNAL_MOBS(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.INFERNAL_MOBS)
        .setApplyIf(() -> ConfigASM.IFFixes)
        .addClientMixins("infernalMob.MixinInfernalMobsClient")),

    INFERNAL_MOBS_GRACE(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.INFERNAL_MOBS)
        .setApplyIf(() -> ConfigASM.grace > -1)
        .addClientMixins("infernalMob.MixinEntityEventHandler")),

    IF_CLIENT(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.INFERNAL_MOBS)
        .setApplyIf(() -> ConfigASM.IFFixes)
        .addClientMixins("infernalMob.MixinRendererBossGlow")),

    MM_M(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.INFERNAL_MOBS)
        .setApplyIf(() -> ConfigASM.IFFixes)
        .addCommonMixins("infernalMob.MixinMobModifier")),

    IF_CORE(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.INFERNAL_MOBS)
        .setApplyIf(() -> ConfigASM.IFFixes)
        .addCommonMixins("infernalMob.MixinInfernalMobsCore")),

    ONEUP(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.INFERNAL_MOBS)
        .setApplyIf(() -> ConfigASM.IFFixes)
        .addCommonMixins("infernalMob.Mixin_MM1UP")),

    BESERK(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.INFERNAL_MOBS)
        .setApplyIf(() -> ConfigASM.IFFixes)
        .addCommonMixins("infernalMob.Mixin_MM_Beserk")),

    CLOAKING(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.INFERNAL_MOBS)
        .setApplyIf(() -> ConfigASM.IFFixes)
        .addCommonMixins("infernalMob.Mixin_MM_Cloaking")),

    LSTEAL(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.INFERNAL_MOBS)
        .setApplyIf(() -> ConfigASM.IFFixes)
        .addCommonMixins("infernalMob.Mixin_MM_Lifesteal")),

    STICKY(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.INFERNAL_MOBS)
        .setApplyIf(() -> ConfigASM.IFFixes)
        .addCommonMixins("infernalMob.Mixin_MM_Sticky")),

    PARTICLE_GLOVE_RECIPE(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.PM)
        .setApplyIf(() -> ConfigASM.particleRecipeChange)
        .addCommonMixins("pg.MixinPGCommon")),

    THIRST_0(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinEventSystem")),

    THIRST_1(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinPlayerContainer")),

    THIRST_2(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.THIRST)
        .setApplyIf(() -> ConfigASM.thirstChanges)
        .addCommonMixins("thirst.MixinThirstLogic")),

    HEROBRINE_FIX_CRASH(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.AD_INF)
        .setApplyIf(() -> ConfigASM.arrowFixes)
        .addCommonMixins("adInfernos.MixinEntityNetherArrow")),

    HEROBRINE_FIX2(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.AD_INF)
        .setApplyIf(() -> ConfigASM.arrowFixes)
        .addCommonMixins("adInfernos.MixinEntityHerobrine")),


    AD_INF_GID_RESULT1(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.AD_INF)
        .setApplyIf(() -> ConfigASM.removeGlobalIDAdInfernos)
        .addCommonMixins("adInfernos.MixinWorldGenObsidianPyramide")),

    AD_INF_GID_RESULT2(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.AD_INF)
        .setApplyIf(() -> ConfigASM.removeGlobalIDAdInfernos)
        .addCommonMixins("adInfernos.MixinGenNetherDungeon")),

    AD_INF_GID_RESULT3(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.AD_INF)
        .setApplyIf(() -> ConfigASM.removeGlobalIDAdInfernos)
        .addCommonMixins("adInfernos.MixinEntityNetherSpider")),

    CHEST_LOOT_NERF_IF(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.AD_INF)
        .setApplyIf(() -> ConfigASM.arrowFixes)
        .addCommonMixins("adInfernos.MixinNetherHooks")),


    ADINFERNOS_CRASH_FIX(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.AD_INF)
        .setApplyIf(() -> ConfigASM.deathInfernosKillFix)
        .addCommonMixins("adInfernos.MixinNetherEvents")),


    SPM_SKELE(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.SPM)
        .setApplyIf(() -> ConfigASM.hardSkele)
        .addCommonMixins("specialMobs.MixinEntity_SpecialSkeleton")),


    APLUS_MAIN(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.APLUS)
        .setApplyIf(() -> ConfigASM.animalPlusUP)
        .addCommonMixins("animalPlus.MixinAnimalsPlus")),

    APLUS_ENTITY(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.APLUS)
        .setApplyIf(() -> ConfigASM.aPlusGlobalRegDisable)
        .addCommonMixins("animalPlus.MixinEntityManager")),


    RING_RF(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.EXU)
        .setApplyIf(() -> ConfigASM.exuRing)
        .addCommonMixins("extraUtils.MixinAngelRing")),

    AD_INF_GID(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.AD_INF)
        .addRequiredMod(TargetMods.TBC)
        .setApplyIf(() -> ConfigASM.removeGlobalIDAdInfernos)
        .addCommonMixins("adInfernos.MixinNetherEntitys")),


    CQ_CASCADING_WG_FIX(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.CQ)
        .setApplyIf(() -> ConfigASM.cascadingWorldGenFixCQ)
        .addCommonMixins("CQ.MixinBuildHelper")),

    CQ_LOG_SPAMM(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.CQ)
        .setApplyIf(() -> ConfigASM.CQLogSpamFix)
        .addCommonMixins("CQ.MixinMobZombiePig")),

    CQ_LOG_SPAMM1(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.CQ)
        .setApplyIf(() -> ConfigASM.CQLogSpamFix)
        .addCommonMixins("CQ.MixinWorldGeneratorNew")),

    CQ_CASCADING_WG_FIX1(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.CQ)
        .setApplyIf(() -> ConfigASM.cascadingWorldGenFixCQ)
        .addCommonMixins("CQ.MixinBuilderNether")),

    CQ_CASCADING_WG_FIX2(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.CQ)
        .setApplyIf(() -> ConfigASM.cascadingWorldGenFixCQ)
        .addCommonMixins("CQ.MixinBuilderBlockData")),


   // DUMMYCORE_VERSION_CHECKER_DISABLE1(new MixinBuilder().setPhase(Phase.LATE)
    //    .addRequiredMod(TargetMods.DUMMYCORE)
     //   .setApplyIf(() -> ConfigASM.disableDummyVersionChecker)
     //   .addCommonMixins("dummyCore.MixinModVersionChecker")),

    DUMMYCORE_VERSION_CHECKER_DISABLE2(new MixinBuilder().setPhase(Phase.LATE)
        .addRequiredMod(TargetMods.DUMMYCORE)
       .setApplyIf(() -> ConfigASM.disableDummyVersionChecker)
        .addCommonMixins("dummyCore.MixinThreadURICheck")),


    ;

    private final MixinBuilder builder;

    Mixins(MixinBuilder builder) {
        this.builder = builder;
    }

    @Nonnull
    @Override
    public MixinBuilder getBuilder() {
        return builder;
    }
}
