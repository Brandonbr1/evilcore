package com.jerios.evilMinecraftFixes.cfg;

import com.gtnewhorizon.gtnhlib.config.Config;
import com.gtnewhorizon.gtnhlib.config.ConfigurationManager;

@Config(modid = "evilerMinecraftASM", category = "EvilerMinecraftFixes")
@Config.RequiresMcRestart
public class ConfigASM {

    private ConfigASM() {

    }

    @Config.Comment("Infernal Mobs grace Period(-1 to disable)")
    @Config.DefaultInt(18000)
    public static int grace;

    @Config.Comment("Use Faster Math?")
    @Config.DefaultBoolean(true)
    public static boolean math;

    @Config.Comment("Faster Fire spreading?")
    @Config.DefaultBoolean(true)
    public static boolean betaFireSpread;

    @Config.Comment("Make Jean Harder?")
    @Config.DefaultBoolean(true)
    public static boolean jeanHarder;

    @Config.Comment("Athena?")
    @Config.DefaultBoolean(true)
    public static boolean athenaWither ;

    @Config.Comment("Harder Creeper?")
    @Config.DefaultBoolean(true)
    public static boolean hardCreeper ;

    @Config.Comment("Fix Better Jungle Bugs?")
    @Config.DefaultBoolean(true)
    public static boolean betterJungleBugFix ;

    @Config.Comment("Harder Ghasts?")
    @Config.DefaultBoolean(true)
    public static boolean hardGhast ;

    @Config.Comment("Harder Skeletons?")
    @Config.DefaultBoolean(true)
    public static boolean hardSkele ;

    @Config.Comment("Add Player Races?")
    @Config.DefaultBoolean(true)
    public static boolean playerRaces ;

    @Config.Comment("Fix Broken Ore Gen")
    @Config.DefaultBoolean(true)
    public static boolean fixOreGen ;

    @Config.Comment("Longer Sleep?")
    @Config.DefaultBoolean(true)
    public static boolean longerSleep ;

    @Config.Comment("Nerf XP Levels of ORES?")
    @Config.DefaultBoolean(true)
    public static boolean nerfXPLevelOres ;

    @Config.Comment("Disable HW log spam")
    @Config.DefaultBoolean(true)
    public static boolean hwSpam ;

    @Config.Comment("Particle Recipe Change?")
    @Config.DefaultBoolean(true)
    public static boolean particleRecipeChange ;

    @Config.Comment("Enable Infernal Mobs Fixes?")
    @Config.DefaultBoolean(true)
    public static boolean IFFixes ;

    @Config.Comment("Chemical X works on Special Mobs?")
    @Config.DefaultBoolean(true)
    public static boolean chemXSpecialMobsWorks ;

    @Config.Comment("Adds QOL improvements to the thrist, and fixes some bugs")
    @Config.DefaultBoolean(true)
    public static boolean thirstChanges ;

    @Config.Comment("Fix crash with herobrine")
    @Config.DefaultBoolean(true)
    public static boolean arrowFixes ;

    @Config.Comment("Fix crash with killing yourself with instant damage with ad infernos")
    @Config.DefaultBoolean(true)
    public static boolean deathInfernosKillFix ;

    @Config.Comment("Remove AD Infernos Global IDS for everything except Herobrine")
    @Config.DefaultBoolean(true)
    public static boolean removeGlobalIDAdInfernos ;

    @Config.Comment("Fix CQ cascading WorldGen")
    @Config.DefaultBoolean(true)
    public static boolean cascadingWorldGenFixCQ ;

    @Config.Comment("Disable CQ Log Spam")
    @Config.DefaultBoolean(true)
    public static boolean CQLogSpamFix ;

    @Config.Comment("Disable Dummy Core Version Checker")
    @Config.DefaultBoolean(true)
    public static boolean disableDummyVersionChecker ;

    @Config.Comment("Disable Animal Plus Update checker")
    @Config.DefaultBoolean(true)
    public static boolean animalPlusUP ;


    @Config.Comment("Disable Animal Plus Global Registry")
    @Config.DefaultBoolean(true)
    public static boolean aPlusGlobalRegDisable ;

    @Config.Comment("Extra Utilities Ring needs RF")
    @Config.DefaultBoolean(true)
    public static boolean exuRing ;


    @Config.Comment("Make cloud boots as good as iron")
    @Config.DefaultBoolean(true)
    public static boolean buffClouldBoots ;

    @Config.Comment("Disable the Ore boss gaining full HP when low HP")
    @Config.DefaultBoolean(true)
    public static boolean disableOreBossInstaHp ;

