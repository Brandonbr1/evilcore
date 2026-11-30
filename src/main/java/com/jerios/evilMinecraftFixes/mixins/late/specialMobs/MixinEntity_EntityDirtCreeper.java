package com.jerios.evilMinecraftFixes.mixins.late.specialMobs;

import com.jerios.evilMinecraftFixes.ducks.IGetCreeperProps;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.Entity;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import toast.specialMobs.entity.creeper.EntityDirtCreeper;
import toast.specialMobs.entity.creeper.Entity_SpecialCreeper;

@Mixin(EntityDirtCreeper.class)
public class MixinEntity_EntityDirtCreeper extends Entity_SpecialCreeper {

    public MixinEntity_EntityDirtCreeper(World world) {
        super(world);
    }

    @WrapWithCondition(method = "explodeByType", at= @At(value = "INVOKE", target = "Ltoast/specialMobs/MobHelper;dirtExplode(Lnet/minecraft/entity/Entity;I)V"), remap = false)
    private boolean doNotExecuteMoreThanOnce(Entity exploder, int z) {
        if (((IGetCreeperProps)exploder).getHasCreeperExploded()){
            return false;
        }

        return true;
    }

    @Redirect(method = "explodeByType", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;createExplosion(Lnet/minecraft/entity/Entity;DDDFZ)Lnet/minecraft/world/Explosion;", ordinal = 0))
    private Explosion evil$redirectCharged(World instance, Entity p_72876_1_, double p_72876_2_, double p_72876_4_, double p_72876_6_, float p_72876_8_, boolean p_72876_9_,
                                           @Local(ordinal = 0, argsOnly = true) boolean powered) {
        if (this.timeSinceIgnited >= this.fuseTime) {
            this.setCreeperState(-1);
            timeSinceIgnited = 0;
        }
        float power = powered ? (float)this.explosionRadius * 2.0F : (float)this.explosionRadius;
       return this.worldObj.createExplosion(this, this.posX, this.posY, this.posZ, power, false);
    }
}
