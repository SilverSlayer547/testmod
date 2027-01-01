package com.test.testmod.common.attachment;

import java.util.HashMap;
import java.util.Map;

import com.test.testmod.substance.Substance;
import com.test.testmod.substance.SubstanceStack;
import com.test.testmod.syringe.InjectionContext;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;

public class InjectionAttachment {
    private final Map<Holder<Substance>, Float> dosages = new HashMap<>();
    private int sources;

    public InjectionAttachment() {
        sources = 0;
    }

    public InjectionContext addDosage(LivingEntity entity, SubstanceStack stack) {
        float previousAmount = getDosage(stack.getSubstance());
        
        dosages.merge(stack.getSubstance(), stack.getAmount(), Float::sum);

        return new InjectionContext(entity, stack, previousAmount, stack.getAmount());
    }

    public float getDosage(Holder<Substance> substance) {
        return dosages.getOrDefault(substance, 0.0f);
    }

    public void addSource() {
        sources += 1;
    }

    public boolean removeSource() {
        sources -= 1;
        System.out.println(sources);
        return sources <= 0;
    }
}
