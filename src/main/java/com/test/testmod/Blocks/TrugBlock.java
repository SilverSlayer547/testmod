package com.test.testmod.Blocks;

import javax.annotation.Nullable;

import com.test.testmod.BlockEntities.TrugBlockEntity;
import com.test.testmod.Registers.SoundEvents;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.phys.BlockHitResult;


public class TrugBlock extends Block implements EntityBlock {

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

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (player.isShiftKeyDown()) {
            // Remove block
            level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
            
            // Give item to player
            // TODO: Transfer data from block to item
            player.getInventory().placeItemBackInInventory(new ItemStack(this.asItem()));

            // Play sound
            level.playSound(player, pos, SoundEvents.TRUG_PICKUP.value(), SoundSource.BLOCKS, 1.0F, 1.0F);

            return InteractionResult.SUCCESS_NO_ITEM_USED;
        } else {
            return InteractionResult.PASS;
        }
    }


    // Block entity stuff
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new TrugBlockEntity(pos, state);
    }
}
