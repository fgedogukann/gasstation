package com.gasstationanomaly.item;

import com.gasstationanomaly.GasStationAnomaly;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GasStationAnomaly.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.gasstationanomaly"))
                    .icon(() -> new ItemStack(ModItems.EGG_PACK.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.EGG_PACK.get());
                        output.accept(ModItems.STORE_SHELF.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }
}
