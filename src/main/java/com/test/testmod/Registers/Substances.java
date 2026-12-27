package com.test.testmod.Registers;

import java.util.function.Supplier;

import com.test.testmod.TestMod;
import com.test.testmod.Abstract.Substance;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;

public class Substances {
    public static final ResourceKey<Registry<Substance>> KEY = ResourceKey.createRegistryKey(
            ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "substance")
    );
    public static final Registry<Substance> REGISTRY = new RegistryBuilder<>(KEY).sync(true).create();

    public static void createRegistry(NewRegistryEvent event) {
        event.register(REGISTRY);
    }


    public static final DeferredRegister<Substance> REGISTER = DeferredRegister.create(
        REGISTRY,
        TestMod.MOD_ID
    );

    
    public static final Supplier<Substance> EXAMPLE = REGISTER.register(
        "example",
        () -> new Substance(0xFF55AA)
    );
}
