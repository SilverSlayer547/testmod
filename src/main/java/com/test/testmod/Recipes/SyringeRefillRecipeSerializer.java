package com.test.testmod.Recipes;

import java.util.ArrayList;
import java.util.List;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.test.testmod.Abstract.SubstanceStack;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class SyringeRefillRecipeSerializer implements RecipeSerializer<SyringeRefillRecipe>{
    // Codec for RefillEntry record
    public static final Codec<SyringeRefillRecipe.RefillEntry> REFILL_ENTRY_CODEC = RecordCodecBuilder.create(instance ->
        instance.group(
            Ingredient.CODEC.fieldOf("ingredient")
                .forGetter(SyringeRefillRecipe.RefillEntry::ingredient),

            SubstanceStack.CODEC.fieldOf("substance_stack")
                .forGetter(SyringeRefillRecipe.RefillEntry::stack)
            
        ).apply(instance, SyringeRefillRecipe.RefillEntry::new)
    );

    // Codec for list of RefillEntries (MapCodec for JSON friendliness)
    public static final MapCodec<SyringeRefillRecipe> CODEC = RecordCodecBuilder.mapCodec(instance ->
        instance.group(
            Codec.list(REFILL_ENTRY_CODEC).fieldOf("refills")
                .forGetter(SyringeRefillRecipe::getRefills)
        
        ).apply(instance, SyringeRefillRecipe::new)
    );

    // Stream codec for RefillEntry record
    public static final StreamCodec<RegistryFriendlyByteBuf, SyringeRefillRecipe.RefillEntry> REFILL_ENTRY_STREAM_CODEC = 
        StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC,
            SyringeRefillRecipe.RefillEntry::ingredient,

            SubstanceStack.STREAM_CODEC,
            SyringeRefillRecipe.RefillEntry::stack,

            SyringeRefillRecipe.RefillEntry::new
        );
    

    // Stream codec for list of RefillEntries
    public static final StreamCodec<RegistryFriendlyByteBuf, List<SyringeRefillRecipe.RefillEntry>> REFILLS_STREAM_CODEC = 
        ByteBufCodecs.collection(
            ArrayList::new,
            REFILL_ENTRY_STREAM_CODEC
        );
    
    // Stream codec for recipe itself
    public static final StreamCodec<RegistryFriendlyByteBuf, SyringeRefillRecipe> STREAM_CODEC = REFILLS_STREAM_CODEC.map(
        SyringeRefillRecipe::new,
        SyringeRefillRecipe::getRefills
    );

    // FINALLY THE FOCUKCKFIJEIWFIWJEFOIEFWF
    @Override
    public MapCodec<SyringeRefillRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, SyringeRefillRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}