package com.jerios.evilMinecraftFixes.mixins.late.hw;

import CoroUtil.quest.PlayerQuestManager;
import CoroUtil.quest.PlayerQuests;
import com.jerios.evilMinecraftFixes.hw.HWServerTickHandler;
import hostileworlds.HostileWorlds;
import hostileworlds.ServerTickHandler;
import hostileworlds.ai.WorldDirectorMultiDim;
import hostileworlds.ai.invasion.WorldEvent;
import hostileworlds.block.TileEntitySourceInvasion;
import hostileworlds.entity.EntityMeteorite;
import hostileworlds.quest.InvasionSourceBreakEvent;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.ArrayList;

@Mixin(EntityMeteorite.class)
public class MixinEntityMetorite extends Entity {

   @Shadow public WorldEvent invasion = null;

    public MixinEntityMetorite(World worldIn) {
        super(worldIn);
    }

    /**
     * @author Jerios
     * @reason
     */
    @Overwrite(remap = false)
    public void updateInvasionInfo(int x, int y, int z) {
        try {
            TileEntitySourceInvasion tEnt = (TileEntitySourceInvasion)this.worldObj.getTileEntity(x, y, z);
            if (tEnt != null) {
                this.invasion.coordSource = new ChunkCoordinates(tEnt.xCoord, tEnt.yCoord, tEnt.zCoord);
                ((ArrayList) HWServerTickHandler.getWorldDirectorFromDimension(dimension).coordInvasionSources.get(this.dimension)).add(this.invasion.coordSource);
            }

            PlayerQuests plQuests = PlayerQuestManager.i().getPlayerQuests(this.invasion.mainPlayerName);
            InvasionSourceBreakEvent aq = new InvasionSourceBreakEvent();
            if (aq != null) {
                aq.initCreateObject(plQuests);
                aq.initFirstTime(this.worldObj.provider.dimensionId);
                aq.initCustomData(this.invasion.coordSource, HostileWorlds.blockSourceInvasion);
                plQuests.questAdd(aq);
                plQuests.saveAndSyncPlayer();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }


    @Shadow
    protected void entityInit() {

    }

    @Shadow
    protected void readEntityFromNBT(NBTTagCompound tagCompund) {

    }

    @Shadow
    protected void writeEntityToNBT(NBTTagCompound tagCompound) {

    }
}
