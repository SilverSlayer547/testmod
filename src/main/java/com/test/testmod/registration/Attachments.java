package com.test.testmod.registration;

import com.test.testmod.TestMod;
import com.test.testmod.common.attachment.HealthAttachment;
import com.test.testmod.common.attachment.InjectionAttachment;
import com.test.testmod.common.attachment.InjectorAttachment;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class Attachments {
    public static final DeferredRegister<AttachmentType<?>> REGISTER = DeferredRegister.create(
        NeoForgeRegistries.ATTACHMENT_TYPES,
        TestMod.MOD_ID
    );

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<InjectionAttachment>> INJECTION =
        REGISTER.register(
            "injection",
            () -> AttachmentType.builder(InjectionAttachment::new).build()
        );

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<InjectorAttachment>> INJECTOR =
        REGISTER.register(
            "injector",
            () -> AttachmentType.builder(InjectorAttachment::new).build()
        );
    
    public static final DeferredHolder<AttachmentType<?>, AttachmentType<HealthAttachment>> HEALTH = 
        REGISTER.register(
            "health",
            () -> AttachmentType.builder(HealthAttachment::new).build()
        );
}
