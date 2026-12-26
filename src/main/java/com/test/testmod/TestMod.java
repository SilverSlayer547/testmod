package com.test.testmod;

import com.test.testmod.Registers.RegisterMaster;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod("testmod")
public class TestMod {
    public static final String MOD_ID = "testmod";

    public TestMod(IEventBus modBus, ModContainer container) {
        RegisterMaster.register(modBus);
    }
}