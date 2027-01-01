package com.test.testmod;

import com.test.testmod.network.Networking;
import com.test.testmod.registration.RegisterMaster;
import com.test.testmod.registration.Substances;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod("testmod")
public class TestMod {
    public static final String MOD_ID = "testmod";

    public TestMod(IEventBus modBus, ModContainer container) {
        modBus.addListener(Substances::createRegistry);
        modBus.addListener(RegisterMaster::registerAdditionalModels);
        modBus.addListener(Networking::register);

        RegisterMaster.register(modBus);
    }
}