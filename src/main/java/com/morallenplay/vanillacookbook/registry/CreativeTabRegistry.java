package com.morallenplay.vanillacookbook.registry;

import com.morallenplay.vanillacookbook.VanillaCookbook;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class CreativeTabRegistry {
    public static final ResourceKey<CreativeModeTab> CUSTOM_ITEM_GROUP_KEY = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(VanillaCookbook.MODID, "item_group"));

    public static final CreativeModeTab TAB_VANILLA_COOKBOOK =
        FabricItemGroup.builder()
            .title(Component.translatable("itemGroup.vanillacookbook"))
            .icon(() -> new ItemStack(ItemRegistry.BOOK_CAKE))
            .displayItems((params, output) -> {
                output.accept(ItemRegistry.COOKED_BAMBOO);
                output.accept(ItemRegistry.COOKED_BEETROOT);
                output.accept(ItemRegistry.COOKED_EGG);
                output.accept(ItemRegistry.GRILLED_MELON);
                output.accept(ItemRegistry.BAKED_APPLE);
                output.accept(ItemRegistry.COOKED_TURTLE_EGG);
                output.accept(ItemRegistry.COOKED_SNIFFER_EGG);
                output.accept(ItemRegistry.CACTUS_SLICE);
                output.accept(ItemRegistry.COOKED_CACTUS_SLICE);
                output.accept(ItemRegistry.CHEESE);
                output.accept(ItemRegistry.GARDEN_SOUP);
                output.accept(ItemRegistry.PUMPKIN_SOUP);
                output.accept(ItemRegistry.FISH_STEW);
                output.accept(ItemRegistry.VEGETABLE_STEW);
                output.accept(ItemRegistry.MEATY_STEW);
                output.accept(ItemRegistry.CHICKEN_SOUP);
                output.accept(ItemRegistry.INK_SOUP);
                output.accept(ItemRegistry.GLOW_INK_SOUP);
                output.accept(ItemRegistry.FUNGUS_STEW);
                output.accept(ItemRegistry.SMOLDERING_STEW);
                output.accept(ItemRegistry.PLAIN_SALAD);
                output.accept(ItemRegistry.KELP_SALAD);
                output.accept(ItemRegistry.FRUIT_SALAD);
                output.accept(ItemRegistry.GOLDEN_FRUIT_SALAD);
                output.accept(ItemRegistry.ROOT_SALAD);
                output.accept(ItemRegistry.MASHED_POTATOES);
                output.accept(ItemRegistry.APPLE_SAUCE);
                output.accept(ItemRegistry.MUSHROOM_SCRAMBLED_EGGS);
                output.accept(ItemRegistry.PUDDING);
                output.accept(ItemRegistry.CHOCOLATE_PUDDING);
                output.accept(ItemRegistry.JELLY);
                output.accept(ItemRegistry.MAGMA_JELLY);
                output.accept(ItemRegistry.APPLE_PIE);
                output.accept(ItemRegistry.BEETROOT_PIE);
                output.accept(ItemRegistry.BERRY_PIE);
                output.accept(ItemRegistry.WART_PIE);
                output.accept(ItemRegistry.POISONOUS_PIE);
                output.accept(ItemRegistry.BERRY_COOKIE);
                output.accept(ItemRegistry.HONEY_COOKIE);
                output.accept(ItemRegistry.POTATO_COOKIE);
                output.accept(ItemRegistry.PUMPKIN_COOKIE);
                output.accept(ItemRegistry.SUNFLOWER_SEED_COOKIE);
                output.accept(ItemRegistry.PANCAKE);
                output.accept(ItemRegistry.BERRY_PANCAKE);
                output.accept(ItemRegistry.HONEY_PANCAKE);
                output.accept(ItemRegistry.BACON_PANCAKE);
                output.accept(ItemRegistry.CREEPE);
                output.accept(ItemRegistry.BROWNIE);
                output.accept(ItemRegistry.BERRY_BROWNIE);
                output.accept(ItemRegistry.ICE_CREAM);
                output.accept(ItemRegistry.CHOCOLATE_ICE_CREAM);
                output.accept(ItemRegistry.BERRY_ICE_CREAM);
                output.accept(ItemRegistry.NEAPOLITAN_ICE_CREAM);
                output.accept(ItemRegistry.PUMPSICLE);
                output.accept(ItemRegistry.SNOW_HORN);
                output.accept(ItemRegistry.SWEET_SKEWER);
                output.accept(ItemRegistry.GLAZED_GLOW_BERRIES);
                output.accept(ItemRegistry.POTATO_CHIPS);
                output.accept(ItemRegistry.HOT_POTATO_CHIPS);
                output.accept(ItemRegistry.BEET_CHIPS);
                output.accept(ItemRegistry.APPLE_CHIPS);
                output.accept(ItemRegistry.HONEY_CANDY);
                output.accept(ItemRegistry.BERRY_CANDY);
                output.accept(ItemRegistry.WARPED_GUMMY);
                output.accept(ItemRegistry.CHOCOLATE);
                output.accept(ItemRegistry.PITCHER_PRALINE);
                output.accept(ItemRegistry.COTTON_CANDY);
                output.accept(ItemRegistry.SWORD_LOLLIPOP);
                output.accept(ItemRegistry.TRAIL_MIX);
                output.accept(ItemRegistry.HOT_CHICKEN_DRUMSTICK);
                output.accept(ItemRegistry.FISH_AND_CHIPS);
                output.accept(ItemRegistry.KEBAB);
                output.accept(ItemRegistry.MEATLOAF);
                output.accept(ItemRegistry.MEATBALL);
                output.accept(ItemRegistry.SPICY_MEATBALL);
                output.accept(ItemRegistry.FRENCH_TOAST);
                output.accept(ItemRegistry.POTATO_PANCAKE);
                output.accept(ItemRegistry.STUFFED_SEA_PICKLE);
                output.accept(ItemRegistry.MINERS_SALAD);
                output.accept(ItemRegistry.NETHERITE_APPLE);
                output.accept(ItemRegistry.SCULKY_CHEESE);
                output.accept(ItemRegistry.CHOCOLATE_EGG);
                output.accept(ItemRegistry.APPLE_JUICE);
                output.accept(ItemRegistry.BERRY_JUICE);
                output.accept(ItemRegistry.CACTUS_JUICE);
                output.accept(ItemRegistry.MELON_JUICE);
                output.accept(ItemRegistry.SEA_PICKLE_JUICE);
                output.accept(ItemRegistry.CHORUS_JUICE);
                output.accept(ItemRegistry.LEAF_TEA);
                output.accept(ItemRegistry.CHERRY_BLOSSOM_TEA);
                output.accept(ItemRegistry.FLOWER_TEA);
                output.accept(ItemRegistry.MILK_BOTTLE);
                output.accept(ItemRegistry.CHOCOLATE_MILK);
                output.accept(ItemRegistry.BERRY_MILK);
                output.accept(ItemRegistry.APPLE_SODA);
                output.accept(ItemRegistry.BERRY_SODA);
                output.accept(ItemRegistry.CACTUS_SODA);
                output.accept(ItemRegistry.MELON_SODA);
                output.accept(ItemRegistry.SEA_PICKLE_SODA);
                output.accept(ItemRegistry.CHORUS_SODA);

                output.accept(ItemRegistry.PIZZA);
                output.accept(ItemRegistry.BERRY_CAKE_SLICE);
                output.accept(ItemRegistry.CARROT_CAKE_SLICE);
                output.accept(ItemRegistry.CHEESECAKE_SLICE);
                output.accept(ItemRegistry.CHOCOLATE_CAKE_SLICE);
                output.accept(ItemRegistry.MOHNKUCHEN_SLICE);
                output.accept(ItemRegistry.ICE_CREAM_CAKE_SLICE);
                output.accept(ItemRegistry.ROSE_CAKE_SLICE);
                output.accept(ItemRegistry.BOOK_CAKE_SLICE);
                output.accept(ItemRegistry.GLOW_BERRY_CAKE_SLICE);
                output.accept(ItemRegistry.ROSE_ROCK_CANDY);
                output.accept(ItemRegistry.POLISHED_ROSE_ROCK_CANDY);

                output.accept(ItemRegistry.MANA_ROLL);
                output.accept(ItemRegistry.TATER_PUFFS);

                output.accept(ItemRegistry.BERRY_CAKE);
                output.accept(ItemRegistry.CARROT_CAKE);
                output.accept(ItemRegistry.CHEESECAKE);
                output.accept(ItemRegistry.CHOCOLATE_CAKE);
                output.accept(ItemRegistry.MOHNKUCHEN);
                output.accept(ItemRegistry.ICE_CREAM_CAKE);
                output.accept(ItemRegistry.ROSE_CAKE);
                output.accept(ItemRegistry.CHORUS_CAKE);
                output.accept(ItemRegistry.BOOK_CAKE);
                output.accept(ItemRegistry.GLOW_BERRY_CAKE);
                output.accept(ItemRegistry.PANCAKE_STACK);
                output.accept(ItemRegistry.BROWNIE_TRAY);

                output.accept(ItemRegistry.THE_SLUDGE, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY);
            })
            .build();
}