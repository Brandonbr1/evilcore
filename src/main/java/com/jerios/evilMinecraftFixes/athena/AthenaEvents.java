package com.jerios.evilMinecraftFixes.athena;

import com.jerios.evilMinecraftFixes.Evil;
import com.jerios.evilMinecraftFixes.cfg.Config;
import com.jerios.evilMinecraftFixes.savedata.EvilData;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import java.util.List;
import java.util.Random;

public class AthenaEvents {



    @SubscribeEvent
    public void witherDeath(LivingDeathEvent event) {
        if (!event.entityLiving.worldObj.isRemote) {
            if (event.entityLiving instanceof EntityWither) {
                EntityWither wither = (EntityWither) event.entityLiving;
                World world =  wither.worldObj;
                EntityWitherDeathManager deathManager = new EntityWitherDeathManager(world);
                deathManager.setLocationAndAngles(wither.posX + 0.5D, wither.posY, wither.posZ + 0.5D, 0.0F, 0.0F);
                world.spawnEntityInWorld(deathManager);
            }
        }
    }

    @SubscribeEvent
    public void damageCap(LivingHurtEvent hurtEvent) {

      Entity e=  hurtEvent.source.getEntity();


        if (hurtEvent.entity instanceof EntityWither) {
            EntityWither wither = (EntityWither) hurtEvent.entity;

            if (wither.getHealth() <= wither.getMaxHealth() / 2.3F) {
                hurtEvent.ammount *= 0.3f;
            }

            hurtEvent.ammount = Math.min(15, hurtEvent.ammount);


            if (e instanceof EntityPlayer ) {
                EntityPlayer p = (EntityPlayer) e;

                World world = p.worldObj;
                World worldWither = wither.worldObj;
                if (!worldWither.isRemote && !world.isRemote) {

                    if (wither.isArmored()) {

                        if (EvilData.get(p.worldObj).isAgressiveStage1())
                        {
                            p.hurtTime--;
                            if (world.rand.nextInt(8) == 0) {
                                damamgeTools(p, world);

                            }

                        }

                        if ( EvilData.get(p.worldObj).isAgressiveStage2())
                        {
                            p.hurtTime--;
                            if (world.rand.nextInt(10) == 0) {
                                damamgeTools(p, world);
                            }
                            p.attackEntityFrom(DamageSource.causeMobDamage(wither), 1);

                        }

                        if ( EvilData.get(p.worldObj).isAgressiveStage3())
                        {
                            p.hurtTime--;
                            if (world.rand.nextInt(12) == 0) {
                                damamgeTools(p, world);
                            }
                        }
                    }

                }

            }
        }


        if (hurtEvent.entity instanceof EntitySkeleton) {
            EntitySkeleton ske = (EntitySkeleton) hurtEvent.entity;
            WitherProps props = WitherProps.get(ske);
            if (props != null) {

                if (props.immuneToExplosions) {
                    if (hurtEvent.source.isExplosion() && hurtEvent.source.isFireDamage()) {
                        hurtEvent.setCanceled(true);
                    }
                }

            }

        }
    }

    private void damamgeTools(EntityPlayer p, World world) {
            for (int j = 0; j < 4; j++) {
                ItemStack[] g = p.inventory.armorInventory;


                for (int k = 0; k < g.length; k++) {
                    ItemStack stack = g[k];

                    if (stack != null && stack.getItem() != null) {
                        stack.damageItem(p.worldObj.rand.nextInt(4) + 2, p);
                    }

                }


            }

            ItemStack heildItem = p.inventory.getCurrentItem();

            if (heildItem != null && heildItem.getItem() != null) {
                if (heildItem.isItemStackDamageable()) {
                    heildItem.damageItem(p.worldObj.rand.nextInt(16) + 2, p);
                }
            }

    }

