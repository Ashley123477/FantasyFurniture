package xyz.apex.minecraft.fantasyfurniture.necrolord.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.NecrolordFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.DoorComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
// Two blocks tall (model frame, root at the top).
public final class NecrolordDoorSingleBlock extends BaseBlockComponentHolder
{
    public NecrolordDoorSingleBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected NecrolordDoorSingleBlock createCodecInstance(Properties properties)
    {
        return new NecrolordDoorSingleBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(NecrolordFurnitureSet.MB_2TALL));
        registrar.register(DoorComponent.COMPONENT_TYPE, component -> component.withBlockSetType(NecrolordFurnitureSet.WOOD_TYPE));

    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);
        var open = blockState.getValue(DoorComponent.OPEN);
        var hinge = blockState.getValue(DoorComponent.HINGE);

        var shapeFacing = open
                ? facing.getCounterClockWise()
                : (hinge == DoorHingeSide.LEFT ? facing : facing.getOpposite());
        var shape = VoxelShapeHelper.rotateHorizontal(NecrolordShapes.DOOR_SINGLE_SHAPE, shapeFacing);

        if(MultiBlockComponent.getIndex(NecrolordFurnitureSet.MB_2TALL, blockState) != 0)
            shape = shape.move(0D, -1D, 0D);

        if((hinge == DoorHingeSide.LEFT && open) || (hinge == DoorHingeSide.RIGHT && !open))
            shape = shape.move(-0.875D * shapeFacing.getStepX(), 0D, -0.875D * shapeFacing.getStepZ());

        return shape;
    }

}
