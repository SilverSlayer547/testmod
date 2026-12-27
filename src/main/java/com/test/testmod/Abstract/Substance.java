package com.test.testmod.Abstract;

public class Substance {
    private final int color;

    public Substance(int color) {
        this.color = color;
    }

    public int getColor(SubstanceStack stack) {
        return color;
    }
}