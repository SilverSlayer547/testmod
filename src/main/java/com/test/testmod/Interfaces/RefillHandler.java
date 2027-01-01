package com.test.testmod.Interfaces;

import java.util.List;

import com.mojang.serialization.Codec;
import com.test.testmod.Abstract.SubstanceStack;
import com.test.testmod.RefillHandlers.FixedRefillHandler;
import com.test.testmod.RefillHandlers.PotionRefillHandler;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public interface RefillHandler {
    Codec<RefillHandler> CODEC = ResourceLocation.CODEC.dispatch(
        "type",
        RefillHandler::type,
        type -> {
            // Temporary to avoid adding another fucking registry
            if (type.equals(FixedRefillHandler.TYPE))
                return FixedRefillHandler.CODEC;
            if (type.equals(PotionRefillHandler.TYPE))
                return PotionRefillHandler.CODEC;
            return null;
        }
    );

    StreamCodec<RegistryFriendlyByteBuf, ResourceLocation> TYPE_STREAM_CODEC = StreamCodec.of(
        (buffer, value) -> ResourceLocation.STREAM_CODEC.encode(buffer, value),
        buffer -> ResourceLocation.STREAM_CODEC.decode(buffer)
    );

    StreamCodec<RegistryFriendlyByteBuf, RefillHandler> STREAM_CODEC = TYPE_STREAM_CODEC.dispatch(
        RefillHandler::type,
        type -> {
            if (type.equals(FixedRefillHandler.TYPE))
                return FixedRefillHandler.STREAM_CODEC;
            if (type.equals(PotionRefillHandler.TYPE))
                return PotionRefillHandler.STREAM_CODEC;
            return null;
        }
    );

    ResourceLocation type();

    List<SubstanceStack> getSubstanceStacks(ItemStack ingredient);
}
