package com.test.testmod.Substances;

import java.util.List;

import com.test.testmod.Util;
import com.test.testmod.Abstract.SubstanceStack;

import net.minecraft.nbt.CompoundTag;

public class InstantPotionSubstance extends PotionSubstance {
    public InstantPotionSubstance() {
        super();
    }

    public SubstanceStack mix(SubstanceStack stack, SubstanceStack other) {
        int amp1 = stack.getData().getInt("amplifier");
        int amp2 = other.getData().getInt("amplifier");
        int finalAmp = 0;

        float amount1 = stack.getAmount();
        float amount2 = other.getAmount();
        float finalAmount = 0;

        // First, use the higher amplifier for the base
        finalAmp = Math.max(amp1, amp2);

        finalAmount = (float)(amount1 * Math.pow(2, amp1 - finalAmp) + amount2 * Math.pow(2, amp2 - finalAmp));
        
        // Convert into data tag
        CompoundTag resultTag = new CompoundTag();
        resultTag.putString("effect", stack.getData().getString("effect"));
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
}
