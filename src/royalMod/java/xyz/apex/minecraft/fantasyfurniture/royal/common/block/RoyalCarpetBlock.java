package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import java.util.List;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.phys.BlockHitResult;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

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
    protected List<ItemStack> getDrops(BlockState blockState, LootParams.Builder params)
    {
        var drops = super.getDrops(blockState, params);

        for(var drop : drops)
        {
            if(drop.is(asItem()))
                DyeColorBlockComponent.applyToItem(blockState, drop);
        }

        return drops;
    }

    @Override
    public ItemStack getCloneItemStack(net.minecraft.world.level.LevelReader level, BlockPos pos, BlockState blockState)
    {
        var stack = super.getCloneItemStack(level, pos, blockState);

        return DyeColorBlockComponent.applyToItem(blockState, stack);
    }
}
