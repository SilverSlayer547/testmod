package com.test.testmod.common.attachment;

import net.minecraft.world.entity.LivingEntity;

public class InjectorAttachment {
    private LivingEntity target;

    public InjectorAttachment() {
        this.target = null;
    }

    public void setTarget(LivingEntity target) {
        this.target = target;
    }

    public LivingEntity getTarget() {
        return target;
    }
}
