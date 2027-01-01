package com.test.testmod.registration;

import java.util.function.Supplier;

import com.test.testmod.TestMod;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CreativeTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTER = DeferredRegister.create(
        BuiltInRegistries.CREATIVE_MODE_TAB,
        TestMod.MOD_ID
    );


    public static final Supplier<CreativeModeTab> EXAMPLE = REGISTER.register("example", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup." + TestMod.MOD_ID + ".example"))
        .icon(() -> new ItemStack(Items.EXAMPLE.get()))
        .displayItems((params, output) -> {
            output.accept(Items.EXAMPLE.get());
            output.accept(Items.EXAMPLE_TWO.get());
            output.accept(Blocks.EXAMPLE.get());
            output.accept(Blocks.TRUG.get());
            output.accept(Items.SYRINGE.get());
        })
        .build()
    );
}
