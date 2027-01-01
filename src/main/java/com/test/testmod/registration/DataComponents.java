package com.test.testmod.registration;

import java.util.function.Supplier;

import com.mojang.serialization.Codec;
import com.test.testmod.TestMod;
import com.test.testmod.substance.SubstanceMixture;
import com.test.testmod.substance.SubstanceStack;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DataComponents {
    public static final DeferredRegister.DataComponents REGISTER = DeferredRegister.createDataComponents(
        Registries.DATA_COMPONENT_TYPE,
        TestMod.MOD_ID
    );


    public static final Supplier<DataComponentType<Float>> FLUID_AMOUNT = REGISTER.registerComponentType(
        "fluid_amount",
        builder -> builder
            .persistent(Codec.FLOAT)
            .networkSynchronized(ByteBufCodecs.FLOAT)
    );

    public static final Supplier<DataComponentType<Float>> FLUID_CAPACITY = REGISTER.registerComponentType(
        "fluid_capacity",
        builder -> builder
            .persistent(Codec.FLOAT)
            .networkSynchronized(ByteBufCodecs.FLOAT)   
    );

    // This is a deferred holder because SubstanceStack may not be registered yet
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<SubstanceStack>> SUBSTANCE_STACK = REGISTER.registerComponentType(
        "substance_stack",
        builder -> builder
            .persistent(SubstanceStack.CODEC)
            .networkSynchronized(SubstanceStack.STREAM_CODEC)
    );

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<SubstanceMixture>> CONTENTS = REGISTER.registerComponentType(
        "contents",
        builder -> builder
            .persistent(SubstanceMixture.CODEC)
            .networkSynchronized(SubstanceMixture.STREAM_CODEC)
    );
}
