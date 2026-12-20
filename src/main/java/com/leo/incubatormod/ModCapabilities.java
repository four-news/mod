package com.leo.incubatormod;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public class ModCapabilities {
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
            Capabilities.ItemHandler.BLOCK,
            ModBlockEntities.INCUBATOR.get(),
            (be, side) -> {
                if (be.getLevel() == null || side == null) return null;
                BlockPos neighborPos = be.getBlockPos().relative(side);
                BlockState neighbor = be.getLevel().getBlockState(neighborPos);
                ResourceLocation id = BuiltInRegistries.BLOCK.getKey(neighbor.getBlock());
                if (id != null && (id.toString().equals("create:andesite_funnel") || id.toString().equals("create:brass_funnel"))) {
                    return be.getInventory();
                }
                return null;
            }
        );
    }
}