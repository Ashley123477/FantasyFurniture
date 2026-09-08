package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsPotionBottlesBlock extends DecorationsStackedBlock
{
    public static final IntegerProperty POTIONS = IntegerProperty.create("potions", 0, 2);

    public DecorationsPotionBottlesBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsPotionBottlesBlock createCodecInstance(Properties properties)
    {
        return new DecorationsPotionBottlesBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return POTIONS;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var count = blockState.getValue(POTIONS);
        var shape = switch(count)
        {
            case 1 -> DecorationsShapes.POTIONS_SHAPE_1;
            case 2 -> DecorationsShapes.POTIONS_SHAPE_2;
            default -> DecorationsShapes.POTIONS_SHAPE_0;
        };

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}