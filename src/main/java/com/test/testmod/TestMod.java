package com.test.testmod;

import java.util.function.Supplier;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod("testmod")
public class TestMod {
    public static final String MOD_ID = "testmod";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(
        TestMod.MOD_ID
    );

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(
        BuiltInRegistries.CREATIVE_MODE_TAB,
        TestMod.MOD_ID
    );

    public static final Supplier<Item> EXAMPLE_ITEM = ITEMS.registerItem(
        "example_item",
        Item::new,
        new Item.Properties()
    );

    public static final Supplier<Item> EXAMPLE_ITEM_TWO = ITEMS.registerItem(
        "example_item_click",
        UsableItem::new,
        new Item.Properties()
    );

    public static final Supplier<CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup." + TestMod.MOD_ID + ".example"))
        .icon(() -> new ItemStack(EXAMPLE_ITEM.get()))
        .displayItems((params, output) -> {
            output.accept(EXAMPLE_ITEM.get());
            output.accept(EXAMPLE_ITEM_TWO.get());
        })
        .build()
);
    
    public TestMod(IEventBus modBus, ModContainer container) {
        ITEMS.register(modBus);
        CREATIVE_MODE_TABS.register(modBus);
    }
}