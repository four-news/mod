package com.leo.incubatormod;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(IncubatorMod.MODID)
public class IncubatorMod {
    public static final String MODID = "incubatormod";

    public IncubatorMod(IEventBus modBus, ModContainer container) {
        ModBlocks.register(modBus);
        ModBlockEntities.register(modBus);
        ModItems.register(modBus);
        modBus.addListener(ModCapabilities::onRegisterCapabilities);
    }
}