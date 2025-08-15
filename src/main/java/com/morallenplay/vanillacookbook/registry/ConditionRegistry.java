package com.morallenplay.vanillacookbook.registry;

import java.util.function.Supplier;

import com.morallenplay.vanillacookbook.setup.LootConfigCondition;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

public class ConditionRegistry {

    private static LootItemConditionType registerType(String id, Supplier<LootItemConditionType> supplier) {
        return Registry.register(BuiltInRegistries.LOOT_CONDITION_TYPE, id, supplier.get());
    }

    public static final LootItemConditionType LOOT_CONFIG =
        registerType("loot_config", () -> new LootItemConditionType(LootConfigCondition.CODEC));

    public static final LootItemConditionType GOLDEN_HOE_APPLES =
        registerType("golden_hoe_apples", () -> new LootItemConditionType(LootConfigCondition.CODEC));
}