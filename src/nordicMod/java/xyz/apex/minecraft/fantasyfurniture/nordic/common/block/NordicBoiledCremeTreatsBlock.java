package xyz.apex.minecraft.fantasyfurniture.nordic.common.block;

import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.common.block.StackedDecorationBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class NordicBoiledCremeTreatsBlock extends StackedDecorationBlock
{
	public static final VoxelShape SHAPE_0 = box(6D, 0D, 6D, 10D, 2D, 10D);

	public static final VoxelShape SHAPE_1 = VoxelShapeHelper.combine(
			box(9D, 0D, 8D, 13D, 2D, 12D),
			box(2.4000000000000004D, 0D, 3.4000000000000004D, 7.6D, 2D, 8.6D)
	);

	public static final VoxelShape SHAPE_2 = VoxelShapeHelper.combine(
			box(8D, 0D, 10D, 12D, 2D, 14D),
			box(1.4000000000000004D, 0D, 5.4D, 6.6D, 2D, 10.6D),
			box(9.4D, 0D, 2.4000000000000004D, 14.6D, 2D, 7.6D)
	);

	public static final IntegerProperty TREATS = IntegerProperty.create("treats", 0, 2);
	public static final VoxelShape SHAPER_0 = SHAPE_0;
	public static final VoxelShape SHAPER_1 = SHAPE_1;
	public static final VoxelShape SHAPER_2 = SHAPE_2;

	public NordicBoiledCremeTreatsBlock(Properties properties)
	{
		super(properties);
	}

    @Override
    protected NordicBoiledCremeTreatsBlock createCodecInstance(Properties properties) { return new NordicBoiledCremeTreatsBlock(properties); }

	@Override
	public PushReaction getPistonPushReaction(BlockState blockState)
	{
		return PushReaction.NORMAL;
	}

	@Override
	public IntegerProperty getStackSizeProperty()
	{
		return TREATS;
	}

	@Override
	public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext ctx)
	{
		var facing = HorizontalFacingBlockComponent.getFacing(blockState);
		var count = blockState.getValue(TREATS);
		VoxelShape shaper;

		if(count == 1)
			shaper = SHAPER_1;
		else if(count < 1)
			shaper = SHAPER_0;
		else
			shaper = SHAPER_2;

		return VoxelShapeHelper.rotateHorizontal(shaper, facing);
	}
}
