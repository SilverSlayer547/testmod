package com.test.testmod;

import com.test.testmod.Registers.RegisterMaster;
import com.test.testmod.Registers.Substances;
import com.test.testmod.Network.Networking;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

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