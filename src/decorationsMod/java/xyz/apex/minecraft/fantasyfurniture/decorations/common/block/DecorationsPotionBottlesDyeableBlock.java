package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsPotionBottlesDyeableBlock extends DecorationsStackedBlock.Dyeable
{
    public DecorationsPotionBottlesDyeableBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsPotionBottlesDyeableBlock createCodecInstance(Properties properties)
    {
        return new DecorationsPotionBottlesDyeableBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return DecorationsPotionBottlesBlock.POTIONS;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var count = blockState.getValue(DecorationsPotionBottlesBlock.POTIONS);
        var shape = switch(count)
        {
            case 1 -> DecorationsShapes.POTIONS_SHAPE_1;
            case 2 -> DecorationsShapes.POTIONS_SHAPE_2;
            default -> DecorationsShapes.POTIONS_SHAPE_0;
        };

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}