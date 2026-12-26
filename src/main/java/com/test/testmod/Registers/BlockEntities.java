package com.test.testmod.Registers;

import java.util.function.Supplier;

import com.test.testmod.TestMod;
import com.test.testmod.BlockEntities.TrugBlockEntity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(
        BuiltInRegistries.BLOCK_ENTITY_TYPE,
        TestMod.MOD_ID
    );


    public static final Supplier<BlockEntityType<TrugBlockEntity>> TRUG = REGISTER.register(
        "trug_block_entity",
        () -> BlockEntityType.Builder.of(
            TrugBlockEntity::new,
            Blocks.TRUG.get()
        )
        .build(null)
    );
}
