package com.test.testmod.RefillHandlers;

import java.util.List;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.test.testmod.TestMod;
import com.test.testmod.Abstract.SubstanceStack;
import com.test.testmod.Interfaces.RefillHandler;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class FixedRefillHandler implements RefillHandler {
    public static final ResourceLocation TYPE = ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "fixed");
    public static final MapCodec<FixedRefillHandler> CODEC = RecordCodecBuilder.mapCodec(instance -> 
        instance.group(
            SubstanceStack.CODEC
                .fieldOf("stack")
                .forGetter(FixedRefillHandler::getSubstanceStack)
        ).apply(instance, FixedRefillHandler::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, FixedRefillHandler> STREAM_CODEC = StreamCodec.composite(
        SubstanceStack.STREAM_CODEC,
        FixedRefillHandler::getSubstanceStack,

        FixedRefillHandler::new
    );

    public final SubstanceStack stack;

    public FixedRefillHandler(SubstanceStack stack) {
        this.stack = stack;
    }

    @Override
    public List<SubstanceStack> getSubstanceStacks(ItemStack ingredient) {
        return List.of(stack);
    }

    public SubstanceStack getSubstanceStack() {
        return stack;
    }

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
