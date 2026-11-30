package com.jerios.evilMinecraftFixes.mixins.late.hw;

import CoroUtil.OldUtil;
import CoroUtil.componentAI.ICoroAI;
import CoroUtil.componentAI.jobSystem.JobBase;
import CoroUtil.componentAI.jobSystem.JobManager;
import CoroUtil.formation.Formation;
import com.jerios.evilMinecraftFixes.hw.HWServerTickHandler;
import hostileworlds.HostileWorlds;
import hostileworlds.ServerTickHandler;
import hostileworlds.ai.jobs.JobGroupHorde;
import hostileworlds.entity.monster.ZombieMiner;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.util.ChunkCoordinates;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.ArrayList;
import java.util.List;

@Mixin(JobGroupHorde.class)
public class MixinJobGroupHorde extends JobBase {
    public MixinJobGroupHorde(JobManager parJm) {
        super(parJm);
    }

   @Shadow
   public long huntRange = 24L;
    @Shadow  public ChunkCoordinates attackCoord;
    @Shadow  public EntityLivingBase leader = null;
    @Shadow    public int lifeTime = 0;
    @Shadow   public int lifeTimeMax = 96000;



    /**
     * @author
     * @reason
     */
    @Overwrite(remap = false)
    public void tick() {
        super.tick();
        ++this.lifeTime;
        if (!(this.ent instanceof ZombieMiner) && this.lifeTime > this.lifeTimeMax) {
            this.ent.setDead();
        } else {
            boolean attackCurse = false;

            try {
                if (this.ent.worldObj.getWorldTime() % 80L == 0L) {
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            if (this.attackCoord == null && HWServerTickHandler.getWorldDirectorFromDimension(ent.worldObj.provider.dimensionId) != null) {
          //      WorldDirectorMultiDim var10000 = ServerTickHandler.wd;
                if (HWServerTickHandler.getWorldDirectorFromDimension(ent.worldObj.provider.dimensionId).coordCurses.get(this.ent.worldObj.provider.dimensionId) != null) {
                 //   var10000 = ServerTickHandler.wd;
                    if (((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(ent.worldObj.provider.dimensionId).coordCurses.get(this.ent.worldObj.provider.dimensionId)).size() > 0) {
                      //  WorldDirectorMultiDim var10001 = ServerTickHandler.wd;
                        this.attackCoord = (ChunkCoordinates)((ArrayList)HWServerTickHandler.getWorldDirectorFromDimension(ent.worldObj.provider.dimensionId).coordCurses.get(this.ent.worldObj.provider.dimensionId)).get(0);
                    }
                }
            }

            this.checkCoord();
            if (this.ent.worldObj.getBlock((int)this.ent.posX, (int)this.ent.posY - 1, (int)this.ent.posZ) != HostileWorlds.blockBloodyCobblestone) {
            }

            if (this.ent.isInWater()) {
                EntityLiving var13 = this.ent;
                var13.motionY += (double)0.05F;
                if (Math.sqrt(this.ent.motionX * this.ent.motionX + this.ent.motionZ * this.ent.motionZ) < (double)0.1F) {
                    this.ent.moveFlying(0.0F, 0.1F, 0.1F);
                }
            }

            if (this.ent.onGround && this.ent.isCollidedHorizontally) {
                OldUtil.jump(this.ent);
            }

            if (this.ent instanceof ZombieMiner) {
                attackCurse = true;
            } else {
                this.huntRange = 3L;
                float teleportRange = 30.0F;
                int findLeaderRange = 60;
                int minPlayerDist = 60;
                if (this.leader == null && this.ent.worldObj.getWorldTime() % 200L == 0L) {
                    List<Entity> ents = this.ent.worldObj.getEntitiesWithinAABBExcludingEntity(this.ent, this.ent.boundingBox.expand((double)findLeaderRange, (double)findLeaderRange, (double)findLeaderRange));

                    for(int i = 0; i < ents.size(); ++i) {
                        if (ents.get(i) instanceof ZombieMiner && !((Entity)ents.get(i)).isDead) {
                            this.leader = (EntityLivingBase)ents.get(i);
                            break;
                        }
                    }
                }

                if (this.leader != null && !this.leader.isDead) {
                    if (this.isInFormation() && !(this.ai.activeFormation.leaderTarget instanceof ZombieMiner) && this.leader instanceof ICoroAI) {
                        Formation fm = null;
                        if (!(this.ai.activeFormation.leaderEnt instanceof ZombieMiner)) {
                            this.ai.activeFormation.leaderEnt = (EntityLiving)this.leader;
                        }
                    }

                    float dist = this.ent.getDistanceToEntity(this.leader);
                    if (this.entInt.getAIAgent().entityToAttack == null) {
                        EntityPlayer entP = this.ent.worldObj.getClosestPlayerToEntity(this.ent, (double)minPlayerDist);
                        if (!(dist > teleportRange) || entP != null && this.ent.canEntityBeSeen(entP) || entP != null && this.leader.canEntityBeSeen(entP)) {
                            if (dist > (float)this.huntRange && this.ent.getNavigator().noPath() && this.ent.onGround && this.ent.worldObj.getWorldTime() % 10L == 0L) {
                                this.entInt.getAIAgent().walkTo(this.ent, (int)this.leader.posX, (int)this.leader.posY, (int)this.leader.posZ, 64.0F, 600, 1);
                            }
                        } else {
                            this.ent.setPosition(this.leader.posX, this.leader.posY, this.leader.posZ);
                            this.ent.getNavigator().setPath((PathEntity)null, (double)0.0F);
                            this.entInt.getAIAgent().jobMan.getPrimaryJob().ticksBeforeFormationRetry = 0;
                            this.entInt.getAIAgent().jobMan.getPrimaryJob().ticksBeforeCloseCombatRetry = 0;
                        }
                    }
                } else {
                    this.leader = null;
                    attackCurse = true;
                }
            }

            if (attackCurse) {
                this.huntRange = 3L;
                int pfRange = 128;
                if (this.ent instanceof ZombieMiner) {
                    this.huntRange = 3L;
                    pfRange = 512;
                }

                if (this.attackCoord != null && this.ent.getDistance((double)this.attackCoord.posX, (double)this.attackCoord.posY, (double)this.attackCoord.posZ) > (double)this.huntRange) {
                    if (this.ent.getNavigator().getPath() != null) {
                    }

                    if (this.entInt.getAIAgent().entityToAttack == null && this.ent.getNavigator().noPath() && this.ent.onGround) {
                        this.entInt.getAIAgent().walkTo(this.ent, this.attackCoord.posX, this.attackCoord.posY, this.attackCoord.posZ, (float)pfRange, 600, 1);
                    }
                }
            }

        }
    }

    @Shadow
    public void checkCoord() {}

}
