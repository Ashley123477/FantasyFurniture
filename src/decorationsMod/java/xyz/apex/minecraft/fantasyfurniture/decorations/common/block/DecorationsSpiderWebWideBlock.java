package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;

// Two-wide web (root plus one extension block). NeoForge 21.1 shears only entities, so the block
// handles shears itself: the whole web is destroyed and dropped.
public final class DecorationsSpiderWebWideBlock extends DecorationsSpiderWebBlock
{
    public DecorationsSpiderWebWideBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public DecorationsSpiderWebWideBlock createCodecInstance(Properties properties)
    {
        return new DecorationsSpiderWebWideBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        super.registerComponents(registrar);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(DecorationsFurnitureSet.MB_2WIDE));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return DecorationsShapes.shape(this, blockState, pos, DecorationsShapes.SPIDER_WEB_WIDE_SHAPE);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState blockState, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit)
    {
        if(stack.is(Items.SHEARS))
        {
            if(!level.isClientSide)
            {
                MultiBlockComponent.destroy(level, pos, level.getBlockState(pos), player);
            }

            player.swing(hand);
            return ItemInteractionResult.sidedSuccess(true);
        }

        return super.useItemOn(stack, blockState, level, pos, player, hand, hit);
    }
}