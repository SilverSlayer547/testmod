package com.test.testmod.Substances;

import java.util.ArrayList;
import java.util.List;

import com.test.testmod.Util;
import com.test.testmod.Abstract.Substance;
import com.test.testmod.Abstract.SubstanceEffect;
import com.test.testmod.Abstract.SubstanceStack;
import com.test.testmod.SubstanceEffects.PotionSubstanceEffect;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;

public class PotionSubstance extends Substance {
    public PotionSubstance() {
        super(0);
    }

    @Override
    public int getColor(SubstanceStack stack) {
        return stack.data.getInt("color");
    }

    @Override
    public SubstanceEffect getEffect(SubstanceStack stack) {
        SubstanceEffect result = new PotionSubstanceEffect(
            BuiltInRegistries.MOB_EFFECT.getHolder(ResourceLocation.parse(stack.data.getString("effect"))).orElseThrow(),
            250.0f / stack.data.getInt("duration"),
            stack.data.getInt("amplifier")
        );

        return result;
    }

    @Override
    public boolean mixable(SubstanceStack stack, SubstanceStack other) {
        return (
            (stack.getSubstance().equals(other.getSubstance())) && 
            (stack.getData().getString("effect").equals(other.getData().getString("effect")))
        );
    }

    public SubstanceStack mix(SubstanceStack stack, SubstanceStack other) {
        int amp1 = stack.getData().getInt("amplifier");
        int amp2 = other.getData().getInt("amplifier");
        int finalAmp = 0;

        int dur1 = stack.getData().getInt("duration");
        int dur2 = other.getData().getInt("duration");
        int finalDur = 0;

        float amount1 = stack.getAmount();
        float amount2 = other.getAmount();
        float finalAmount = amount1 + amount2;

        // First, use the higher amplifier for the base
        finalAmp = Math.max(amp1, amp2);

        // Now, calculate the duration
        finalDur = 
            (int)(
                dur1 *
                (amount1 / finalAmount) *
                Math.pow(2, amp1 - finalAmp)
            ) +
            (int)(
                dur2 *
                (amount2 / finalAmount) *
                Math.pow(2, amp2 - finalAmp)
            );

            System.out.println(dur1 + " * " + (amount1 / finalAmount) + " * " + (Math.pow(2, amp1 - finalAmp)));
            System.out.println(dur2 + " * " + (amount2 / finalAmount) + " * " + (Math.pow(2, amp2 - finalAmp)));
            System.out.println(finalDur);
        
        // Convert into data tag
        CompoundTag resultTag = new CompoundTag();
        resultTag.putString("effect", stack.getData().getString("effect"));
        resultTag.putInt("duration", finalDur);
        resultTag.putInt("amplifier", finalAmp);
        resultTag.putInt("color", Util.mixColorsWeighted(
            List.of(
                stack.getData().getInt("color"),
                other.getData().getInt("color")
            ),
            List.of(
                amount1,
                amount2
            )
        ));

        // Return final result
        return new SubstanceStack(stack.getSubstance(), finalAmount, resultTag);
    }

    public MobEffectInstance getProportionalEffect(SubstanceStack stack) {
        return new MobEffectInstance(
            BuiltInRegistries.MOB_EFFECT.getHolder(ResourceLocation.parse(stack.getData().getString("effect"))).orElseThrow(),
            (int)(stack.getData().getInt("duration") * (stack.getAmount() / 250.0f)),
            stack.getData().getInt("amplifier")
        );
    }
}
