package com.leo.incubatormod;

import net.minecraft.core.BlockPos;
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
                var holder = neighbor.getBlockHolder();
                var key = holder.unwrapKey();
                if (key.isEmpty()) return null;
                String id = key.get().location().toString();
                if (id.equals("create:andesite_funnel") || id.equals("create:brass_funnel")) {
                    return be.getInventory();
                }
                return null;
            }
        );
    }
}