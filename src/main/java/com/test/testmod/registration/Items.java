package com.test.testmod.registration;

import java.util.function.Supplier;

import com.test.testmod.TestMod;
import com.test.testmod.substance.SubstanceMixture;
import com.test.testmod.syringe.SyringeItem;
import com.test.testmod.syringe.UsableItem;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Items {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(
        TestMod.MOD_ID
    );

    // Items
    public static final Supplier<Item> EXAMPLE = REGISTER.registerItem(
        "example_item",
        Item::new,
        new Item.Properties()
    );

    public static final Supplier<Item> EXAMPLE_TWO = REGISTER.registerItem(
        "example_item_click",
        UsableItem::new,
        new Item.Properties()
    );

    public static final Supplier<Item> SYRINGE = REGISTER.register(
        "syringe",
        () -> new SyringeItem(
            new Item.Properties()
                .component(DataComponents.CONTENTS.get(), SubstanceMixture.TEST_MIXTURE)
                .component(DataComponents.FLUID_CAPACITY.get(), 250.0f)
                .stacksTo(64)
        )   
    );

    // Block Items
    public static final Supplier<BlockItem> EXAMPLE_BLOCK_ITEM = REGISTER.registerSimpleBlockItem(Blocks.EXAMPLE);
    public static final Supplier<BlockItem> TRUG = REGISTER.registerSimpleBlockItem(Blocks.TRUG);
}
