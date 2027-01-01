package com.test.testmod.Abstract;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;

public class Substance {
    private final int color;
    private final SubstanceEffect effect;

    public Substance(int color) {
        this.color = color;
        this.effect = new SubstanceEffect();
    }

    public Substance(int color, SubstanceEffect effect) {
        this.color = color;
        this.effect = effect;
    }

    public String getDescriptionId(SubstanceStack stack) {
        ResourceLocation id = stack.getSubstance().unwrapKey().orElseThrow().location();
        return "substance." + id.getNamespace() + "." + id.getPath();
    }

    public MutableComponent getDisplayName(SubstanceStack stack) {
        return Component.translatable(getDescriptionId(stack));
    }

    public int getColor(SubstanceStack stack) {
        return color;
    }

    public SubstanceEffect getEffect(SubstanceStack stack) {
        return effect;
    }

    public boolean applyEffect(InjectionContext context) {
        return getEffect(context.getStack()).apply(context);
    }

    public boolean mixable(SubstanceStack stack, SubstanceStack other) {
        return stack.getSubstance().equals(other.getSubstance()) && stack.getData().equals(other.getData());
    }

    public SubstanceStack mix(SubstanceStack stack, SubstanceStack other) {
        return stack.copyWithAmount(stack.getAmount() + other.getAmount());
    }
}