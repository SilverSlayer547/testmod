package com.test.testmod.BlockEntities;

import com.test.testmod.Registers.BlockEntities;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class TrugBlockEntity extends BlockEntity {
    public TrugBlockEntity(BlockPos pos, BlockState state) {
        super(BlockEntities.TRUG.get(), pos, state);
    }
}
