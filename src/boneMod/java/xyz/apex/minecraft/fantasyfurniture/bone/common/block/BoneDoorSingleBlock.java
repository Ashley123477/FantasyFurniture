package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.DoorComponent;

public final class BoneDoorSingleBlock extends BaseBlockComponentHolder
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 16D, 3D, 3D),
            box(0D, 29D, 0D, 16D, 32D, 3D),
            box(14D, 2D, .5D, 16D, 29D, 2.5D),
            box(10.5D, 2D, .5D, 12.5D, 29D, 2.5D),
            box(7D, 2D, .5D, 9D, 29D, 2.5D),
            box(3.5D, 2D, .5D, 5.5D, 29D, 2.5D),
            box(0D, 2D, .5D, 2D, 29D, 2.5D)
    );

    public BoneDoorSingleBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneDoorSingleBlock createCodecInstance(Properties properties)
    {
        return new BoneDoorSingleBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(BoneFurnitureSet.MB_2TALL));
        registrar.register(DoorComponent.COMPONENT_TYPE, component -> component.withBlockSetType(BoneFurnitureSet.WOOD_TYPE));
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
        // a right-hinge door faces the stored facing while closed — with the open
        // panel shifted towards its hinge end.
        var shapeFacing = open
                ? facing.getCounterClockWise()
                : (hinge == DoorHingeSide.LEFT ? facing : facing.getOpposite());

        var shape = VoxelShapeHelper.rotateHorizontal(SHAPE, shapeFacing);

        if(MultiBlockComponent.getIndex(getRequiredComponent(BlockComponentTypes.MULTI_BLOCK).getMultiBlockType(), blockState) != 0)
            shape = shape.move(0D, -1D, 0D);

        if((hinge == DoorHingeSide.LEFT && open) || (hinge == DoorHingeSide.RIGHT && !open))
            shape = shape.move(-0.81 * shapeFacing.getStepX(), 0D, -0.81 * shapeFacing.getStepZ());

        return shape;
    }
}