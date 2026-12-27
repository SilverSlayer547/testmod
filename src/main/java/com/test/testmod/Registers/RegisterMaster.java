package com.test.testmod.Registers;

import net.neoforged.bus.api.IEventBus;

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
}
