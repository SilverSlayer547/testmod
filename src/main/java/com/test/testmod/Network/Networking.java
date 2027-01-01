package com.test.testmod.Network;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class Networking {
    @SubscribeEvent
    public static void register(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(
            InjectionTargetPayload.TYPE,
            InjectionTargetPayload.STREAM_CODEC,
            InjectionTargetPayload::handle
        );
    }
}
