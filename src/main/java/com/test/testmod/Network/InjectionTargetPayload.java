package com.test.testmod.network;

import java.util.UUID;

import com.test.testmod.TestMod;
import com.test.testmod.common.attachment.InjectorAttachment;
import com.test.testmod.registration.Attachments;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record InjectionTargetPayload(int entityId) implements CustomPacketPayload {
    public static final Type<InjectionTargetPayload> TYPE = new Type<>(
        ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "injection_target")
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, InjectionTargetPayload> STREAM_CODEC = StreamCodec.composite(
        ByteBufCodecs.VAR_INT,
        InjectionTargetPayload::entityId,
        InjectionTargetPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(InjectionTargetPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            Player player = context.player();
            
            if (!(player instanceof ServerPlayer serverPlayer)) {
                return;
            }

            ServerLevel level = serverPlayer.serverLevel();
            UUID targetEntityUUID = player.getUUID();
            if (payload.entityId() != -1)
                targetEntityUUID = level.getEntity(payload.entityId()).getUUID();
            
            // Create injector attachment for player
            if (!serverPlayer.hasData(Attachments.INJECTOR)) {
                serverPlayer.setData(Attachments.INJECTOR, new InjectorAttachment());
                serverPlayer.getData(Attachments.INJECTOR).setTarget((LivingEntity)level.getEntity(targetEntityUUID));
            }
        });
    }
}
