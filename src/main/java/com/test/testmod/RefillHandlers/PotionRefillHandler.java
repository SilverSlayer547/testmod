package com.test.testmod.RefillHandlers;

import java.util.ArrayList;
import java.util.List;

import com.google.common.collect.Iterables;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.test.testmod.TestMod;
import com.test.testmod.Abstract.Substance;
import com.test.testmod.Abstract.SubstanceStack;
import com.test.testmod.Interfaces.RefillHandler;
import com.test.testmod.Registers.Substances;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;

public class PotionRefillHandler implements RefillHandler {
    public static final ResourceLocation TYPE = ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "potion");
    public static final MapCodec<PotionRefillHandler> CODEC = RecordCodecBuilder.mapCodec(instance -> 
        instance.group(
            RegistryFixedCodec.create(Substances.KEY)
                .fieldOf("substance")
                .forGetter(PotionRefillHandler::getSubstance),
            
            Codec.FLOAT
                .fieldOf("amount")
                .forGetter(PotionRefillHandler::getAmount)

        ).apply(instance, PotionRefillHandler::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, PotionRefillHandler> STREAM_CODEC = StreamCodec.composite(
        ByteBufCodecs.holderRegistry(Substances.KEY),
        PotionRefillHandler::getSubstance,

        ByteBufCodecs.FLOAT,
        PotionRefillHandler::getAmount,

        PotionRefillHandler::new
    );

    public final Holder<Substance> substance;
    public final float amount;

    public PotionRefillHandler(Holder<Substance> substance, float amount) {
        this.substance = substance;
        this.amount = amount;
    }

    public Holder<Substance> getSubstance() {
        return substance;
    }

    public float getAmount() {
        return amount;
    }

    @Override
    public List<SubstanceStack> getSubstanceStacks(ItemStack ingredient) {
        PotionContents contents = ingredient.get(DataComponents.POTION_CONTENTS);
        
        List<SubstanceStack> result = new ArrayList<>();

        int effectAmount = Iterables.size(contents.getAllEffects());

        for (MobEffectInstance effect : contents.getAllEffects()) {
            CompoundTag data = new CompoundTag();
            data.putInt("amplifier", effect.getAmplifier());
            data.putInt("duration", effect.getDuration() * effectAmount);
            data.putString("effect", BuiltInRegistries.MOB_EFFECT.getKey(effect.getEffect().value()).toString());
            data.putInt("color", contents.getColor());

            result.add(
                new SubstanceStack(
                    substance,
                    amount / (float)effectAmount,
                    data
                )
            );
        }

        return result;
    }

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
