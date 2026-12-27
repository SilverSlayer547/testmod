package com.test.testmod.Registers;

import com.test.testmod.TestMod;
import com.test.testmod.Abstract.InjectionAttachment;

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
}
