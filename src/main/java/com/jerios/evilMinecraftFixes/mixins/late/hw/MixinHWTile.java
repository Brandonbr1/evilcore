package com.jerios.evilMinecraftFixes.mixins.late.hw;

import CoroUtil.IChunkLoader;
import hostileworlds.block.TileEntitySourceInvasion;
import hostileworlds.quest.InvasionSourceBreakEvent;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraftforge.common.ForgeChunkManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.HashSet;
import java.util.Set;

@Mixin(TileEntitySourceInvasion.class)
public class MixinHWTile implements IChunkLoader {

    @Unique
    public ForgeChunkManager.Ticket ticket = null;

    public void setChunkTicket(ForgeChunkManager.Ticket parTicket) {
        if (this.ticket != null && parTicket != this.ticket) {
            ForgeChunkManager.releaseTicket(this.ticket);
        }

        this.ticket = parTicket;
    }

    public void forceChunkLoading(int chunkX, int chunkZ) {
        if (this.ticket != null) {
            ChunkCoordIntPair myChunk = new ChunkCoordIntPair(chunkX, chunkZ);
            ForgeChunkManager.forceChunk(this.ticket, myChunk);
            ForgeChunkManager.reorderChunk(this.ticket, myChunk);
        }
    }



}
