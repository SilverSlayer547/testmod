package com.test.testmod.Abstract;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.test.testmod.Util;
import com.test.testmod.Registers.Substances;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public class SubstanceMixture {
    public static final SubstanceMixture EMPTY = new SubstanceMixture();
    public static final SubstanceMixture TEST_MIXTURE = new SubstanceMixture(List.of(
        new SubstanceStack(Substances.WATER, 100.0f),
        new SubstanceStack(Substances.LAVA, 25.0f),
        new SubstanceStack(Substances.MILK, 50.0f)
    ));
    
    private final List<SubstanceStack> contents;

    public SubstanceMixture() {
        this.contents = List.of();
    }

    public SubstanceMixture(List<SubstanceStack> contents) {
        this.contents = List.copyOf(contents);
    }

    public List<SubstanceStack> getContents() {
        return List.copyOf(contents);
    }

    public float getTotalAmount() {
        float total = 0.0f;
        for (SubstanceStack stack : contents) {
            total += stack.getAmount();
        }

        return total;
    }

    public SubstanceStack getSubstance(Substance substance) {
        for (int i = 0; i < contents.size(); i++) {
            SubstanceStack existing = contents.get(i);
            
            if (existing.substance.value().equals(substance)) {
                return existing;
            }
        }

        return null;
    }

    public boolean containsSubstance(Substance substance) {
        return getSubstance(substance) != null;
    }

    public boolean isEmpty() {
        return contents.isEmpty();
    }

    public int getColor() {
        List<Integer> colors = new ArrayList<>();
        List<Float> amounts = new ArrayList<>();
        for (SubstanceStack stack : contents) {
            colors.add(stack.getColor());
            amounts.add(stack.getAmount());
        }

        return Util.mixColorsWeighted(colors, amounts);
    }

    public SubstanceMixture copy() {
        return new SubstanceMixture(contents);
    }

    public SubstanceMixture addSubstance(SubstanceStack stack) {
        List<SubstanceStack> newContents = new ArrayList<>(contents);
        
        // Loop over existing contents
        for (int i = 0; i < newContents.size(); i++) {
            SubstanceStack existing = newContents.get(i);

            // If a match is found, combine and return
            if (existing.equalSubstances(stack)) {
                newContents.set(i, existing.copyWithAmount(existing.getAmount() + stack.getAmount()));
                return new SubstanceMixture(newContents);
            }
        }

        // Otherwise add as a new substance to the list and return
        newContents.add(stack);
        return new SubstanceMixture(newContents);
    }

    // Remove an entire substance stack. Amount does not matter here.
    public SubstanceMixture removeSubstance(SubstanceStack stack) {
        List<SubstanceStack> newContents = new ArrayList<>(contents);

        for (int i = 0; i < newContents.size(); i++) {
            SubstanceStack existing = newContents.get(i);

            if (existing.equalSubstances(stack)) {
                newContents.remove(i);
                return new SubstanceMixture(newContents);
            }
        }

        return this;
    }

    public SubstanceMixture removeSubstance(SubstanceStack stack, float amount) {
        List<SubstanceStack> newContents = new ArrayList<>(contents);

        for (int i = 0; i < newContents.size(); i++) {
            SubstanceStack existing = newContents.get(i);

            if (existing.equalSubstances(stack)) {
                if (existing.getAmount() < amount) {
                    newContents.remove(i);
                } else {
                    newContents.set(i, existing.copyWithAmount(existing.getAmount() - amount));
                }
                return new SubstanceMixture(newContents);
            }
        }

        return this;
    }

    public SubstanceMixture getProportionalAmount(float amount) {
        // Eventually add error checking for if amount is invalid
        
        // Edge-case McGee's here
        if (getTotalAmount() == 0 ) return SubstanceMixture.EMPTY;
        if (amount == 0) return SubstanceMixture.EMPTY;

        float ratio = amount / getTotalAmount();
        List<SubstanceStack> newContents = new ArrayList<>();

        for (int i = 0; i < contents.size(); i++) {
            SubstanceStack existing = contents.get(i);

            newContents.add(existing.copyWithAmount(existing.getAmount() * ratio));
        }

        return new SubstanceMixture(newContents);
    }

    public SubstanceMixture removeProportional(float amount) {
        return getProportionalAmount(
            getTotalAmount() - amount
        );
    }

    public SubstanceMixture combine(SubstanceMixture other) {
        List<SubstanceStack> substances = other.getContents();
        SubstanceMixture result = copy();

        for (SubstanceStack stack : substances) {
            result = result.addSubstance(stack);
        }

        return result;
    }

    @Override
    public boolean equals(Object obj) {
        // If itself, yes itself
        if (this == obj) return true;

        // If not substance mixture, why are you checking if it is yes?
        if (!(obj instanceof SubstanceMixture other)) return false;

        // If yes, do what want, me am caveman
        return getContents().equals(other.getContents());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getContents());
    }


    public static final Codec<SubstanceMixture> CODEC = RecordCodecBuilder.create(instance ->
        instance.group(
            Codec.list(SubstanceStack.CODEC).fieldOf("contents")
            .forGetter(SubstanceMixture::getContents)

        ).apply(instance, SubstanceMixture::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, List<SubstanceStack>> CONTENTS_STREAM_CODEC = ByteBufCodecs.collection(
        ArrayList::new,
        SubstanceStack.STREAM_CODEC
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, SubstanceMixture> STREAM_CODEC = CONTENTS_STREAM_CODEC.map(
        SubstanceMixture::new,
        SubstanceMixture::getContents
    );
}