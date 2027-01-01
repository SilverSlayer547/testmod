package com.test.testmod.Abstract;

import java.util.Objects;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.test.testmod.Registers.Substances;

import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.RegistryFixedCodec;

public class SubstanceStack {
    public final Holder<Substance> substance;
    public final float amount;
    public final CompoundTag data;

    public SubstanceStack(Holder<Substance> substance, float amount, CompoundTag data) {
        this.substance = substance;
        this.amount = amount;
        this.data = data.copy();
    }

    public SubstanceStack(Holder<Substance> substance, float amount) {
        this.substance = substance;
        this.amount = amount;
        this.data = new CompoundTag();
    }

    public SubstanceStack(Holder<Substance> substance) {
        this.substance = substance;
        this.amount = 1.0f;
        this.data = new CompoundTag();
    }

    public Holder<Substance> getSubstance() {
        return substance;
    }

    public float getAmount() {
        return amount;
    }

    public CompoundTag getData() {
        return data;
    }

    public SubstanceStack copy() {
        return new SubstanceStack(substance, amount, data);
    }

    public SubstanceStack copyWithAmount(float newAmount) {
        return new SubstanceStack(substance, newAmount, data);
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
        return substance.equals(other.getSubstance()) && amount == other.getAmount() && data.equals(other.getData());
    }

    public boolean mixable(SubstanceStack other) {
        return substance.value().mixable(this, other);
    }

    public SubstanceStack mix(SubstanceStack other) {
        return substance.value().mix(this, other);
    }

    public String getDescriptionId() {
        return substance.value().getDescriptionId(this);
    } 

    public MutableComponent getDisplayName() {
        return substance.value().getDisplayName(this);
    }

    @Override
    public int hashCode() {
        return Objects.hash(substance, amount, data);
    }


    public static final Codec<SubstanceStack> CODEC = RecordCodecBuilder.create(instance ->
        instance.group(
            RegistryFixedCodec.create(Substances.KEY)
                .fieldOf("substance")
                .forGetter(SubstanceStack::getSubstance),

            Codec.FLOAT
                .fieldOf("amount")
                .forGetter(SubstanceStack::getAmount),
            
            CompoundTag.CODEC
                .fieldOf("data")
                .forGetter(SubstanceStack::getData)

        ).apply(instance, SubstanceStack::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, SubstanceStack> STREAM_CODEC = StreamCodec.composite(
        ByteBufCodecs.holderRegistry(Substances.KEY),
        SubstanceStack::getSubstance,

        ByteBufCodecs.FLOAT,
        SubstanceStack::getAmount,

        ByteBufCodecs.COMPOUND_TAG,
        SubstanceStack::getData,

        SubstanceStack::new
    );
}