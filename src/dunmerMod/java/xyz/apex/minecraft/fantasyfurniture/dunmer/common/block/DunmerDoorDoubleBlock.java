package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.DoorComponent;

public final class DunmerDoorDoubleBlock extends BaseBlockComponentHolder
{
    public DunmerDoorDoubleBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerDoorDoubleBlock createCodecInstance(Properties properties)
    {
        return new DunmerDoorDoubleBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(DunmerFurnitureSet.MB_2TALL));
        registrar.register(DoorComponent.COMPONENT_TYPE, component -> component.withBlockSetType(DunmerFurnitureSet.WOOD_TYPE));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);
        var open = blockState.getValue(DoorComponent.OPEN);
        var hinge = blockState.getValue(DoorComponent.HINGE);

        // Historical (legacy) door collision, with the legacy Dunmer extra .065 shift
        // beyond the standard .81 open-panel shift (i.e. .875 in total).
        var shapeFacing = open
                ? facing.getCounterClockWise()
                : (hinge == DoorHingeSide.LEFT ? facing : facing.getOpposite());

        var shape = VoxelShapeHelper.rotateHorizontal(DunmerShapes.DOOR_DOUBLE_SHAPE, shapeFacing);

        if(MultiBlockComponent.getIndex(getRequiredComponent(BlockComponentTypes.MULTI_BLOCK).getMultiBlockType(), blockState) != 0)
            shape = shape.move(0D, -1D, 0D);

        if((hinge == DoorHingeSide.LEFT && open) || (hinge == DoorHingeSide.RIGHT && !open))
            shape = shape.move(-0.875D * shapeFacing.getStepX(), 0D, -0.875D * shapeFacing.getStepZ());

        return shape;
    }
}