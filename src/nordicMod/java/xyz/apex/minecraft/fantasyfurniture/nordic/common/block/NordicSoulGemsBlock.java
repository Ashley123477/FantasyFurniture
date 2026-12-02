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
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Consumer;

public final class NordicSoulGemsBlock extends BaseBlockComponentHolder
{
	public static final VoxelShape SHAPE = box(2.75D, 0D, 3D, 14D, 6.5D, 13D);
	public static final VoxelShape SHAPER = SHAPE;

	public NordicSoulGemsBlock(Properties properties)
	{
		super(properties);
	}

    @Override
    protected NordicSoulGemsBlock createCodecInstance(Properties properties) { return new NordicSoulGemsBlock(properties); }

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
		return VoxelShapeHelper.rotateHorizontal(SHAPER, facing);
	}
}
