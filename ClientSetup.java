package com.gasstationanomaly.client;

import com.gasstationanomaly.GasStationAnomaly;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

/** Ekranlar (POS) ve renderer kayıtları burada yapılacak. */
@Mod.EventBusSubscriber(modid = GasStationAnomaly.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
    }

    private ClientSetup() {
    }
}
