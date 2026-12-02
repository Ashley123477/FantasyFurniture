package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.common.block.StackedDecorationBlock;

import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Consumer;

public final class DunmerPotteryBlock extends BaseBlockComponentHolder
{
	public static final VoxelShape SHAPE_0 = VoxelShapeHelper.combine(
			box(2, 0, 2, 7, 3, 7),
			box(3.5, 3, 3.5, 5.5, 4, 5.5),
			box(3, 4, 3, 6, 5, 6),
			box(7, 0, 6, 15, 6, 14),
			box(9.5, 6, 8.5, 12.5, 8, 11.5),
			box(9, 8, 8, 13, 9, 12)
	);

	public static final VoxelShape SHAPE_1 = VoxelShapeHelper.combine(
			box(5.5, 0, 1.5, 9.5, 3, 5.75),
			box(6.75, 3, 2.75, 8.25, 4, 4.25),
			box(6.15, 4, 2.15, 8.85, 5, 4.85),
			box(3.1500000000000004, 7, 7.450000000000001, 5.85, 8, 10.15),
			box(2.55, 0, 7.1, 6.549999999999999, 5, 11.1),
			box(3.75, 5, 8.05, 5.25, 7, 9.55),
			box(9.5, 5, 8.5, 12.5, 6, 11.5),
			box(10, 4, 9, 12, 5, 11),
			box(8, 0, 7, 14, 4, 13)
	);

	public static final VoxelShape SHAPER_0 = SHAPE_0;
	public static final VoxelShape SHAPER_1 = SHAPE_1;

	public DunmerPotteryBlock(Properties properties)
	{
		super(properties);
	}

    @Override
    protected DunmerPotteryBlock createCodecInstance(Properties properties) { return new DunmerPotteryBlock(properties); }

	@Override
	public PushReaction getPistonPushReaction(BlockState blockState)
	{
		return PushReaction.NORMAL;
	}

	@Override
	protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
    }

	@Override
	public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext ctx)
	{
		var facing = HorizontalFacingBlockComponent.getFacing(blockState);
		return VoxelShapeHelper.rotateHorizontal(this == DunmerFurnitureSet.POTTERY_0.value() ? SHAPER_0 : SHAPER_1, facing);
	}
}
