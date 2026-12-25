package com.test.testmod;

import java.util.function.Supplier;

import com.test.testmod.BlockEntities.TrugBlockEntity;
import com.test.testmod.Blocks.TrugBlock;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;

@Mod("testmod")
public class TestMod {
    public static final String MOD_ID = "testmod";

    public static final Supplier<Item> EXAMPLE_ITEM = Registers.ITEMS.registerItem(
        "example_item",
        Item::new,
        new Item.Properties()
    );

    public static final Supplier<Item> EXAMPLE_ITEM_TWO = Registers.ITEMS.registerItem(
        "example_item_click",
        UsableItem::new,
        new Item.Properties()
    );

    public static final DeferredBlock<Block> EXAMPLE_BLOCK = Registers.BLOCKS.registerBlock(
        "example_block",
        Block::new,
        BlockBehaviour.Properties.of()
            .destroyTime(2.0f)
            .explosionResistance(10.0f)
            .sound(SoundType.GRAVEL)
            .lightLevel(state -> 7)
    );

    public static final DeferredBlock<Block> TRUG_BLOCK = Registers.BLOCKS.registerBlock(
        "trug",
        TrugBlock::new,
        BlockBehaviour.Properties.of()
            .destroyTime(2.0f)
            .explosionResistance(10.0f)
            .sound(SoundType.BAMBOO_WOOD)
    );

    public static final Supplier<BlockEntityType<TrugBlockEntity>> TRUG_BLOCK_ENTITY = Registers.BLOCK_ENTITIES.register(
        "trug_block_entity",
        () -> BlockEntityType.Builder.of(
            TrugBlockEntity::new,
            TRUG_BLOCK.get()
        )
        .build(null)
    );

    public static final Supplier<BlockItem> EXAMPLE_BLOCK_ITEM = Registers.ITEMS.registerSimpleBlockItem(EXAMPLE_BLOCK);
    public static final Supplier<BlockItem> TRUG_BLOCK_ITEM = Registers.ITEMS.registerSimpleBlockItem(TRUG_BLOCK);

    public static final Holder<SoundEvent> TRUG_PICKUP_SOUND_EVENT = Registers.SOUND_EVENTS.register(
        "trug_pickup",
        SoundEvent::createVariableRangeEvent
    );

    public static final Supplier<CreativeModeTab> EXAMPLE_TAB = Registers.CREATIVE_MODE_TABS.register("example", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup." + TestMod.MOD_ID + ".example"))
        .icon(() -> new ItemStack(EXAMPLE_ITEM.get()))
        .displayItems((params, output) -> {
            output.accept(EXAMPLE_ITEM.get());
            output.accept(EXAMPLE_ITEM_TWO.get());
        })
        .build()
);
    
    public TestMod(IEventBus modBus, ModContainer container) {
        Registers.register(modBus);
    }
}