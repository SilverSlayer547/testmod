package com.test.testmod.Substances;

import com.test.testmod.Abstract.Substance;
import com.test.testmod.Abstract.SubstanceEffect;
import com.test.testmod.Abstract.SubstanceStack;
import com.test.testmod.SubstanceEffects.PotionSubstanceEffect;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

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
}
