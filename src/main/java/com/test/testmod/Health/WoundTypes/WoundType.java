package com.test.testmod.Health.WoundTypes;

import java.util.List;

import com.test.testmod.Abstract.BodyEffect;
import com.test.testmod.Health.Wound;

import net.minecraft.network.chat.MutableComponent;

public class WoundType {

    public WoundType() {}

    public MutableComponent getDisplayName(Wound wound) {
        return null;
    }

    public MutableComponent getDescription(Wound wound) {
        return null;
    }

    public void getImage(Wound wound) {
        return;
    }

    public List<BodyEffect> getBodyEffects(Wound wound) {
        return null;
    }
}
