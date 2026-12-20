package com.leo.incubatormod;

import com.leo.incubatormod.block.IncubatorBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(IncubatorMod.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(IncubatorMod.MODID);

    public static final DeferredBlock<Block> INCUBATOR = BLOCKS.register("incubator",
        () -> new IncubatorBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.METAL)
            .strength(3.0f)
            .noOcclusion()));

    public static final DeferredItem<BlockItem> INCUBATOR_ITEM = ITEMS.register("incubator",
        () -> new BlockItem(INCUBATOR.get(), new Item.Properties()));

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
    }
}