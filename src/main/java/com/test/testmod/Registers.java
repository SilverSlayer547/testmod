package com.test.testmod;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Registers {
    // Register definitions
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(
        TestMod.MOD_ID
    );

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(
        TestMod.MOD_ID
    );

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(
        BuiltInRegistries.CREATIVE_MODE_TAB,
        TestMod.MOD_ID
    );


    // Call in main
    public static void register(IEventBus modBus) {
        ITEMS.register(modBus);
        BLOCKS.register(modBus);
        CREATIVE_MODE_TABS.register(modBus);
    }
}
