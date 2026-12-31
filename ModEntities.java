package com.gasstationanomaly.entity;

import com.gasstationanomaly.GasStationAnomaly;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

/** Müşteri NPC'leri ve anomali varlıkları burada kaydedilecek. */
public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, GasStationAnomaly.MOD_ID);

    private ModEntities() {
    }
}
