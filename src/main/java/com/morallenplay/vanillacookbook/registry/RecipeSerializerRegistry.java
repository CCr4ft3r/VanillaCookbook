package com.morallenplay.vanillacookbook.registry;

import java.util.function.Supplier;

import com.morallenplay.vanillacookbook.VanillaCookbook;
import com.morallenplay.vanillacookbook.setup.SetRemainderRecipeSerializer;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class RecipeSerializerRegistry {
	
	public static final RecipeSerializer<? extends CraftingRecipe> SET_REMAINDER_RECIPE = Registry.register(BuiltInRegistries.RECIPE_SERIALIZER,
		ResourceLocation.fromNamespaceAndPath(VanillaCookbook.MODID,"set_remainder"), new SetRemainderRecipeSerializer());

	public static void init() {
	}
}