package com.gasstationanomaly.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** Markette satılabilen her ürünün temel sınıfı. */
public class ProductItem extends Item {
    private final int price;

    public ProductItem(Properties properties, int price) {
        super(properties);
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.gasstationanomaly.price", price)
                .withStyle(ChatFormatting.GOLD));
    }
}
