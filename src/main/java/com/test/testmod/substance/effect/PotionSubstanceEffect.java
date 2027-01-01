package com.test.testmod.substance.effect;

import com.test.testmod.substance.SubstanceEffect;
import com.test.testmod.syringe.InjectionContext;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

public class PotionSubstanceEffect extends SubstanceEffect {
    public final Holder<MobEffect> effect;
    public final float dosage; // mB per tick of effect
    public final int amplifier;

    public PotionSubstanceEffect(Holder<MobEffect> effect, float dosage, int amplifier) {
        this.effect = effect;
        this.dosage = dosage;
        this.amplifier = amplifier;
    }

    public boolean apply(InjectionContext context) {
        int ticks = context.newEvents(dosage);
        if (ticks == 0) return false;

        LivingEntity entity = context.getEntity();
        MobEffectInstance existingEffect = entity.getEffect(effect);

        if (existingEffect != null) {
            ticks += existingEffect.getDuration();
        }

        entity.addEffect(new MobEffectInstance(
            effect,
            ticks,
            amplifier
        ));

        return true;
    }
}
