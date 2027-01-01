package com.test.testmod.Registers;

import org.lwjgl.glfw.GLFW;

import com.mojang.blaze3d.platform.InputConstants;

import cpw.mods.util.Lazy;
import net.minecraft.client.KeyMapping;

public class KeyMappings {
    public static final Lazy<KeyMapping> HEALTH_SCREEN = Lazy.of(() -> new KeyMapping(
        "key.testmod.health_screen",
        InputConstants.Type.KEYSYM,
        GLFW.GLFW_KEY_K,
        "key.categories.misc"
    ));
}
