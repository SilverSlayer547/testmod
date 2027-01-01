package com.test.testmod.registration;

import com.test.testmod.TestMod;
import com.test.testmod.substance.PotionSubstance;
import com.test.testmod.substance.Substance;
import com.test.testmod.substance.effect.MilkSubstanceEffect;
import com.test.testmod.substance.effect.PotionSubstanceEffect;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffects;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;

public class Substances {
    public static final ResourceKey<Registry<Substance>> KEY = ResourceKey.createRegistryKey(
            ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "substance")
    );
    public static final Registry<Substance> REGISTRY = new RegistryBuilder<>(KEY).sync(true).create();

    @SubscribeEvent
    public static void createRegistry(NewRegistryEvent event) {
        event.register(REGISTRY);
    }


    public static final DeferredRegister<Substance> REGISTER = DeferredRegister.create(
        KEY,
        TestMod.MOD_ID
    );

    
    public static final Holder<Substance> WATER = REGISTER.register(
        "water",
        () -> new Substance(0x3F76E4)
    );

    public static final Holder<Substance> LAVA = REGISTER.register(
        "lava",
        () -> new Substance(0xFE432A, new PotionSubstanceEffect(MobEffects.FIRE_RESISTANCE, (250.0f / (60.f * 20.0f)), 0))
    );

    public static final Holder<Substance> MILK = REGISTER.register(
        "milk",
        () -> new Substance(0xFDFFF5, new MilkSubstanceEffect())
    );

    public static final Holder<Substance> PURE_RED = REGISTER.register(
        "pure_red",
        () -> new Substance(0xFF0000)
    );

    public static final Holder<Substance> PURE_GREEN = REGISTER.register(
        "pure_green",
        () -> new Substance(0x00FF00)
    );

    public static final Holder<Substance> PURE_BLUE = REGISTER.register(
        "pure_blue",
        () -> new Substance(0x0000FF)
    );

    public static final Holder<Substance> POTION = REGISTER.register(
        "potion",
        () -> new PotionSubstance()
    );

    // Put these notes here for now
    // Medicine has three values and two rates
    // Values: 'stored', 'absorbed', 'eliminated'
    // Rates: 'absorptionRate', 'eliminationRate'
    // [stored] -absorptionRate-> [absorbed] -eliminationRate-> [eliminated]
    public static final Holder<Substance> PAINKILLER = REGISTER.register(
        "painkiller",
        () -> new Substance(0xF5DB95)
    );
}
