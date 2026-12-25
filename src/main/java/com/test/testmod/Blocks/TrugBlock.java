package com.test.testmod.Blocks;

import javax.annotation.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;


public class TrugBlock extends Block {

    public static final BooleanProperty HANGING = BlockStateProperties.HANGING; // Using some BlockStateProperties to use already made ones.
    // public static final DirectionProperty facingProperty = DirectionProperty.create("facing", Direction.Axis.X); // This is left as an example for making my own
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    public TrugBlock(BlockBehaviour.Properties properties) {
        super(properties);
        // Set default blockstate
        registerDefaultState(stateDefinition.any()
            .setValue(HANGING, false)
            .setValue(FACING, Direction.NORTH)
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HANGING, FACING);
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState finalState = defaultBlockState();

        // Set placement direction
        // finalState = finalState.setValue(
        //     FACING,
        //     Direction.getFacing(context.getPlayer(), Direction.Plane.HORIZONTAL);
        // );

        boolean isHanging = false;

        if (context.getClickedFace() == Direction.DOWN) {
            isHanging = true;
        } else {
            boolean aboveSupportive = Block.canSupportCenter(context.getLevel(), context.getClickedPos().relative(Direction.UP), Direction.DOWN);
            boolean belowSupportive = Block.canSupportCenter(context.getLevel(), context.getClickedPos().relative(Direction.DOWN), Direction.UP);

            if (aboveSupportive && !belowSupportive) {
                isHanging = true;
            }
        }
        System.out.println(isHanging);

        finalState = finalState.setValue(HANGING, isHanging);

        //
        return finalState;
    }

    // References:
    // LanternBlock#canSurvive
    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction supportedDirection = state.getValue(HANGING) ? Direction.UP : Direction.DOWN;

        return Block.canSupportCenter(
            level,
            pos.relative(supportedDirection), // Position of supporting block
            supportedDirection.getOpposite()  // Direction the trug is from block
        );
    }
}
