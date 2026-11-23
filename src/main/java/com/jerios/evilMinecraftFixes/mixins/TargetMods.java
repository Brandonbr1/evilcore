package com.jerios.evilMinecraftFixes.mixins;

import javax.annotation.Nonnull;

import com.gtnewhorizon.gtnhmixins.builders.ITargetMod;
import com.gtnewhorizon.gtnhmixins.builders.TargetModBuilder;

public enum TargetMods implements ITargetMod {

    HWINVASION("HostileWorlds"),
    SPM("SpecialMobs"),
    BETTERJUNGLES("BetterJungles"),
    AD_INF("dextersnether"),
    ORE("fakeores"),
    ZA("ZAMod"),
    GRAVESTONE("GraveStone"),
    MP("moveplus"),
    MUTANT("MutantCreatures"),
    HARDCORE_WITHER("hardcorewither"),
    HEE("HardcoreEnderExpansion"),
    INFERNAL_MOBS("InfernalMobs"),
    DI("DamageIndicatorsMod"),
    CQ("chocolateQuest"),
    THIRST("thirstmod"),
    PM("ParticleMan"),
    EXU("ExtraUtilities"),
    SPEC_AI("SpecialAI"),
    DUMMYCORE("DummyCore.Utils.ModVersionChecker", true),
    APLUS("animalsPlus"),
    TBC("ThinkBigCore");

    private final TargetModBuilder builder;

    TargetMods(String clazz, boolean b) {
        this.builder = new TargetModBuilder().setTargetClass(clazz);
    }

    TargetMods(String mod) {
        this.builder = new TargetModBuilder().setModId(mod);
    }

    // TargetMods(String clazz, String modId) {
    // this.builder = new TargetModBuilder().setTargetClass(clazz).setModId(modId);
    // }

    @Nonnull
    @Override
    public TargetModBuilder getBuilder() {
        return builder;
    }
}
