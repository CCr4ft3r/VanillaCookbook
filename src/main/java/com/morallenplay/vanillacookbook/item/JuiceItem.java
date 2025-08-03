package com.morallenplay.vanillacookbook.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumables;

public class JuiceItem extends ContainerItem {

    public JuiceItem(Properties properties) {
        super(properties.component(DataComponents.CONSUMABLE, Consumables.defaultDrink().build()));
    }

    public JuiceItem(Properties properties, boolean hasFoodEffectTooltip) {
        super(properties.component(DataComponents.CONSUMABLE, Consumables.defaultDrink().build()), hasFoodEffectTooltip, false);
    }

    public JuiceItem(Properties properties, boolean hasFoodEffectTooltip, boolean hasCustomTooltip) {
        super(properties.component(DataComponents.CONSUMABLE, Consumables.defaultDrink().build()), hasFoodEffectTooltip, hasCustomTooltip);
    }

    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.DRINK;
    }
}