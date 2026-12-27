package com.test.testmod.Abstract;

import net.minecraft.core.Holder;

public class SubstanceStack {
    public final Holder<Substance> substance;
    public final float amount;

    public SubstanceStack(Holder<Substance> substance, float amount) {
        this.substance = substance;
        this.amount = amount;
    }

    public SubstanceStack(Holder<Substance> substance) {
        this.substance = substance;
        this.amount = 0.0f;
    }

    public Holder<Substance> getSubstance() {
        return substance;
    }

    public float getAmount() {
        return amount;
    }

    public SubstanceStack copy() {
        return new SubstanceStack(substance, amount);
    }

    public SubstanceStack copyWithAmount(float newAmount) {
        return new SubstanceStack(substance, newAmount);
    }


    public int getColor() {
        return substance.value().getColor(this);
    }

    public boolean equals(SubstanceStack other) {
        return substance.equals(other.substance);
    }
}