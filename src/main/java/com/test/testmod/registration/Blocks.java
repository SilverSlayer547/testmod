package com.test.testmod.registration;

import com.test.testmod.TestMod;
import com.test.testmod.block.TrugBlock;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Blocks {
    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(
        TestMod.MOD_ID
    );

    public static final DeferredBlock<Block> EXAMPLE = REGISTER.registerBlock(
        "example_block",
        Block::new,
        BlockBehaviour.Properties.of()
            .destroyTime(2.0f)
            .explosionResistance(10.0f)
            .sound(SoundType.GRAVEL)
            .lightLevel(state -> 7)
    );

    public static final DeferredBlock<Block> TRUG = REGISTER.registerBlock(
        "trug",
        TrugBlock::new,
        BlockBehaviour.Properties.of()
            .destroyTime(2.0f)
            .explosionResistance(10.0f)
            .sound(SoundType.BAMBOO_WOOD)
    );
}
