package com.gasstationanomaly.network;

import com.gasstationanomaly.GasStationAnomaly;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ModNetwork {
    private static final String PROTOCOL_VERSION = "1";
    private static SimpleChannel channel;

    public static void register() {
        channel = NetworkRegistry.newSimpleChannel(
                new ResourceLocation(GasStationAnomaly.MOD_ID, "main"),
                () -> PROTOCOL_VERSION,
                PROTOCOL_VERSION::equals,
                PROTOCOL_VERSION::equals);
        // POS paketleri (fiyat girme, ÖDE) burada kaydedilecek.
    }

    public static SimpleChannel channel() {
        return channel;
    }

    private ModNetwork() {
    }
}
