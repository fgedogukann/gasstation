package com.gasstationanomaly.item;

import com.gasstationanomaly.GasStationAnomaly;
import com.gasstationanomaly.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, GasStationAnomaly.MOD_ID);

    public static final RegistryObject<ProductItem> EGG_PACK = ITEMS.register("egg_pack",
            () -> new ProductItem(new Item.Properties().stacksTo(16), 5));

    public static final RegistryObject<Item> STORE_SHELF = ITEMS.register("store_shelf",
            () -> new BlockItem(ModBlocks.STORE_SHELF.get(), new Item.Properties()));

    private ModItems() {
    }
}