    @SubscribeEvent
    public void mobTickEvent(LivingEvent.LivingUpdateEvent event) {

        if (event.entityLiving instanceof EntityWither) {
            EntityWither wither = (EntityWither) event.entityLiving;
            World world = wither.worldObj;

            Random random  =new Random();

            boolean desperateWither = wither.getHealth() <= 45;

            List list = wither.worldObj.getEntitiesWithinAABBExcludingEntity(wither, wither.boundingBox.expand(64, 32, 64));


            if (random.nextInt(320) == 0) {


                for (int i = 0; i < list.size(); i++) {

                    Entity entity = (Entity) list.get(i);
                    if (entity instanceof EntityLivingBase) {
                        EntityLivingBase base = (EntityLivingBase) entity;

                        if (base instanceof EntityPlayer) {
                           // for (int j = 0; j < 21; j++) {
                                System.out.println("pushback");
                                EntityPlayer player = (EntityPlayer) base;

                                double dx = player.posX - wither.posX;
                                double dy = player.posY - wither.posY;
                                double dz = player.posZ - wither.posZ;
                                double dir = MathHelper.sqrt_double(dx * dx + dy * dy + dz * dz);
                                if (dir < 7) {
                                    dir *= (8 - dir);
                                }
                                System.out.println(dir);
                                double pull = 0.65D; // 0.85D; //0.65D;
                                player.motionX += dx / dir * pull * 0.8D;
                                player.motionY += dy / dir * pull * 0.8D;
                                player.motionZ += dz / dir * pull * 0.8D;

                     //       }


                        }
                    }

                }
            }




            if (!world.isRemote) {

                WitherProps props = WitherProps.get(wither);
                if (props == null) return;

                props.ticks++;

                if (wither.func_82212_n() > 0 && wither.func_82212_n() < 20) {
                    for (int i = 0; i < 5; i++) {
                        world.newExplosion(wither, wither.posX - i, wither.posY - i, wither.posZ - i, 4.0F, true,true);

                        world.newExplosion(wither, wither.posX + i, wither.posY + i, wither.posZ + i, 4.0F,true, true);

                        world.newExplosion(wither, wither.posX + i, wither.posY - i, wither.posZ - i, 4.0F,true, true);

                        world.newExplosion(wither, wither.posX - i, wither.posY + i, wither.posZ + i, 4.0F,true, true);

                        world.newExplosion(wither, wither.posX + i, wither.posY - i, wither.posZ + i, 4.0F,true, true);

                        world.newExplosion(wither, wither.posX - i, wither.posY + i, wither.posZ - i, 4.0F,true, true);

                    }
                }


                if (wither.isArmored()) {
                    wither.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(1.1D);
                    // 64 blocks instead of 32
                 //   List list = wither.worldObj.getEntitiesWithinAABBExcludingEntity(wither, wither.boundingBox.expand(64,32,64));


                        if (props.ticks % Config.healTimer == 0) {
                            wither.heal(Config.healAmm);
                        }


                    for (int i = 0; i < list.size(); i++) {

                        Entity entity = (Entity) list.get(i);

                        if (entity instanceof EntityLivingBase) {
                            EntityLivingBase base = (EntityLivingBase) entity;
                            if (!(base instanceof IMob)) {
                                base.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 300, 2));
                                base.addPotionEffect(new PotionEffect(Potion.digSlowdown.id, 300, 4));
                                base.addPotionEffect(new PotionEffect(Potion.hunger.id, 300, 4));
                            }

                            if (base instanceof EntityPlayer) {

                                EntityPlayer player = (EntityPlayer) base;


                                // new

                                if (desperateWither) {
                                    player.addPotionEffect(new PotionEffect(Potion.confusion.id, 300, 4));

                                    if (props.ticks % 1200 == 0 || world.rand.nextInt(150) == 0) {
                                        player.addPotionEffect(new PotionEffect(Potion.blindness.id, 60, 4));

                                    }


                                    if (world.rand.nextBoolean()) {
                                        player.hurtTime--;
                                        if (random.nextBoolean()) {
                                            damamgeTools(player, world);
                                        }
                                    }

                                    if (world.rand.nextInt(24) == 0) {


                                            int YP = MathHelper.floor_double(wither.posY);
                                            int i1 = MathHelper.floor_double(wither.posX);
                                            int j1 = MathHelper.floor_double(wither.posZ);
                                            boolean flag = false;

                                            for (int l1 = -1; l1 <= 5; ++l1)
                                            {
                                                for (int i2 = -1; i2 <= 5; ++i2)
                                                {
                                                    for (int j_ = -3; j_ <= 5; ++j_)
                                                    {
                                                        int j2 = i1 + l1;
                                                        int k = YP + j_;
                                                        int l = j1 + i2;
                                                        Block block = world.getBlock(j2, k, l);

                                                        if (!block.isAir(world, j2, k, l) && block.canEntityDestroy(world, j2, k, l, wither))
                                                        {
                                                            flag = world.func_147480_a(j2, k, l, true) || flag;
                                                        }
                                                    }
                                                }
                                            }


                                            props.forcePinchMode = true;






                                        if (props.ticks % 180 == 0) {
                                            for (int j = 0; j < 4 + world.rand.nextInt(2); j++) {
                                                Evil.spawnSkeketonMinionNearPlayer(new EntitySkeleton(world), world, player, null);
                                            }
                                        }

                                    }

                                }

                                // TODO: ADD CHARGE ATTACK! IDK HOW THO


                                if (props.ticks % 180 == 0) {
                                    for (int j = 0; j < 4 + world.rand.nextInt(2); j++) {
                                        Evil.spawnSkeketonMinionNearPlayer(new EntitySkeleton(world), world, player, null);
                                    }
                                }




                                if (world.rand.nextInt(16) == 0) {
                                    damamgeTools(player, world);

                                }


                            }
                        }

                    }



                    if (wither.getHealth() <= wither.getMaxHealth() / 1.8F) {
                        if (!props.exploded) {
                            // fire
                            world.newExplosion(wither, wither.posX, wither.posY, wither.posZ, 8.0F, true, true);
                            props.exploded = true;
                        }
                    }


                }

            }



        }
    }


    @SubscribeEvent
    public void onAthenaDeath(LivingDeathEvent deathEvent) {
        if (deathEvent.entityLiving instanceof EntityWither) {
            EntityWither wither = (EntityWither) deathEvent.entityLiving;

            if (!wither.worldObj.isRemote) {
                if (!EvilData.get(wither.worldObj).isAgressiveStage3()) {
                    EvilData.get(wither.worldObj).increaseAthenaDeath();
                }
            }
        }

    }


}
