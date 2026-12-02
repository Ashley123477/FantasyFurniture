package xyz.apex.minecraft.fantasyfurniture.nordic.common.block;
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
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockType;

/** Original Nordic table footprints, retained alongside the connecting table. */
public class NordicLegacyTableBlock extends BaseBlockComponentHolder {
    public enum Size { SMALL, WIDE, LARGE }
    private static final VoxelShape SMALL = VoxelShapeHelper.combine(
					box(1D, 0D, 1D, 3D, 13D, 3D),
					box(1D, 0D, 13D, 3D, 13D, 15D),
					box(13D, 0D, 13D, 15D, 13D, 15D),
					box(13D, 0D, 1D, 15D, 13D, 3D),
					box(0D, 13D, 0D, 16D, 16D, 16D)
			);
    private static final VoxelShape WIDE = VoxelShapeHelper.combine(
					box(13D, 0D, 0D, 15D, 9D, 2D),
					box(13D, 7D, 1D, 15D, 13D, 3D),
					box(13D, 7D, 13D, 15D, 13D, 15D),
					box(-15D, 7D, 13D, -13D, 13D, 15D),
					box(-15D, 0D, 0D, -13D, 9D, 2D),
					box(-15D, 0D, 14D, -13D, 9D, 16D),
					box(13D, 0D, 14D, 15D, 9D, 16D),
					box(-16D, 13D, 0D, 16D, 16D, 16D),
					box(-15D, 7D, 1D, -13D, 13D, 3D)
			);
    private static final VoxelShape LARGE = VoxelShapeHelper.combine(
					box(12D, 0D, 2D, 14D, 13D, 4D),
					box(-14D, 0D, 2D, -12D, 13D, 4D),
					box(-14D, 0D, 28D, -12D, 13D, 30D),
					box(12D, 0D, 28D, 14D, 13D, 30D),
					box(-16D, 13D, 0D, 16D, 16D, 32D)
			);
    private static final MultiBlockType WIDE_PATTERN = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(BlockPos.ZERO, new BlockPos(-1,0,0)).build();
    private static final MultiBlockType LARGE_PATTERN = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(BlockPos.ZERO, new BlockPos(-1,0,0), new BlockPos(0,0,1), new BlockPos(-1,0,1)).build();
    private final Size size;
    public NordicLegacyTableBlock(Properties properties, Size size) { super(properties); this.size = size; }
    @Override protected NordicLegacyTableBlock createCodecInstance(Properties properties) { return new NordicLegacyTableBlock(properties, size); }
    @Override protected void registerComponents(BlockComponentRegistrar registrar) {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        // Components register during construction, before the instance fields initialize.
    }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        var shape = VoxelShapeHelper.rotateHorizontal(switch(size) { case SMALL -> SMALL; case WIDE -> WIDE; case LARGE -> LARGE; }, HorizontalFacingBlockComponent.getFacing(state));
        return xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentHolder.mapAsComponent(state, BlockComponentTypes.MULTI_BLOCK, component -> {
            var origin = MultiBlockComponent.rootPosition(component.getMultiBlockType(), pos, state);
            return shape.move(origin.getX()-pos.getX(), origin.getY()-pos.getY(), origin.getZ()-pos.getZ());
        }).orElse(shape);
    }
    public static final class Wide extends NordicLegacyTableBlock {
        public Wide(Properties properties) { super(properties, Size.WIDE); }
        @Override protected Wide createCodecInstance(Properties properties) { return new Wide(properties); }
        @Override protected void registerComponents(BlockComponentRegistrar registrar) { super.registerComponents(registrar); registrar.register(BlockComponentTypes.MULTI_BLOCK, c -> c.setMultiBlockType(WIDE_PATTERN)); }
    }
    public static final class Large extends NordicLegacyTableBlock {
        public Large(Properties properties) { super(properties, Size.LARGE); }
        @Override protected Large createCodecInstance(Properties properties) { return new Large(properties); }
        @Override protected void registerComponents(BlockComponentRegistrar registrar) { super.registerComponents(registrar); registrar.register(BlockComponentTypes.MULTI_BLOCK, c -> c.setMultiBlockType(LARGE_PATTERN)); }
    }
}
