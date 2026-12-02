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

public final class NordicSweetRollsBlock extends StackedDecorationBlock
{
	public static final VoxelShape SHAPE_0 = box(6D, 0D, 6D, 10D, 4D, 10D);

	public static final VoxelShape SHAPE_1 = VoxelShapeHelper.combine(
			box(9.75D, 0D, 7D, 14D, 4D, 11D),
			box(1.9071067811865463D, 1.0217939117040942e-7D, 4.492893218813454D, 7.507106781186546D, 4.000000102179391D, 10.092893218813455D)
	);

	public static final VoxelShape SHAPE_2 = VoxelShapeHelper.combine(
			box(10D, 0D, 9D, 14D, 4D, 13D),
			box(1.8071067811865476D, 1.0217939117040942e-7D, 6.3928932188134535D, 7.607106781186548D, 4.000000102179391D, 12.192893218813454D),
			box(7.3D, 0D, 1.2999999999999998D, 12.7D, 4D, 6.699999999999999D)
	);

	public static final IntegerProperty ROLLS = IntegerProperty.create("rolls", 0, 2);
	public static final VoxelShape SHAPER_0 = SHAPE_0;
	public static final VoxelShape SHAPER_1 = SHAPE_1;
	public static final VoxelShape SHAPER_2 = SHAPE_2;

	public NordicSweetRollsBlock(Properties properties)
	{
		super(properties);
	}

    @Override
    protected NordicSweetRollsBlock createCodecInstance(Properties properties) { return new NordicSweetRollsBlock(properties); }

	@Override
	public PushReaction getPistonPushReaction(BlockState blockState)
	{
		return PushReaction.NORMAL;
	}

	@Override
	public IntegerProperty getStackSizeProperty()
	{
		return ROLLS;
	}

	@Override
	public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext ctx)
	{
		var facing = HorizontalFacingBlockComponent.getFacing(blockState);
		var count = blockState.getValue(ROLLS);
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
