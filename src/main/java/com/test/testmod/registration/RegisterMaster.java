package com.test.testmod.registration;

import com.test.testmod.TestMod;
import com.test.testmod.client.KeyMappings;
import com.test.testmod.syringe.client.SyringeItemExtensions;

import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

public class RegisterMaster {
    // Call in main
    public static void register(IEventBus modBus) {
        Attachments.REGISTER.register(modBus);
        DataComponents.REGISTER.register(modBus);
        Items.REGISTER.register(modBus);
        Blocks.REGISTER.register(modBus);
        BlockEntities.REGISTER.register(modBus);
        SoundEvents.REGISTER.register(modBus);
        CreativeTabs.REGISTER.register(modBus);
        RecipeSerializers.REGISTER.register(modBus);
        Substances.REGISTER.register(modBus);
    }

    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(
            new SyringeItemExtensions(),
            Items.SYRINGE.get()
        );
    }

    @SubscribeEvent
    public static void registerAdditionalModels(ModelEvent.RegisterAdditional event) {
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "item/syringe_back")));
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "item/syringe_fluid")));
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(TestMod.MOD_ID, "item/syringe_front")));
    }

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(KeyMappings.HEALTH_SCREEN.get());
    }
}
