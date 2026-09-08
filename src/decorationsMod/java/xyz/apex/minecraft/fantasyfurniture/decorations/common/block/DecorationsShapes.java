package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
import org.jetbrains.annotations.ApiStatus;

import static net.minecraft.world.level.block.Block.box;

// Model frame (FACING NORTH) shapes anchored at the block or multiblock root.
@ApiStatus.Internal
public interface DecorationsShapes
{
    VoxelShape BOWL_SHAPE = box(3.5D, 0D, 3.5D, 12.5D, 3.5D, 12.5D);

    VoxelShape COIN_STACK_SHAPE = VoxelShapeHelper.combine(
            box(5D, 0D, 3D, 8D, 3D, 6D),
            box(9D, 0D, 5D, 12D, 2D, 8D),
            box(12D, 0D, 7D, 14D, 4D, 9D),
            box(3D, 0D, 5D, 5D, 4D, 7D),
            box(4D, 0D, 9D, 7D, 7D, 12D),
            box(8.26536686473018D, 0D, 9.347759065022572D, 12.26536686473018D, 5D, 13.347759065022572D)
    );

    VoxelShape PAPER_STACK_SHAPE = box(2D, 0D, 1D, 14D, 5D, 15D);

    VoxelShape BOLTS_OF_CLOTH_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 2.5D, 15D, 5D, 7.5D),
            box(1D, 0D, 8.5D, 15D, 5D, 13.5D),
            box(1D, 5D, 5.5D, 15D, 10D, 10.5D)
    );

    VoxelShape BERRY_BASKET_SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 3.5D, 14D, 5D, 12.5D),
            box(1.5D, 5D, 3D, 14.5D, 6D, 13D),
            box(7D, 6D, 3.25D, 9D, 11.75D, 12.75D)
    );

    VoxelShape GRAVESTONE_SHAPE = VoxelShapeHelper.combine(
            box(1.5D, 0D, 6D, 14.5D, 2D, 10D),
            box(2D, 2D, 6.5D, 14D, 15D, 9.5D),
            box(4D, 15D, 6.5D, 12D, 16D, 9.5D)
    );

    VoxelShape HANGING_HERBS_SHAPE = VoxelShapeHelper.combine(
            box(2D, 14D, 12.5D, 3D, 16D, 13.5D),
            box(13D, 14D, 12.5D, 14D, 16D, 13.5D),
            box(1D, 12D, 12D, 15D, 14D, 14D),
            box(.5D, 1D, 10.5D, 15.5D, 12D, 15.5D)
    );

    VoxelShape BOOK_STACK_SHAPE_0 = box(4D, 0D, 3D, 11D, 3D, 13D);

    VoxelShape BOOK_STACK_SHAPE_1 = box(2.4000000000000004D, 0D, 2.25D, 12.75D, 6D, 14.3D);

    VoxelShape BOOK_STACK_SHAPE_2 = box(2D, 0D, 1.75D, 13D, 9D, 14.5D);

    VoxelShape TANKARDS_SHAPE_0 = box(5.995320150246556D, -5.6098489409350805E-8D, 5.9809408927783565D, 11.495320150246556D, 5.499999943901511D, 9.980940892778356D);

    VoxelShape TANKARDS_SHAPE_1 = VoxelShapeHelper.combine(
            box(8.386913458880244D, -2.6490953430879927E-8D, 7.543530193916975D, 14.486913458880244D, 5.499999973509047D, 12.843530193916976D),
            box(1.2869134588802438D, -2.6490953430879927E-8D, 3.943530193916976D, 7.386913458880244D, 5.499999973509047D, 9.243530193916975D)
    );

    VoxelShape MUFFINS_SHAPE_0 = box(5.5D, 0D, 5.5D, 10.5D, 5D, 10.5D);

    VoxelShape MUFFINS_SHAPE_1 = VoxelShapeHelper.combine(
            box(.75D, 0D, 3.75D, 7.5D, 5D, 10.25D),
            box(9.5D, 0D, 7.5D, 14.5D, 5D, 12.5D)
    );

    VoxelShape MUFFINS_SHAPE_2 = VoxelShapeHelper.combine(
            box(.75D, 0D, 5.75D, 7.5D, 5D, 12.25D),
            box(6.65D, 0D, .75D, 13.4D, 5D, 7.25D),
            box(9.5D, 0D, 9.5D, 14.5D, 5D, 14.5D)
    );

    VoxelShape STACKABLE_PUMPKINS_SHAPE_0 = box(4D, 0D, 4D, 12D, 7D, 12D);

    VoxelShape STACKABLE_PUMPKINS_SHAPE_1 = VoxelShapeHelper.combine(
            box(4D, 0D, 4D, 12D, 7D, 12D),
            box(3.25D, 7D, 3.25D, 12.75D, 12D, 12.75D)
    );

    VoxelShape STACKABLE_PUMPKINS_SHAPE_2 = VoxelShapeHelper.combine(
            box(4D, 0D, 4D, 12D, 7D, 12D),
            box(3.25D, 7D, 3.25D, 12.75D, 12D, 12.75D),
            box(5.5D, 12D, 5.5D, 10.5D, 16D, 10.5D)
    );

    VoxelShape SNOWBALLS_SHAPE_0 = box(5.5D, 0D, 5.5D, 10.5D, 5D, 10.5D);

    VoxelShape SNOWBALLS_SHAPE_1 = VoxelShapeHelper.combine(
            box(2.5D, 0D, 3.5D, 7.5D, 5D, 8.5D),
            box(8.5D, 0D, 7.5D, 13.5D, 5D, 12.5D)
    );

    VoxelShape SNOWBALLS_SHAPE_2 = VoxelShapeHelper.combine(
            box(1.5D, 0D, 4.5D, 6.5D, 5D, 9.5D),
            box(7.5D, 0D, 8.5D, 12.5D, 5D, 13.5D),
            box(8.5D, 0D, 1.5D, 13.5D, 5D, 6.5D)
    );

    VoxelShape SNOWBALLS_SHAPE_3 = VoxelShapeHelper.combine(
            box(1.5D, 0D, 4.5D, 6.5D, 5D, 9.5D),
            box(7.5D, 0D, 8.5D, 12.5D, 5D, 13.5D),
            box(8.5D, 0D, 1.5D, 13.5D, 5D, 6.5D),
            box(5.5D, 5D, 5.5D, 10.5D, 10D, 10.5D)
    );

    VoxelShape POTIONS_SHAPE_0 = box(6D, 0D, 6D, 10D, 10D, 10D);

    VoxelShape POTIONS_SHAPE_1 = VoxelShapeHelper.combine(
            box(10D, 0D, 7D, 14D, 10D, 11D),
            box(1.25D, 0D, 3.25D, 6.75D, 10D, 8.75D)
    );

    VoxelShape POTIONS_SHAPE_2 = VoxelShapeHelper.combine(
            box(10D, 0D, 10D, 14D, 10D, 14D),
            box(1.25D, 0D, 6.25D, 6.75D, 10D, 11.75D),
            box(6.25D, 0D, 1.25D, 11.75D, 10D, 6.75D)
    );

    VoxelShape TOMES_SHAPE_0 = box(2.5D, 1.5D, 4D, 15.5D, 5D, 14D);

    // The top tome box extends past the cell edge in Z;
    // the shape is rotated about the block center, so the extent stays under the model.
    VoxelShape TOMES_SHAPE_1 = VoxelShapeHelper.combine(
            box(2.5D, 1.5D, 4D, 15.5D, 5D, 14D),
            box(3D, 7.5D, -0.5D, 12D, 11D, 12.5D)
    );

    VoxelShape PRESENTS_SHAPE_0 = VoxelShapeHelper.combine(
            box(5D, 0D, 5D, 11D, 5D, 11D),
            box(4.5D, 5D, 4.5D, 11.5D, 7D, 11.5D)
    );

    VoxelShape PRESENTS_SHAPE_1 = VoxelShapeHelper.combine(
            box(1D, 0D, 9.5D, 7D, 5D, 15.5D),
            box(0.5D, 5D, 9D, 7.5D, 7D, 16D),
            box(1.5576035123371383D, 4D, -0.04642728548911618D, 16.30760351233714D, 6D, 11.453572714510884D),
            box(2.3076035123371383D, 0D, 0.4535727145108839D, 15.807603512337138D, 4D, 10.703572714510884D)
    );

    VoxelShape FAIRY_LIGHTS_SHAPE = VoxelShapeHelper.combine(
            box(2D, 10D, 14D, 14D, 16D, 16D),
            box(5D, 8D, 14D, 11D, 10D, 16D)
    );

    VoxelShape MUSHROOMS_RED_SHAPE_0 = box(5D, 0D, 5D, 11D, 7D, 11D);

    VoxelShape MUSHROOMS_RED_SHAPE_1 = VoxelShapeHelper.combine(
            box(9D, 0D, 7D, 15D, 7D, 13D),
            box(2D, 0D, 3D, 6D, 5D, 7D)
    );

    VoxelShape MUSHROOMS_RED_SHAPE_2 = VoxelShapeHelper.combine(
            box(9D, 0D, 9D, 15D, 7D, 15D),
            box(2D, 0D, 5D, 6D, 5D, 9D),
            box(8D, 0D, 2D, 11D, 3D, 5D)
    );

    VoxelShape MUSHROOMS_BROWN_SHAPE_0 = VoxelShapeHelper.combine(
            box(7D, 0D, 7D, 9D, 1D, 9D),
            box(6D, 1D, 6D, 10D, 3D, 10D)
    );

    VoxelShape MUSHROOMS_BROWN_SHAPE_1 = VoxelShapeHelper.combine(
            box(10D, 0D, 5D, 12D, 1D, 7D),
            box(9D, 1D, 4D, 13D, 3D, 8D),
            box(3D, 2D, 9D, 7D, 4D, 13D),
            box(4D, 0D, 10D, 6D, 2D, 12D)
    );

    VoxelShape MUSHROOMS_BROWN_SHAPE_2 = VoxelShapeHelper.combine(
            box(9D, 0D, 3D, 11D, 1D, 5D),
            box(8D, 1D, 2D, 12D, 3D, 6D),
            box(2D, 2D, 7D, 6D, 4D, 11D),
            box(3D, 0D, 8D, 5D, 2D, 10D),
            box(11D, 0D, 11D, 13D, 4D, 13D),
            box(9D, 4D, 9D, 15D, 6D, 15D)
    );

    VoxelShape COOKIE_JAR_SHAPE = VoxelShapeHelper.combine(
            box(4D, 0D, 4D, 12D, 9D, 12D),
            box(5D, 9D, 5D, 11D, 10D, 11D),
            box(4.5D, 10D, 4.5D, 11.5D, 12D, 11.5D)
    );

    VoxelShape STOCKING_SHAPE = VoxelShapeHelper.combine(
            box(4D, 12D, 13D, 12D, 15D, 16D),
            box(5D, 1D, 13.5D, 11D, 12D, 15.5D),
            box(11D, 1D, 13.5D, 14D, 6D, 15.5D)
    );

    VoxelShape BREWING_CAULDRON_SHAPE = VoxelShapeHelper.combine(
            box(3D, 0D, 3D, 5D, 2D, 5D),
            box(3D, 0D, 11D, 5D, 2D, 13D),
            box(11D, 0D, 11D, 13D, 2D, 13D),
            box(11D, 0D, 3D, 13D, 2D, 5D),
            box(2D, 2D, 2D, 14D, 9D, 14D),
            box(1D, 9D, 1D, 15D, 11D, 15D)
    );

    VoxelShape SPIDER_WEB_SHAPE = box(0D, 0D, 14D, 16D, 16D, 16D);

    // Two-wide web shape: extension block in the negative X half (the multiblock's (-1, 0, 0) member).
    VoxelShape SPIDER_WEB_WIDE_SHAPE = box(-16D, 0D, 14D, 16D, 16D, 16D);

    static VoxelShape shape(BlockComponentHolder holder, BlockState blockState, BlockPos pos, VoxelShape fullShape)
    {
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);
        var shape = VoxelShapeHelper.rotateHorizontal(fullShape, facing);

        return BlockComponentHolder.mapAsComponent(blockState, BlockComponentTypes.MULTI_BLOCK, component -> {
            var root = MultiBlockComponent.rootPosition(component.getMultiBlockType(), pos, blockState);
            if(root.equals(pos))
                return shape;

            return shape.move(
                    root.getX() - pos.getX(),
                    root.getY() - pos.getY(),
                    root.getZ() - pos.getZ()
            );
        }).orElse(shape);
    }
}