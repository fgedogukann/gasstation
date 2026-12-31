package com.gasstationanomaly;

import com.gasstationanomaly.block.ModBlocks;
import com.gasstationanomaly.block.entity.ModBlockEntities;
import com.gasstationanomaly.entity.ModEntities;
import com.gasstationanomaly.item.ModCreativeTabs;
import com.gasstationanomaly.item.ModItems;
import com.gasstationanomaly.network.ModNetwork;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(GasStationAnomaly.MOD_ID)
public class GasStationAnomaly {
    public static final String MOD_ID = "gasstationanomaly";

    public GasStationAnomaly() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modBus);
        ModEntities.ENTITIES.register(modBus);
        ModCreativeTabs.TABS.register(modBus);

        modBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(ModNetwork::register);
    }
}
