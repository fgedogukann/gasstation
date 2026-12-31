package com.gasstationanomaly.block.entity;

import com.gasstationanomaly.GasStationAnomaly;
import com.gasstationanomaly.block.ModBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, GasStationAnomaly.MOD_ID);

    public static final RegistryObject<BlockEntityType<StoreShelfBlockEntity>> STORE_SHELF =
            BLOCK_ENTITIES.register("store_shelf", () -> BlockEntityType.Builder
                    .of(StoreShelfBlockEntity::new, ModBlocks.STORE_SHELF.get())
                    .build(null));

    private ModBlockEntities() {
    }
}
