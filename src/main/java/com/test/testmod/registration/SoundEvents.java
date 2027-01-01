package com.test.testmod.registration;

import com.test.testmod.TestMod;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SoundEvents {
    public static final DeferredRegister<SoundEvent> REGISTER = DeferredRegister.create(
        BuiltInRegistries.SOUND_EVENT,
        TestMod.MOD_ID
    );


    public static final Holder<SoundEvent> TRUG_PICKUP = REGISTER.register(
        "trug_pickup",
        SoundEvent::createVariableRangeEvent
    );
}
