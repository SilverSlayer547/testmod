package com.test.testmod.client;

import com.test.testmod.TestMod;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(value = Dist.CLIENT, modid = TestMod.MOD_ID)
public class ClientTickEvents {
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        // Open health panel key pressed
        if (ClientKeyMappings.OPEN_HEALTH_SCREEN.consumeClick()) {
            // Minecraft.getInstance().setScreen();
            System.out.println("We are heerrereee!");
        }
    }
}
