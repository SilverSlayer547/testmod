package com.test.testmod.Abstract;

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

    public int getColor(SubstanceStack stack) {
        return color;
    }

    public SubstanceEffect getEffect(SubstanceStack stack) {
        return effect;
    }

    public boolean applyEffect(InjectionContext context) {
        return getEffect(context.getStack()).apply(context);
    }
}