package com.test.testmod.Interfaces;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public interface Injectable {
    public void beginInjection(LivingEntity livingEntity);

    public void injectionTick(LivingEntity livingEntity, ItemStack stack);

    public void finishInjection(LivingEntity livingEntity);
}
