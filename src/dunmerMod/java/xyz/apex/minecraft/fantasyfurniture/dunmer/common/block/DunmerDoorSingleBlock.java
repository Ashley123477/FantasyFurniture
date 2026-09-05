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

public final class DunmerDoorSingleBlock extends BaseBlockComponentHolder
{
    public DunmerDoorSingleBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerDoorSingleBlock createCodecInstance(Properties properties)
    {
        return new DunmerDoorSingleBlock(properties);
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

        // Historical (legacy) door collision: the single canonical shape rotated to
        // the state-dependent orientation — a left-hinge door faces away from the
        // stored facing while closed, open doors face the counter-clockwise side, and
        // a right-hinge door faces the stored facing while closed. The legacy Dunmer
        // doors additionally shifted the open panel by .065 beyond the standard .81
        // (legacy HitBoxes.Dunmer door accessors), i.e. .875 in total.
        var shapeFacing = open
                ? facing.getCounterClockWise()
                : (hinge == DoorHingeSide.LEFT ? facing : facing.getOpposite());

        var shape = VoxelShapeHelper.rotateHorizontal(DunmerShapes.DOOR_SINGLE_SHAPE, shapeFacing);

        if(MultiBlockComponent.getIndex(getRequiredComponent(BlockComponentTypes.MULTI_BLOCK).getMultiBlockType(), blockState) != 0)
            shape = shape.move(0D, -1D, 0D);

        if((hinge == DoorHingeSide.LEFT && open) || (hinge == DoorHingeSide.RIGHT && !open))
            shape = shape.move(-0.875D * shapeFacing.getStepX(), 0D, -0.875D * shapeFacing.getStepZ());

        return shape;
    }
}