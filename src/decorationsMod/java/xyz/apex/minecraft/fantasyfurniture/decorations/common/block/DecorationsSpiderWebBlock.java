package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

// Thin wall web that slows entities; NeoForge 21.1 shears only entities, so the block handles shears
// itself (destroys the web and drops it).
public class DecorationsSpiderWebBlock extends BaseBlockComponentHolder
{
    public DecorationsSpiderWebBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public DecorationsSpiderWebBlock createCodecInstance(Properties properties)
    {
        return new DecorationsSpiderWebBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return DecorationsShapes.shape(this, blockState, pos, DecorationsShapes.SPIDER_WEB_SHAPE);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState blockState, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit)
    {
        if(stack.is(Items.SHEARS))
        {
            if(!level.isClientSide)
            {
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                Block.popResource(level, pos, new ItemStack(this));
            }

            player.swing(hand);
            return ItemInteractionResult.sidedSuccess(true);
        }

        return super.useItemOn(stack, blockState, level, pos, player, hand, hit);
    }

    @Override
    public void entityInside(BlockState blockState, Level level, BlockPos pos, Entity entity)
    {
        entity.makeStuckInBlock(blockState, new Vec3(.25F, .05F, .25F));
    }
}