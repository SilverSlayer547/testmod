package com.test.testmod;

import com.test.testmod.BlockEntities.TrugBlockEntity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.entity.BlockEntityType;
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

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(
        BuiltInRegistries.BLOCK_ENTITY_TYPE,
        TestMod.MOD_ID
    );

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(
        BuiltInRegistries.SOUND_EVENT,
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
        BLOCK_ENTITIES.register(modBus);
        SOUND_EVENTS.register(modBus);
        CREATIVE_MODE_TABS.register(modBus);
    }
}
