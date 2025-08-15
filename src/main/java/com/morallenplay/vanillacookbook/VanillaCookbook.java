package com.morallenplay.vanillacookbook;

import com.morallenplay.vanillacookbook.event.ChocolateEggEvent;
import com.morallenplay.vanillacookbook.event.TradesRegistry;
import com.morallenplay.vanillacookbook.registry.BlockRegistry;
import com.morallenplay.vanillacookbook.registry.ItemRegistry;
import com.morallenplay.vanillacookbook.registry.RecipeSerializerRegistry;
import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.morallenplay.vanillacookbook.setup.Config;

import static com.morallenplay.vanillacookbook.registry.CreativeTabRegistry.*;

public class VanillaCookbook implements ModInitializer {

    public static final String MODID = "vanillacookbook";

    @SuppressWarnings("unused")
    private static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        ItemRegistry.init();
        BlockRegistry.init();
        RecipeSerializerRegistry.init();

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_ITEM_GROUP_KEY, TAB_VANILLA_COOKBOOK);

        ConfigRegistry.INSTANCE.register(MODID, ModConfig.Type.COMMON, Config.COMMON_CONFIG);
        ConfigRegistry.INSTANCE.register(MODID, ModConfig.Type.CLIENT, Config.CLIENT_CONFIG);

        TradesRegistry.init();

        UseBlockCallback.EVENT.register((player, level, b, blockHitResult) -> ChocolateEggEvent.onEggUse(level, player, blockHitResult.getBlockPos(), b));
    }
}