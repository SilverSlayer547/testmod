package com.test.testmod.syringe;

import com.test.testmod.substance.SubstanceStack;

import net.minecraft.world.entity.LivingEntity;

public class InjectionContext {
    private final LivingEntity entity; // Recipient
    private final SubstanceStack stack; // Full stack for this substance
    private final float accumulated; // Amount of this substance injected this session
    private final float injectedAmount; // Amount of this substance injected since last tick

    public InjectionContext(
        LivingEntity entity,
        SubstanceStack stack,
        float accumulated,
        float injectedAmount
    ) {
        this.entity = entity;
        this.stack = stack;
        this.accumulated = accumulated;
        this.injectedAmount = injectedAmount;
    }

    public LivingEntity getEntity() {
        return entity;
    }

    public SubstanceStack getStack() {
        return stack;
    }

    public float getAccumulated() {
        return accumulated;
    }

    public float getInjectedAmount() {
        return injectedAmount;
    }

    // Helper
    public int newEvents(float increment) {
        return (int)((getAccumulated() + getInjectedAmount()) / increment) - (int)(getAccumulated() / increment);
    }

}
