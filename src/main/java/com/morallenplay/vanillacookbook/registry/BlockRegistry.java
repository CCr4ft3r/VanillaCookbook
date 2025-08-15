package com.morallenplay.vanillacookbook.registry;

import com.morallenplay.vanillacookbook.VanillaCookbook;
import com.morallenplay.vanillacookbook.block.BookCakeBlock;
import com.morallenplay.vanillacookbook.block.BrownieTrayBlock;
import com.morallenplay.vanillacookbook.block.CakesBlock;
import com.morallenplay.vanillacookbook.block.CheesecakeBlock;
import com.morallenplay.vanillacookbook.block.ChorusCakeBlock;
import com.morallenplay.vanillacookbook.block.PancakeStackBlock;
import com.morallenplay.vanillacookbook.block.SliceCakeBlock;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.NotNull;

public class BlockRegistry {

    private static BlockBehaviour.@NotNull Properties properties(String id) {
        return BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(VanillaCookbook.MODID, id)));
    }

    private static ResourceKey<Block> createKey(String path) {
        final ResourceLocation identifier = ResourceLocation.fromNamespaceAndPath(VanillaCookbook.MODID, path);
        return ResourceKey.create(Registries.BLOCK, identifier);
    }

    public static final Block BERRY_CAKE = Blocks.register(createKey("berry_cake"), CakesBlock::new, properties("berry_cake").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block CARROT_CAKE = Blocks.register(createKey("carrot_cake"), CakesBlock::new, properties("carrot_cake").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block CHEESECAKE = Blocks.register(createKey("cheesecake"), CheesecakeBlock::new, properties("cheesecake").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block CHOCOLATE_CAKE = Blocks.register(createKey("chocolate_cake"), CakesBlock::new, properties("chocolate_cake").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block MOHNKUCHEN = Blocks.register(createKey("mohnkuchen"), SliceCakeBlock::new, properties("mohnkuchen").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block ICE_CREAM_CAKE = Blocks.register(createKey("ice_cream_cake"), CakesBlock::new, properties("ice_cream_cake").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block ROSE_CAKE = Blocks.register(createKey("rose_cake"), CakesBlock::new, properties("rose_cake").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block BOOK_CAKE = Blocks.register(createKey("book_cake"), BookCakeBlock::new, properties("book_cake").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block PANCAKE_STACK = Blocks.register(createKey("pancake_stack"), PancakeStackBlock::new, properties("pancake_stack").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block CHORUS_CAKE = Blocks.register(createKey("chorus_cake"), ChorusCakeBlock::new, properties("chorus_cake").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block GLOW_BERRY_CAKE = Blocks.register(createKey("glow_berry_cake"), CakesBlock::new, properties("glow_berry_cake").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY).lightLevel((p_152684_) -> {
        return 14 - p_152684_.getValue(CakesBlock.BITES);
    }));
    public static final Block BROWNIE_TRAY = Blocks.register(createKey("brownie_tray"), BrownieTrayBlock::new, properties("brownie_tray").forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));

    public static void init() {

    }
}