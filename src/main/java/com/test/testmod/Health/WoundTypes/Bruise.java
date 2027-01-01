package com.test.testmod.Health.WoundTypes;

import com.test.testmod.Health.Wound;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class Bruise extends WoundType {
    public Bruise() {
        super();
    }

    public MutableComponent getDisplayName(Wound wound) {
        return Component.literal("Bruise"); // Replace with translatable string later
    }

    public MutableComponent getDescription(Wound wound) {
        return Component.literal("Youch");
    }
}
