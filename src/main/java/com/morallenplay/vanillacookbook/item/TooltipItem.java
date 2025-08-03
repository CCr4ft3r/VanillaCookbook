package com.morallenplay.vanillacookbook.item;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import com.morallenplay.vanillacookbook.setup.Config;
//import com.morallenplay.vanillacookbook.setup.Config;
import com.morallenplay.vanillacookbook.util.TooltipUtils;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.List;
import java.util.function.Consumer;

public class TooltipItem extends Item{
	private final boolean hasFoodEffectTooltip;
	private final boolean hasCustomTooltip;

	public TooltipItem(Properties properties) {
		super(properties);
		this.hasFoodEffectTooltip = false;
		this.hasCustomTooltip = false;
	}

	public TooltipItem(Properties properties, boolean hasFoodEffectTooltip) {
		super(properties);
		this.hasFoodEffectTooltip = hasFoodEffectTooltip;
		this.hasCustomTooltip = false;
	}

	public TooltipItem(Properties properties, boolean hasFoodEffectTooltip, boolean hasCustomTooltip) {
		super(properties);
		this.hasFoodEffectTooltip = hasFoodEffectTooltip;
		this.hasCustomTooltip = hasCustomTooltip;
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
		if (this.hasCustomTooltip && Config.FOOD_SPECIAL_TOOLTIPS.get()) {
			MutableComponent textEmpty = TooltipUtils.getTranslation("tooltip." + BuiltInRegistries.ITEM.getKey(this).getPath());
			tooltipAdder.accept(textEmpty.withStyle(ChatFormatting.BLUE));
		}

		if (this.hasFoodEffectTooltip && Config.FOOD_EFFECT_TOOLTIPS.get()) {
			TooltipUtils.addFoodEffectTooltip(stack, tooltipAdder, 1.0F, context.tickRate());
		}
	}
}