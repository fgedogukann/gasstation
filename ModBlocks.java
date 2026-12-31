package com.gasstationanomaly.block;

import com.gasstationanomaly.GasStationAnomaly;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, GasStationAnomaly.MOD_ID);

    public static final RegistryObject<Block> STORE_SHELF = BLOCKS.register("store_shelf",
            () -> new StoreShelfBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).noOcclusion()));

    private ModBlocks() {
    }
}
