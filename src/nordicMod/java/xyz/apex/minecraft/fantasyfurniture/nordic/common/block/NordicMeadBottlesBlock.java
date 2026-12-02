package xyz.apex.minecraft.fantasyfurniture.nordic.common.block;

import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.common.block.StackedDecorationBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class NordicMeadBottlesBlock extends StackedDecorationBlock
{
	public static final VoxelShape SHAPE_0 = box(6.5D, 0D, 6.5D, 9.5D, 10.5D, 9.5D);
	public static final VoxelShape SHAPE_1 = VoxelShapeHelper.combine(
			box(9D, 0D, 9D, 12D, 10.5D, 12D),
			box(3.8065629880438667D, 0D, 3.958803906224312D, 7.806562988043867D, 10.5D, 7.958803906224312D)
	);
	public static final VoxelShape SHAPE_2 = VoxelShapeHelper.combine(
			box(7D, 0D, 10D, 10D, 10.5D, 13D),
			box(1.8065629880438667D, 0D, 4.958803906224312D, 5.806562988043867D, 10.5D, 8.958803906224311D),
			box(10.456562988043867D, 0D, 2.458803906224312D, 14.456562988043867D, 10.5D, 6.458803906224311D)
	);

	public static final IntegerProperty BOTTLES = IntegerProperty.create("bottles", 0, 2);
	public static final VoxelShape SHAPER_0 = SHAPE_0;
	public static final VoxelShape SHAPER_1 = SHAPE_1;
	public static final VoxelShape SHAPER_2 = SHAPE_2;

	public NordicMeadBottlesBlock(Properties properties)
	{
		super(properties);
	}

    @Override
    protected NordicMeadBottlesBlock createCodecInstance(Properties properties) { return new NordicMeadBottlesBlock(properties); }

	@Override
	public IntegerProperty getStackSizeProperty()
	{
		return BOTTLES;
	}

	@Override
	public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext ctx)
	{
		var facing = HorizontalFacingBlockComponent.getFacing(blockState);
		var count = blockState.getValue(BOTTLES);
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
