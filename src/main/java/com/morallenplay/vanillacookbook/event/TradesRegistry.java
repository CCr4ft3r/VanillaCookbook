package com.morallenplay.vanillacookbook.event;

import com.morallenplay.vanillacookbook.registry.ItemRegistry;
import com.morallenplay.vanillacookbook.setup.Config;

import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;

public class TradesRegistry {

    //get(level) (Emeralds, Sold Item, max trades, XP to Villager)

    public static void init() {
        if (Config.VILLAGER_TRADES.get()) return;
        TradeOfferHelper.registerVillagerOffers(
            VillagerProfession.FARMER, 2, (trades) -> {
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.CHEESE, 16, 2, 5, 1));
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.APPLE_PIE, 12, 5, 5, 1));
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.BEETROOT_PIE, 12, 5, 5, 1));
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.BERRY_PIE, 4, 12, 5, 1));
            });
        TradeOfferHelper.registerVillagerOffers(
            VillagerProfession.FARMER, 2, (trades) -> {
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.BERRY_COOKIE, 18, 12, 5, 1));
            });
        TradeOfferHelper.registerVillagerOffers(
            VillagerProfession.FARMER, 2, (trades) -> {
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.BERRY_CAKE, 12, 15, 5, 1));
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.CARROT_CAKE, 12, 15, 5, 1));
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.CHOCOLATE_CAKE, 12, 15, 5, 1));
            });
        TradeOfferHelper.registerVillagerOffers(
            VillagerProfession.FARMER, 2, (trades) -> {
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.PANCAKE, 16, 10, 5, 1));
            });

        TradeOfferHelper.registerVillagerOffers(
            VillagerProfession.FISHERMAN, 5, (trades) -> {
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.FISH_AND_CHIPS, 12, 30, 5, 1));
            });
        TradeOfferHelper.registerVillagerOffers(
            VillagerProfession.LIBRARIAN, 5, (trades) -> {
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.BOOK_CAKE, 12, 30, 5, 1));
            });
        TradeOfferHelper.registerVillagerOffers(
            VillagerProfession.LIBRARIAN, 4, (trades) -> {
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.MEATLOAF, 16, 15, 5, 1));
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.MEATBALL, 16, 15, 5, 1));
                trades.add(new VillagerTrades.EmeraldForItems(ItemRegistry.HOT_CHICKEN_DRUMSTICK, 16, 15, 5, 1));
            });
    }
}