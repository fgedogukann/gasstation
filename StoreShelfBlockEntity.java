package com.gasstationanomaly.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class StoreShelfBlockEntity extends BlockEntity {
    public static final int MAX_STOCK = 16;
    private static final String STOCK_KEY = "Stock";

    private int stock;

    public StoreShelfBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.STORE_SHELF.get(), pos, state);
    }

    public int getStock() {
        return stock;
    }

    /** Raf doluysa false döner. */
    public boolean addOne() {
        if (stock >= MAX_STOCK) {
            return false;
        }
        stock++;
        sync();
        return true;
    }

    private void sync() {
        setChanged();
        if (level != null) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt(STOCK_KEY, stock);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        stock = tag.getInt(STOCK_KEY);
    }

    @Override
    public CompoundTag getUpdateTag() {
        return saveWithoutMetadata();
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
