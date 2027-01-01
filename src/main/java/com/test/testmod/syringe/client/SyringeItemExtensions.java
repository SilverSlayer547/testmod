package com.test.testmod.syringe.client;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public class SyringeItemExtensions implements IClientItemExtensions {
    private final SyringeRenderer syringeBEWLR = new SyringeRenderer();

    @Override
    public BlockEntityWithoutLevelRenderer getCustomRenderer() {
        return syringeBEWLR;
    }
}
