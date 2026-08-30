package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.common.block.SeatBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.ConnectionBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;

public final class BoneSofaBlock extends BaseBlockComponentHolder implements SeatBlock
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 16D, 10D, 16D),
            box(0D, 10D, 13D, 16D, 16D, 16D),
            box(0D, 10D, 0D, 3D, 14D, 16D),
            box(13D, 10D, 0D, 16D, 14D, 16D)
    );

    public BoneSofaBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneSofaBlock createCodecInstance(Properties properties)
    {
        return new BoneSofaBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(ConnectionBlockComponent.SOFA_COMPONENT_TYPE);
        registrar.register(SeatComponent.COMPONENT_TYPE);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);

        var shape = switch(blockState.getValue(getRequiredComponent(ConnectionBlockComponent.SOFA_COMPONENT_TYPE).getProperty())) {
            case LEFT -> VoxelShapeHelper.combine(
                    box(0D, 0D, 0D, 16D, 10D, 16D),
                    box(0D, 10D, 13D, 16D, 16D, 16D),
                    box(0D, 10D, 0D, 3D, 14D, 16D)
            );
            case RIGHT -> VoxelShapeHelper.combine(
                    box(0D, 0D, 0D, 16D, 10D, 16D),
                    box(0D, 10D, 13D, 16D, 16D, 16D),
                    box(13D, 10D, 0D, 16D, 14D, 16D)
            );
            case INNER_LEFT -> VoxelShapeHelper.combine(
                    box(0D, 0D, 0D, 16D, 10D, 16D),
                    box(0D, 10D, 13D, 16D, 16D, 16D),
                    box(0D, 10D, 0D, 3D, 14D, 16D)
            );
            case INNER_RIGHT -> VoxelShapeHelper.combine(
                    box(0D, 0D, 0D, 16D, 10D, 16D),
                    box(0D, 10D, 13D, 16D, 16D, 16D),
                    box(13D, 10D, 0D, 16D, 14D, 16D)
            );
            case OUTER_LEFT -> VoxelShapeHelper.combine(
                    box(0D, 0D, 0D, 16D, 10D, 16D),
                    box(0D, 10D, 13D, 16D, 16D, 16D)
            );
            case OUTER_RIGHT -> VoxelShapeHelper.combine(
                    box(0D, 0D, 0D, 16D, 10D, 16D),
                    box(0D, 10D, 13D, 16D, 16D, 16D)
            );
            default -> SHAPE;
        };

        return VoxelShapeHelper.rotateHorizontal(shape, facing);
    }
}