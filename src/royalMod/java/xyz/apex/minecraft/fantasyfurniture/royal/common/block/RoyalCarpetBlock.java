package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.BlockHitResult;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

/**
 * Royal carpet: a dyeable carpet. Unlike the other royal blocks the carpet is a
 * vanilla {@link CarpetBlock}, so the dye color is managed directly on the block
 * state (the component framework is not available on vanilla block classes).
 */
public final class RoyalCarpetBlock extends CarpetBlock
{
    public RoyalCarpetBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public com.mojang.serialization.MapCodec<? extends CarpetBlock> codec()
    {
        return net.minecraft.world.level.block.state.BlockBehaviour.simpleCodec(RoyalCarpetBlock::new);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        super.createBlockStateDefinition(builder);
        builder.add(DyeColorBlockComponent.DYE_COLOR);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context)
    {
        var state = super.getStateForPlacement(context);

        if(state != null)
        {
            var level = context.getLevel();
            var targetState = level.getBlockState(context.getClickedPos());

            var dyeColor = DyeColorBlockComponent.dyeFromItem(context.getItemInHand())
                    .or(() -> targetState.getBlock() == this
                            ? java.util.Optional.of(targetState.getValue(DyeColorBlockComponent.DYE_COLOR))
                            : java.util.Optional.empty())
                    .orElse(DyeColor.WHITE);

            state = state.setValue(DyeColorBlockComponent.DYE_COLOR, dyeColor);
        }

        return state;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos pos, Player player, BlockHitResult hit)
    {
        var stack = player.getMainHandItem();

        if(DyeColorBlockComponent.isDye(stack))
        {
            var dyeColor = DyeColor.getColor(stack);

            if(dyeColor != null && blockState.getValue(DyeColorBlockComponent.DYE_COLOR) != dyeColor)
            {
                level.setBlock(pos, blockState.setValue(DyeColorBlockComponent.DYE_COLOR, dyeColor), 3);

                if(!player.getAbilities().instabuild)
                    stack.shrink(1);

                return InteractionResult.sidedSuccess(level.isClientSide);
            }
        }

        return super.useWithoutItem(blockState, level, pos, player, hit);
    }

    @Override
    public ItemStack getCloneItemStack(net.minecraft.world.level.LevelReader level, BlockPos pos, BlockState blockState)
    {
        var stack = super.getCloneItemStack(level, pos, blockState);

        if(DyeColorBlockComponent.hasDyeColor(blockState))
        {
            stack.set(DataComponents.DYED_COLOR, new DyedItemColor(blockState.getValue(DyeColorBlockComponent.DYE_COLOR).getId(), false));
        }

        return stack;
    }
}
