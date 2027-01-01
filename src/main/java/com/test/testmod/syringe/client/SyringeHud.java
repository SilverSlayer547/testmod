package com.test.testmod.syringe.client;

import com.test.testmod.TestMod;
import com.test.testmod.registration.Items;
import com.test.testmod.syringe.SyringeItem;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

@EventBusSubscriber(value = Dist.CLIENT, modid = TestMod.MOD_ID)
public class SyringeHud {
    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        GuiGraphics graphics = event.getGuiGraphics();
        Font font = Minecraft.getInstance().font;

        int width = graphics.guiWidth();
        int height = graphics.guiHeight();

        int verticalOffset = -16;

        LocalPlayer player = Minecraft.getInstance().player;
        // TODO: Only works if syringe is in main hand. Fix this later
        ItemStack item = player.getMainHandItem();

        if (item.getItem().equals(Items.SYRINGE.get())) {
            String percentageText = Math.round(SyringeItem.getFillPercentage(item) * 100) + "%";
            graphics.drawCenteredString(font, percentageText, width / 2, height / 2 + verticalOffset, 0xFFFFFF);
        }
        
    }
}
