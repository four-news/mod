package com.leo.incubatormod;

import com.leo.incubatormod.block.IncubatorBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(IncubatorMod.MODID);

    public static final DeferredBlock<Block> INCUBATOR = BLOCKS.register("incubator",
        () -> new IncubatorBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.METAL)
            .strength(3.0f)
            .noOcclusion()));

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}