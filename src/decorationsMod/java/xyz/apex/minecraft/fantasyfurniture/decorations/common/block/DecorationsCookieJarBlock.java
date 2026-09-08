package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

public final class DecorationsCookieJarBlock extends BaseBlockComponentHolder
{
    public static final EnumProperty<FillStage> FILL_STAGE = EnumProperty.create("fill_stage", FillStage.class);

    public DecorationsCookieJarBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public DecorationsCookieJarBlock createCodecInstance(Properties properties)
    {
        return new DecorationsCookieJarBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        super.createBlockStateDefinition(builder);
        builder.add(FILL_STAGE);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return DecorationsShapes.shape(this, blockState, pos, DecorationsShapes.COOKIE_JAR_SHAPE);
    }

    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return DecorationsFurnitureSet.COOKIE_JAR_BLOCK_ENTITY.value();
    }

    public enum FillStage implements StringRepresentable
    {
        EMPTY,
        HALF,
        FULL;

        @Override
        public String getSerializedName()
        {
            // Keep serialized stage names lowercase.
            return name().toLowerCase();
        }
    }
}