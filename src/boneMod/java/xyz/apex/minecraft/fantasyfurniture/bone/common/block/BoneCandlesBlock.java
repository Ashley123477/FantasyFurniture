package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;

// A four-candle plate: a lit candle spawns flame and smoke particles at the four candle positions
// and plays the ambient candle sound; lit by an on-fire projectile, extinguished with an empty hand.
public final class BoneCandlesBlock extends BaseBlockComponentHolder
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(5D, 0D, 4D, 8D, 3D, 7D),
            box(9D, 0D, 5D, 12D, 6D, 8D),
            box(8D, 0D, 10D, 11D, 8D, 13D),
            box(4D, 0D, 9D, 7D, 5D, 12D)
    );
    public BoneCandlesBlock(Properties properties)
    {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(BlockStateProperties.LIT, false));
    }

    @Override
    protected BoneCandlesBlock createCodecInstance(Properties properties)
    {
        return new BoneCandlesBlock(properties);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        super.createBlockStateDefinition(builder);
        builder.add(BlockStateProperties.LIT);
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
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);
        return VoxelShapeHelper.rotateHorizontal(BoneCandlesBlock.SHAPE, facing);
    }

    @Override
    protected void onProjectileHit(Level level, BlockState blockState, BlockHitResult hitResult, Projectile projectile)
    {
        super.onProjectileHit(level, blockState, hitResult, projectile);

        if(!level.isClientSide && projectile.isOnFire() && canBeLit(blockState))
            level.setBlock(hitResult.getBlockPos(), blockState.setValue(BlockStateProperties.LIT, true), 11);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos pos, RandomSource random)
    {
        super.animateTick(blockState, level, pos, random);

        if(!isWaterLogged(blockState) && isLit(blockState))
            spawnLightParticles(blockState, level, pos, random);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos pos, Player player, BlockHitResult hit)
    {
        if(player.getAbilities().mayBuild && player.getMainHandItem().isEmpty() && isLit(blockState))
        {
            extinguish(player, blockState, level, pos);
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        return InteractionResult.PASS;
    }

    @Override
    protected net.minecraft.world.ItemInteractionResult useItemOn(net.minecraft.world.item.ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, net.minecraft.world.InteractionHand hand, BlockHitResult hit)
    {
        boolean flint = stack.is(net.minecraft.world.item.Items.FLINT_AND_STEEL);
        if ((flint || stack.is(net.minecraft.world.item.Items.FIRE_CHARGE)) && canBeLit(state))
        {
            if (!level.isClientSide)
            {
                level.setBlock(pos, state.setValue(BlockStateProperties.LIT, true), 11);
                level.playSound(null, pos, flint ? SoundEvents.FLINTANDSTEEL_USE : SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 1F, 1F);
                if (!player.getAbilities().instabuild)
                {
                    if (flint) stack.hurtAndBreak(1, player, net.minecraft.world.entity.LivingEntity.getSlotForHand(hand));
                    else stack.shrink(1);
                }
            }
            return net.minecraft.world.ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    private boolean canBeLit(BlockState blockState)
    {
        if(isWaterLogged(blockState))
            return false;

        return !isLit(blockState);
    }

    private boolean isWaterLogged(BlockState blockState)
    {
        return blockState.getValue(BlockStateProperties.WATERLOGGED);
    }

    private boolean isLit(BlockState blockState)
    {
        return blockState.getValue(BlockStateProperties.LIT);
    }

    private void extinguish(Player player, BlockState blockState, Level level, BlockPos pos)
    {
        level.setBlock(pos, blockState.setValue(BlockStateProperties.LIT, false), 11);
        onExtinguishParticle(level, pos, blockState);
        level.playSound(null, pos, SoundEvents.CANDLE_EXTINGUISH, SoundSource.BLOCKS, 1F, 1F);
    }

    private void spawnLightParticles(BlockState blockState, Level level, BlockPos pos, RandomSource random)
    {
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);

        var x = pos.getX();
        var y = pos.getY();
        var z = pos.getZ();

        var smokeChance = random.nextFloat();

        if(facing == Direction.NORTH)
        {
            onLightParticle(level, x + .4D, y + .313D, z + .35D, smokeChance, random);
            onLightParticle(level, x + .65D, y + .5D, z + .4D, smokeChance, random);
            onLightParticle(level, x + .375D, y + .45D, z + .65D, smokeChance, random);
            onLightParticle(level, x + .6D, y + .65D, z + .725D, smokeChance, random);
        }
        else if(facing == Direction.EAST)
        {
            onLightParticle(level, x + .65D, y + .313D, z + .4D, smokeChance, random);
            onLightParticle(level, x + .6D, y + .5D, z + .65D, smokeChance, random);
            onLightParticle(level, x + .35D, y + .45D, z + .35D, smokeChance, random);
            onLightParticle(level, x + .3D, y + .65D, z + .6D, smokeChance, random);
        }
        else if(facing == Direction.SOUTH)
        {
            onLightParticle(level, x + .6D, y + .313D, z + .65D, smokeChance, random);
            onLightParticle(level, x + .35D, y + .5D, z + .6D, smokeChance, random);
            onLightParticle(level, x + .4D, y + .65D, z + .3D, smokeChance, random);
            onLightParticle(level, x + .65D, y + .45D, z + .3D, smokeChance, random);
        }
        else
        {
            onLightParticle(level, x + .35D, y + .313D, z + .6D, smokeChance, random);
            onLightParticle(level, x + .4D, y + .5D, z + .35D, smokeChance, random);
            onLightParticle(level, x + .7D, y + .65D, z + .4D, smokeChance, random);
            onLightParticle(level, x + .65D, y + .45D, z + .65D, smokeChance, random);
        }

        if(smokeChance < .17F)
            level.playLocalSound(x, y, z, SoundEvents.CANDLE_AMBIENT, SoundSource.BLOCKS, 1F + random.nextFloat(), random.nextFloat() * .7F + .3F, false);
    }

    private void onLightParticle(Level level, double x, double y, double z, float chance, RandomSource random)
    {
        level.addParticle(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.SMALL_SOUL_FLAME.value(), x, y, z, 0D, 0D, 0D);

        if(chance < .3F)
            level.addParticle(ParticleTypes.SMOKE, x, y, z, 0D, 0D, 0D);
    }

    private void onExtinguishParticle(Level level, BlockPos pos, BlockState blockState)
    {
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);

        var x = pos.getX();
        var y = pos.getY();
        var z = pos.getZ();

        if(facing == Direction.NORTH)
        {
            level.addParticle(ParticleTypes.SMOKE, x + .4D, y + .313D, z + .35D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .65D, y + .5D, z + .4D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .375D, y + .45D, z + .65D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .6D, y + .65D, z + .725D, 0D, 0D, 0D);
        }
        else if(facing == Direction.EAST)
        {
            level.addParticle(ParticleTypes.SMOKE, x + .65D, y + .313D, z + .4D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .6D, y + .5D, z + .65D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .35D, y + .45D, z + .35D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .3D, y + .65D, z + .6D, 0D, 0D, 0D);
        }
        else if(facing == Direction.SOUTH)
        {
            level.addParticle(ParticleTypes.SMOKE, x + .6D, y + .313D, z + .65D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .35D, y + .5D, z + .6D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .4D, y + .65D, z + .3D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .65D, y + .45D, z + .3D, 0D, 0D, 0D);
        }
        else
        {
            level.addParticle(ParticleTypes.SMOKE, x + .35D, y + .313D, z + .6D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .4D, y + .5D, z + .35D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .7D, y + .65D, z + .4D, 0D, 0D, 0D);
            level.addParticle(ParticleTypes.SMOKE, x + .65D, y + .45D, z + .65D, 0D, 0D, 0D);
        }
    }
}
