package com.test.testmod.registration;

import java.util.function.Supplier;

import com.test.testmod.TestMod;
import com.test.testmod.syringe.refill.SyringeRefillRecipeSerializer;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> REGISTER = DeferredRegister.create(
        BuiltInRegistries.RECIPE_SERIALIZER,
        TestMod.MOD_ID
    );


    public static final Supplier<RecipeSerializer<?>> SYRINGE_REFILL = REGISTER.register(
        "syringe_refill",
        SyringeRefillRecipeSerializer::new
    );
}