    @Config.Comment("Add New Ore Boss phase")
    @Config.DefaultBoolean(true)
    public static boolean newOreBossPhase ;

    @Config.Comment("Make dangerous plant killable")
    @Config.DefaultBoolean(true)
    public static boolean dangerousPlantFix ;

    @Config.Comment("Remove Global Entities from Fake Ores")
    @Config.DefaultBoolean(true)
    public static boolean removeGlobalEntityRegOres ;

    @Config.Comment("Ore Attack!")
    @Config.DefaultBoolean(true)
    public static boolean oreAttack ;

    @Config.Comment("Fix MovePlus log spam, and enable hunger deprecation on moves")
    @Config.DefaultBoolean(true)
    public static boolean movePlusFix ;

    @Config.Comment("Fix broke HEE music")
    @Config.DefaultBoolean(true)
    public static boolean hEEMusicFix ;

    @Config.Comment("Dragon Always gives effects on bite attack?")
    @Config.DefaultBoolean(true)
    public static boolean alwaysEffects ;

    @Config.Comment("Increase Block Wielder HP")
    @Config.DefaultBoolean(true)
    public static boolean blockWilderBuff ;

    @Config.Comment("Hostile World test cfg")
    @Config.DefaultBoolean(true)
    public static boolean hwInvasionBug ;

    @Config.Comment("Increase Fire Worm HP")
    @Config.DefaultBoolean(true)
    public static boolean fireWormHPIncrease ;

    @Config.Comment("HW TILE EXTENSION")
    @Config.DefaultBoolean(true)
    public static boolean tileHW ;

    @Config.Comment("Zombie Awareness works in multiple dimensions")
    @Config.DefaultBoolean(true)
    public static boolean multiWorldZombieAwareness ;

    @Config.Comment("Add additional gravestone content?")
    @Config.DefaultBoolean(true)
    public static boolean gravestoneAdditions ;

    @Config.Comment("Source Invasion Block harder to break, and is impossible to drop")
    @Config.DefaultBoolean(true)
    public static boolean invasionBlock ;

    @Config.Comment("Buff Mutants")
    @Config.DefaultBoolean(true)
    public static boolean buffMutants ;

    @Config.Comment("Increased Spawning")
    @Config.DefaultBoolean(true)
    public static boolean increasedSpawning ;

    @Config.Comment("{test} make ender deamon structure thing try and spawn")
    @Config.DefaultBoolean(true)
    public static boolean decoratorEnchancedIsland ;

    @Config.Comment("Bomby Fixes")
    @Config.DefaultBoolean(true)
    public static boolean bomby ;


    @Config.Comment("Harder Endermen")
    @Config.DefaultBoolean(true)
    public static boolean harderEndermen ;


    @Config.Comment("Zombie agression for villagers is swapped for players.")
    @Config.DefaultBoolean(true)
    public static boolean agressiveZombies ;

    @Config.Comment("Rare Spawners")
    @Config.DefaultBoolean(true)
    public static boolean rareSpawners ;

    @Config.Comment("HEE Tweaks")
    @Config.DefaultBoolean(true)
    public static boolean HeeTweaks ;


    @Config.Comment("Dynamic Difficulty System for Special AI")
    @Config.DefaultBoolean(true)
    public static boolean specialAIDDS ;

    @Config.Comment("Hard Dragon")
    @Config.DefaultBoolean(true)
    public static boolean hardDragom ;

    @Config.Comment("Hard Dragon WEIGHT SUPER")
    @Config.DefaultInt(10)
    public static int weightSuperDragon;

    @Config.Comment("Hard Dragon Max Damage For BloodLust")
    @Config.DefaultFloat(1.0F)
    public static float maxDragonDamage;

   // @Config.Comment("Nerf the hungey mobs")
   // @Config.DefaultBoolean(true)
   // public static boolean hungeyMobsNerf ;

    @Config.Comment("Particle Glove consumes Thirst")
    @Config.DefaultBoolean(true)
    public static boolean PGGloveThirst ;

    @Config.Comment("DI UPDATE CHECKER OFF")
    @Config.DefaultBoolean(true)
    public static boolean DIUpCheck ;

    @Config.Comment("Hardcore apple buff")
    @Config.DefaultBoolean(true)
    public static boolean hardcoreApple ;

    @Config.Comment("Turtle Armour now get damaged when revive effect is used")
    @Config.DefaultBoolean(true)
    public static boolean nerfCQArmor;

    @Config.Comment("ORE TEST")
    @Config.DefaultBoolean(true)
    public static boolean ORE;

    public static void init() {

    }



 static {
     ConfigurationManager.registerConfig(ConfigASM.class);
 }



}
