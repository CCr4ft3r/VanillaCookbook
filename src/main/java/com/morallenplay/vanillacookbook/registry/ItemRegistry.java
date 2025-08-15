package com.morallenplay.vanillacookbook.registry;

import com.morallenplay.vanillacookbook.VanillaCookbook;
import com.morallenplay.vanillacookbook.item.CactusSliceItem;
import com.morallenplay.vanillacookbook.item.CheeseItem;
import com.morallenplay.vanillacookbook.item.ChorusJuiceItem;
import com.morallenplay.vanillacookbook.item.CureItem;
import com.morallenplay.vanillacookbook.item.IceCreamItem;
import com.morallenplay.vanillacookbook.item.JuiceItem;
import com.morallenplay.vanillacookbook.item.MilkBottleItem;
import com.morallenplay.vanillacookbook.item.SculkFoodItem;
import com.morallenplay.vanillacookbook.item.SludgeItem;
import com.morallenplay.vanillacookbook.item.TooltipItem;
import com.morallenplay.vanillacookbook.item.ContainerItem;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Function;

public class ItemRegistry {

    private static @NotNull Item register(String id, Function<Item.Properties, Item> itemFunction, Item.Properties foodProperties) {
        foodProperties.setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(VanillaCookbook.MODID, id)));
        return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(VanillaCookbook.MODID, id), itemFunction.apply(foodProperties));
    }

    private static Item.@NotNull Properties itemProps() {
        return new Item.Properties();
    }

    private static FoodProperties.@NotNull Builder foodBuilder() {
        return new FoodProperties.Builder();
    }

    public static final Item COOKED_BAMBOO = register("cooked_bamboo", Item::new, itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.3F).build()));
    public static final Item COOKED_BEETROOT = register("cooked_beetroot", Item::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.4F).build()));
    public static final Item COOKED_EGG = register("cooked_egg", Item::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.45F).build()));
    public static final Item GRILLED_MELON = register("grilled_melon", Item::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.45F).build()));
    public static final Item BAKED_APPLE = register("baked_apple", Item::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.4F).build()));
    public static final Item COOKED_TURTLE_EGG = register("cooked_turtle_egg", Item::new, itemProps().food(foodBuilder().nutrition(8).saturationModifier(0.8F).build()));
    public static final Item COOKED_SNIFFER_EGG = register("cooked_sniffer_egg", Item::new, itemProps().food(foodBuilder().nutrition(9).saturationModifier(0.5F).build()));
    public static final Item CACTUS_SLICE = register("cactus_slice", (props) -> new CactusSliceItem(props, 2.0F, 0.5F), itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.6F).build()));
    public static final Item COOKED_CACTUS_SLICE = register("cooked_cactus_slice", (props) -> new CactusSliceItem(props, 1.0F, 0.25F), itemProps().food(foodBuilder().nutrition(8).saturationModifier(0.75F).build()));
    public static final Item CHEESE = register("cheese", (props) -> new CheeseItem(props, false, true), itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.3F).build()));
    public static final Item GARDEN_SOUP = register("garden_soup", ContainerItem::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.6F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item PUMPKIN_SOUP = register("pumpkin_soup", ContainerItem::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.75F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item FISH_STEW = register("fish_stew", ContainerItem::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.2F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item VEGETABLE_STEW = register("vegetable_stew", ContainerItem::new, itemProps().food(foodBuilder().nutrition(8).saturationModifier(0.8F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item MEATY_STEW = register("meaty_stew", ContainerItem::new, itemProps().food(foodBuilder().nutrition(7).saturationModifier(1.0F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item CHICKEN_SOUP = register("chicken_soup", ContainerItem::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.8F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item INK_SOUP = register("ink_soup", ContainerItem::new, itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.1F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item GLOW_INK_SOUP = register("glow_ink_soup", ContainerItem::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.15F).build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0), 0.1F)).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item FUNGUS_STEW = register("fungus_stew", ContainerItem::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.6F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item SMOLDERING_STEW = register("smoldering_stew", (props) -> new ContainerItem(props, true), itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.6F).build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 200, 0), 1F)).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item PLAIN_SALAD = register("plain_salad", ContainerItem::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.3F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item KELP_SALAD = register("kelp_salad", ContainerItem::new, itemProps().food(foodBuilder().nutrition(5).saturationModifier(0.6F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item FRUIT_SALAD = register("fruit_salad", ContainerItem::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.6F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item GOLDEN_FRUIT_SALAD = register("golden_fruit_salad", (props) -> new ContainerItem(props, false, true), itemProps().food(foodBuilder().nutrition(8).saturationModifier(0.75F).build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 1, 0), 1F)).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item ROOT_SALAD = register("root_salad", ContainerItem::new, itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.1F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item MASHED_POTATOES = register("mashed_potatoes", ContainerItem::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.65F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item APPLE_SAUCE = register("apple_sauce", ContainerItem::new, itemProps().food(foodBuilder().nutrition(5).saturationModifier(0.6F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item MUSHROOM_SCRAMBLED_EGGS = register("mushroom_scrambled_eggs", ContainerItem::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.65F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item PUDDING = register("pudding", ContainerItem::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.6F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item CHOCOLATE_PUDDING = register("chocolate_pudding", ContainerItem::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.75F).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item JELLY = register("jelly", ContainerItem::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.45F).build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.OOZING, 200, 0), 0.5F)).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item MAGMA_JELLY = register("magma_jelly", ContainerItem::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.45F).build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.OOZING, 200, 0), 0.5F)).build()).craftRemainder(Items.BOWL).stacksTo(16));
    public static final Item APPLE_PIE = register("apple_pie", Item::new, itemProps().food(foodBuilder().nutrition(8).saturationModifier(0.3F).build()));
    public static final Item BEETROOT_PIE = register("beetroot_pie", Item::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.35F).build()));
    public static final Item BERRY_PIE = register("berry_pie", Item::new, itemProps().food(foodBuilder().nutrition(7).saturationModifier(0.3F).build()));
    public static final Item WART_PIE = register("wart_pie", Item::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.25F).build()));
    public static final Item POISONOUS_PIE = register("poisonous_pie", (props) -> new TooltipItem(props, true), itemProps().food(foodBuilder().nutrition(10).saturationModifier(0.72F).build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.POISON, 300, 2), new MobEffectInstance(MobEffects.NAUSEA, 300, 0)), 1F)).build()));
    public static final Item BERRY_COOKIE = register("berry_cookie", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item HONEY_COOKIE = register("honey_cookie", Item::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.1F).build()));
    public static final Item POTATO_COOKIE = register("potato_cookie", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item PUMPKIN_COOKIE = register("pumpkin_cookie", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item SUNFLOWER_SEED_COOKIE = register("sunflower_seed_cookie", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item PANCAKE = register("pancake", Item::new, itemProps().food(foodBuilder().nutrition(5).saturationModifier(0.66F).build()));
    public static final Item BERRY_PANCAKE = register("berry_pancake", Item::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.65F).build()));

    public static final Item HONEY_PANCAKE = register("honey_pancake", Item::new, itemProps().food(foodBuilder().nutrition(9).saturationModifier(0.7F).build()));
    public static final Item BACON_PANCAKE = register("bacon_pancake", Item::new, itemProps().food(foodBuilder().nutrition(8).saturationModifier(0.8F).build()));
    public static final Item CREEPE = register("creepe", Item::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.6F).build()));
    public static final Item BROWNIE = register("brownie", Item::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.55F).build()));
    public static final Item BERRY_BROWNIE = register("berry_brownie", Item::new, itemProps().food(foodBuilder().nutrition(7).saturationModifier(0.5F).build()));
    public static final Item ICE_CREAM = register("ice_cream", (props) -> new IceCreamItem(props, false, true), itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.6F).build()));
    public static final Item CHOCOLATE_ICE_CREAM = register("chocolate_ice_cream", (props) -> new IceCreamItem(props, false, true), itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.6F).build()));
    public static final Item BERRY_ICE_CREAM = register("berry_ice_cream", (props) -> new IceCreamItem(props, false, true), itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.8F).build()));
    public static final Item NEAPOLITAN_ICE_CREAM = register("neapolitan_ice_cream", (props) -> new IceCreamItem(props, false, true), itemProps().food(foodBuilder().nutrition(8).saturationModifier(0.8F).build()));
    public static final Item PUMPSICLE = register("pumpsicle", (props) -> new IceCreamItem(props, false, true), itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.45F).build()).craftRemainder(Items.STICK).stacksTo(16));
    public static final Item SNOW_HORN = register("snow_horn", (props) -> new IceCreamItem(props, false, true), itemProps().food(foodBuilder().nutrition(7).saturationModifier(0.6F).build()));
    public static final Item SWEET_SKEWER = register("sweet_skewer", Item::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.15F).build()));
    public static final Item GLAZED_GLOW_BERRIES = register("glazed_glow_berries", (props) -> new ContainerItem(props, true), itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.4F).build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.GLOWING, 400, 0), new MobEffectInstance(MobEffects.NIGHT_VISION, 400, 0)), 1F)).build()).craftRemainder(Items.STICK).stacksTo(16));
    public static final Item POTATO_CHIPS = register("potato_chips", (props) -> new CureItem(props, MobEffects.HUNGER, 0.5F, false, true), itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.3F).alwaysEdible().build()));
    public static final Item HOT_POTATO_CHIPS = register("hot_potato_chips", (props) -> new CureItem(props, MobEffects.HUNGER, 0.5F, false, true), itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.3F).alwaysEdible().build()));
    public static final Item BEET_CHIPS = register("beet_chips", (props) -> new CureItem(props, MobEffects.HUNGER, 0.5F, false, true), itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.45F).alwaysEdible().build()));
    public static final Item APPLE_CHIPS = register("apple_chips", (props) -> new CureItem(props, MobEffects.HUNGER, 0.3F, false, true), itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.3F).alwaysEdible().build()));
    public static final Item HONEY_CANDY = register("honey_candy", (props) -> new CureItem(props, MobEffects.HUNGER, 0.3F, false, true), itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.175F).alwaysEdible().build()));
    public static final Item BERRY_CANDY = register("berry_candy", (props) -> new CureItem(props, MobEffects.HUNGER, 0.3F, false, true), itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.1F).alwaysEdible().build()));
    public static final Item WARPED_GUMMY = register("warped_gummy", (props) -> new CureItem(props, MobEffects.WITHER, 1.0F, false, true), itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).alwaysEdible().build()));
    public static final Item CHOCOLATE = register("chocolate", (props) -> new CureItem(props, MobEffects.HUNGER, 0.3F, false, true), itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.2F).alwaysEdible().build()));
    public static final Item PITCHER_PRALINE = register("pitcher_praline", (props) -> new CureItem(props, MobEffects.MINING_FATIGUE, 1.0F, false, true), itemProps().food(foodBuilder().nutrition(1).saturationModifier(0.6F).alwaysEdible().build()));
    public static final Item COTTON_CANDY = register("cotton_candy", (props) -> new ContainerItem(props, false, true), itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.4F).alwaysEdible().build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.LEVITATION, 5, 24, false, false, false), 1F)).build()).craftRemainder(Items.BREEZE_ROD).stacksTo(16));
    public static final Item SWORD_LOLLIPOP = register("sword_lollipop", (props) -> new ContainerItem(props, true), itemProps().food(foodBuilder().nutrition(8).saturationModifier(0.15F).build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.INSTANT_DAMAGE, 600, 0), 1F)).build()).craftRemainder(Items.STICK).stacksTo(16));
    public static final Item TRAIL_MIX = register("trail_mix", Item::new, itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.2F).build()));
    public static final Item HOT_CHICKEN_DRUMSTICK = register("hot_chicken_drumstick", Item::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.5F).build()));
    public static final Item FISH_AND_CHIPS = register("fish_and_chips", Item::new, itemProps().food(foodBuilder().nutrition(7).saturationModifier(0.7F).build()));
    public static final Item KEBAB = register("kebab", ContainerItem::new, itemProps().food(foodBuilder().nutrition(9).saturationModifier(0.8F).build()).craftRemainder(Items.STICK).stacksTo(16));
    public static final Item MEATLOAF = register("meatloaf", Item::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.95F).build()));
    public static final Item MEATBALL = register("meatball", Item::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.6F).build()));
    public static final Item SPICY_MEATBALL = register("spicy_meatball", Item::new, itemProps().food(foodBuilder().nutrition(5).saturationModifier(0.6F).build()));
    public static final Item FRENCH_TOAST = register("french_toast", Item::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.6F).build()));
    public static final Item POTATO_PANCAKE = register("potato_pancake", Item::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.5F).build()));
    public static final Item STUFFED_SEA_PICKLE = register("stuffed_sea_pickle", (props) -> new CheeseItem(props, false, true), itemProps().food(foodBuilder().nutrition(5).saturationModifier(0.6F).build()));
    public static final Item MINERS_SALAD = register("miners_salad", Item::new, itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.15F).build()));
    public static final Item NETHERITE_APPLE = register("netherite_apple", (props) -> new TooltipItem(props, true), itemProps().food(foodBuilder().nutrition(4).saturationModifier(1.2F).alwaysEdible().build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.RESISTANCE, 6000, 1), new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 6000, 0), new MobEffectInstance(MobEffects.HASTE, 6000, 1), new MobEffectInstance(MobEffects.ABSORPTION, 2400, 1)), 1F)).build()).fireResistant().rarity(Rarity.RARE));
    public static final Item SCULKY_CHEESE = register("sculky_cheese", (props) -> new SculkFoodItem(props, false, true), itemProps().food(foodBuilder().nutrition(3).saturationModifier(0.3F).alwaysEdible().build()));
    public static final Item CHOCOLATE_EGG = register("chocolate_egg", Item::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.4F).build()));
    public static final Item APPLE_JUICE = register("apple_juice", JuiceItem::new, itemProps().food(foodBuilder().nutrition(1).saturationModifier(3.6F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item BERRY_JUICE = register("berry_juice", JuiceItem::new, itemProps().food(foodBuilder().nutrition(1).saturationModifier(2.0F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item CACTUS_JUICE = register("cactus_juice", JuiceItem::new, itemProps().food(foodBuilder().nutrition(1).saturationModifier(2.4F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item MELON_JUICE = register("melon_juice", JuiceItem::new, itemProps().food(foodBuilder().nutrition(1).saturationModifier(2.4F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item SEA_PICKLE_JUICE = register("sea_pickle_juice", JuiceItem::new, itemProps().food(foodBuilder().nutrition(1).saturationModifier(1.8F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item CHORUS_JUICE = register("chorus_juice", ChorusJuiceItem::new, itemProps().food(foodBuilder().nutrition(1).saturationModifier(3.6F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item LEAF_TEA = register("leaf_tea", JuiceItem::new, itemProps().food(foodBuilder().nutrition(1).saturationModifier(4.8F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item CHERRY_BLOSSOM_TEA = register("cherry_blossom_tea", JuiceItem::new, itemProps().food(foodBuilder().nutrition(1).saturationModifier(5.4F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item FLOWER_TEA = register("flower_tea", JuiceItem::new, itemProps().food(foodBuilder().nutrition(1).saturationModifier(8.0F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item MILK_BOTTLE = register("milk_bottle", (props) -> new MilkBottleItem(props, false, true), itemProps().food(foodBuilder().nutrition(1).saturationModifier(1.2F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item CHOCOLATE_MILK = register("chocolate_milk", (props) -> new MilkBottleItem(props, false, true), itemProps().food(foodBuilder().nutrition(1).saturationModifier(2.4F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item BERRY_MILK = register("berry_milk", (props) -> new MilkBottleItem(props, false, true), itemProps().food(foodBuilder().nutrition(1).saturationModifier(2.4F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));
    public static final Item APPLE_SODA = register("apple_soda", (props) -> new JuiceItem(props, true), itemProps().food(foodBuilder().nutrition(1).saturationModifier(7.2F).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE).rarity(Rarity.UNCOMMON).stacksTo(16));
    public static final Item BERRY_SODA = register("berry_soda", (props) -> new JuiceItem(props, true), itemProps().food(foodBuilder().nutrition(1).saturationModifier(4.8F).alwaysEdible().build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.MINING_FATIGUE, 400, 1), 1F)).build()).craftRemainder(Items.GLASS_BOTTLE).rarity(Rarity.UNCOMMON).stacksTo(16));
    public static final Item CACTUS_SODA = register("cactus_soda", (props) -> new JuiceItem(props, true), itemProps().food(foodBuilder().nutrition(1).saturationModifier(6.0F).alwaysEdible().build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.RESISTANCE, 400, 1), 1F)).build()).craftRemainder(Items.GLASS_BOTTLE).rarity(Rarity.UNCOMMON).stacksTo(16));
    public static final Item MELON_SODA = register("melon_soda", (props) -> new JuiceItem(props, true), itemProps().food(foodBuilder().nutrition(1).saturationModifier(5.4F).alwaysEdible().build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1, 1), new MobEffectInstance(MobEffects.REGENERATION, 400, 0)), 1F)).build()).craftRemainder(Items.GLASS_BOTTLE).rarity(Rarity.UNCOMMON).stacksTo(16));
    public static final Item SEA_PICKLE_SODA = register("sea_pickle_soda", (props) -> new JuiceItem(props, true), itemProps().food(foodBuilder().nutrition(1).saturationModifier(4.0F).alwaysEdible().build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 400, 0), 1F)).build()).craftRemainder(Items.GLASS_BOTTLE).rarity(Rarity.UNCOMMON).stacksTo(16));
    public static final Item CHORUS_SODA = register("chorus_soda", (props) -> new JuiceItem(props, true), itemProps().food(foodBuilder().nutrition(1).saturationModifier(7.2F).alwaysEdible().build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(List.of(new MobEffectInstance(MobEffects.LEVITATION, 200, 4), new MobEffectInstance(MobEffects.SLOWNESS, 240, 0)), 1F)).build()).craftRemainder(Items.GLASS_BOTTLE).rarity(Rarity.UNCOMMON).stacksTo(16));

    public static final Item THE_SLUDGE = register("the_sludge", (props) -> new SludgeItem(props, false, true), itemProps().food(foodBuilder().nutrition(0).saturationModifier(0F).alwaysEdible().build()));

    public static final Item PIZZA = register("pizza", Item::new, itemProps().food(foodBuilder().nutrition(8).saturationModifier(0.8F).build()));
    public static final Item BERRY_CAKE_SLICE = register("berry_cake_slice", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item CARROT_CAKE_SLICE = register("carrot_cake_slice", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item CHEESECAKE_SLICE = register("cheesecake_slice", (props) -> new CheeseItem(props, false, true), itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item CHOCOLATE_CAKE_SLICE = register("chocolate_cake_slice", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item MOHNKUCHEN_SLICE = register("mohnkuchen_slice", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item ICE_CREAM_CAKE_SLICE = register("ice_cream_cake_slice", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item ROSE_CAKE_SLICE = register("rose_cake_slice", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item CHORUS_CAKE_SLICE = register("chorus_cake_slice", ChorusJuiceItem::new, itemProps().food(foodBuilder().nutrition(4).saturationModifier(0.1F).build()));
    public static final Item BOOK_CAKE_SLICE = register("book_cake_slice", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));
    public static final Item GLOW_BERRY_CAKE_SLICE = register("glow_berry_cake_slice", Item::new, itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.1F).build()));

    public static final Item ROSE_ROCK_CANDY = register("rose_rock_candy", (props) -> new CureItem(props, MobEffects.POISON, 1.0F, false, true), itemProps().food(foodBuilder().nutrition(6).saturationModifier(0.3F).build()));
    public static final Item POLISHED_ROSE_ROCK_CANDY = register("polished_rose_rock_candy", (props) -> new CureItem(props, MobEffects.POISON, 1.0F, true, true), itemProps().food(foodBuilder().nutrition(5).saturationModifier(0.32F).alwaysEdible().build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.MINING_FATIGUE, 600, 0), 1F)).build()));

    public static final Item MANA_ROLL = register("mana_roll", (props) -> new CheeseItem(props, false, true), itemProps().food(foodBuilder().nutrition(5).saturationModifier(0.54F).build()));
    public static final Item TATER_PUFFS = register("tater_puffs", (props) -> new CureItem(props, MobEffects.HUNGER, 0.75F, false, true), itemProps().food(foodBuilder().nutrition(2).saturationModifier(0.3F).alwaysEdible().build()).component(DataComponents.CONSUMABLE, Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 2, 5), 0.5F)).build()));

    public static final Item BERRY_CAKE = register("berry_cake", (props) -> new BlockItem(BlockRegistry.BERRY_CAKE, props), itemProps().stacksTo(1));
    public static final Item CARROT_CAKE = register("carrot_cake", (props) -> new BlockItem(BlockRegistry.CARROT_CAKE, props), itemProps().stacksTo(1));
    public static final Item CHEESECAKE = register("cheesecake", (props) -> new BlockItem(BlockRegistry.CHEESECAKE, props), itemProps().stacksTo(1));
    public static final Item CHOCOLATE_CAKE = register("chocolate_cake", (props) -> new BlockItem(BlockRegistry.CHOCOLATE_CAKE, props), itemProps().stacksTo(1));
    public static final Item MOHNKUCHEN = register("mohnkuchen", (props) -> new BlockItem(BlockRegistry.MOHNKUCHEN, props), itemProps().stacksTo(1));
    public static final Item ICE_CREAM_CAKE = register("ice_cream_cake", (props) -> new BlockItem(BlockRegistry.ICE_CREAM_CAKE, props), itemProps().stacksTo(1));
    public static final Item ROSE_CAKE = register("rose_cake", (props) -> new BlockItem(BlockRegistry.ROSE_CAKE, props), itemProps().stacksTo(1));
    public static final Item CHORUS_CAKE = register("chorus_cake", (props) -> new BlockItem(BlockRegistry.CHORUS_CAKE, props), itemProps().stacksTo(1));
    public static final Item BOOK_CAKE = register("book_cake", (props) -> new BlockItem(BlockRegistry.BOOK_CAKE, props), itemProps().stacksTo(1));
    public static final Item GLOW_BERRY_CAKE = register("glow_berry_cake", (props) -> new BlockItem(BlockRegistry.GLOW_BERRY_CAKE, props), itemProps().stacksTo(1));
    public static final Item PANCAKE_STACK = register("pancake_stack", (props) -> new BlockItem(BlockRegistry.PANCAKE_STACK, props), itemProps().stacksTo(1));
    public static final Item BROWNIE_TRAY = register("brownie_tray", (props) -> new BlockItem(BlockRegistry.BROWNIE_TRAY, props), itemProps().stacksTo(1));

    public static void init() {
    }
}