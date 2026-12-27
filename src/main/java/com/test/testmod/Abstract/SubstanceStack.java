package com.test.testmod.Abstract;

import java.util.Objects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.test.testmod.Registers.Substances;

import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.RegistryFixedCodec;

public class SubstanceStack {
    public final Holder<Substance> substance;
    public final float amount;

    public SubstanceStack(Holder<Substance> substance, float amount) {
        this.substance = substance;
        this.amount = amount;
    }

    public SubstanceStack(Holder<Substance> substance) {
        this.substance = substance;
        this.amount = 1.0f;
    }

    public Holder<Substance> getSubstance() {
        return substance;
    }

    public float getAmount() {
        return amount;
    }

    public SubstanceStack copy() {
        return new SubstanceStack(substance, amount);
    }

    public SubstanceStack copyWithAmount(float newAmount) {
        return new SubstanceStack(substance, newAmount);
    }


    public int getColor() {
        return substance.value().getColor(this);
    }

    @Override
    public boolean equals(Object obj) {
        // If itself, yes itself
        if (this == obj) return true;

        // If not substance stack, why are you checking if it is 4?
        if (!(obj instanceof SubstanceStack other)) return false;

        // If yes, do what want, me am caveman
        return substance.equals(other.getSubstance()) && amount == other.getAmount();
    }

    public boolean equalSubstances(SubstanceStack other) {
        return substance.equals(other.getSubstance());
    }

    @Override
    public int hashCode() {
        return Objects.hash(substance, amount);
    }


    public static final Codec<SubstanceStack> CODEC = RecordCodecBuilder.create(instance ->
        instance.group(
            RegistryFixedCodec.create(Substances.KEY)
                .fieldOf("substance")
                .forGetter(SubstanceStack::getSubstance),

            Codec.FLOAT
                .fieldOf("amount")
                .forGetter(SubstanceStack::getAmount)

        ).apply(instance, SubstanceStack::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, SubstanceStack> STREAM_CODEC = StreamCodec.composite(
        ByteBufCodecs.holderRegistry(Substances.KEY),
        SubstanceStack::getSubstance,

        ByteBufCodecs.FLOAT,
        SubstanceStack::getAmount,

        SubstanceStack::new
    );
}