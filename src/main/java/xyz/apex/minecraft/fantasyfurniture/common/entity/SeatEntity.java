package xyz.apex.minecraft.fantasyfurniture.common.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.animal.Panda;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.DismountHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.EntityHelper;
import xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;

import java.util.Optional;

public final class SeatEntity extends Entity
{
    private static final EntityDataAccessor<Optional<BlockPos>> DATA_POS = SynchedEntityData.defineId(SeatEntity.class, EntityDataSerializers.OPTIONAL_BLOCK_POS);

    public SeatEntity(EntityType<?> entityType, Level level)
    {
        super(entityType, level);

        blocksBuilding = false;
        noPhysics = true;
    }

    public void setSittingPos(@Nullable BlockPos pos)
    {
        entityData.set(DATA_POS, Optional.ofNullable(pos));
    }

    public Optional<BlockPos> getSittingPos()
    {
        return entityData.get(DATA_POS).or(() -> Optional.of(blockPosition()));
    }

    public Optional<BlockState> getSittingBlockState()
    {
        return getSittingPos().map(level()::getBlockState);
    }

    public Optional<SeatComponent> getSittingBlockComponent()
    {
        // the block can change under a seat (broken, pushed, replaced) before the seat's next tick removes it;
        // rider positioning still runs in that window, so never assume the block is still a seat
        return getSittingBlockState()
                .map(BlockState::getBlock)
                .filter(BlockComponentHolder.class::isInstance)
                .map(BlockComponentHolder.class::cast)
                .map(componentHolder -> componentHolder.getComponent(SeatComponent.COMPONENT_TYPE));
    }

    @Override
    public void tick()
    {
        super.tick();

        if(level().isClientSide)
            return;

        if(getPassengers().isEmpty() || !getSittingBlockState().map(SeatEntity::isSittable).orElse(false))
        {
            // let riders off while this seat still exists, so they use getDismountLocationForPassenger;
            // a removed vehicle drops its riders at their current (seated, partly in-floor) height
            var riders = getPassengers();
            ejectPassengers();
            discard();
            resyncPlayers(riders);
            return;
        }

        for(var passenger : getPassengers())
        {
            if(!canSit(passenger))
            {
                passenger.unRide();
                resyncPlayers(java.util.List.of(passenger));
            }
        }
    }

    /**
     * A player's client places itself when it stops riding. When the server ends the ride (seat broken or removed),
     * the client only learns that the seat is gone and would leave the player at the seated height, partly inside
     * the floor, so send it the dismount position the server picked. Call after the seat has been removed.
     */
    private static void resyncPlayers(java.util.List<Entity> riders)
    {
        for(var rider : riders)
        {
            if(rider instanceof net.minecraft.server.level.ServerPlayer player && !player.isRemoved())
                player.connection.teleport(player.getX(), player.getY(), player.getZ(), player.getYRot(), player.getXRot());
        }
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compound)
    {
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compound)
    {
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder)
    {
        builder.define(DATA_POS, Optional.empty());
    }

    @Override
    protected boolean canAddPassenger(Entity passenger)
    {
        return super.canAddPassenger(passenger) && canSit(passenger);
    }

    @Override
    protected void addPassenger(Entity passenger)
    {
        super.addPassenger(passenger);
        onStartSitting(passenger);
    }

    @Override
    protected void removePassenger(Entity passenger)
    {
        onStopSitting(passenger);
        super.removePassenger(passenger);
    }

    @Override
    public Vec3 getDismountLocationForPassenger(LivingEntity passenger)
    {
        var pos = getSittingPos().orElseGet(this::blockPosition);
        var facing = passenger.getDirection();
        Direction[] directions = { facing, facing.getClockWise(), facing.getCounterClockWise(), facing.getOpposite() };

        // prefer standing up beside the seat, in the direction the rider is looking
        for(var direction : directions)
        {
            var target = pos.relative(direction);

            for(var dy : new int[] { 0, -1, 1 })
            {
                var standPos = target.above(dy);
                var floor = level().getBlockFloorHeight(standPos);

                if(!DismountHelper.isBlockFloorValid(floor))
                    continue;

                var location = Vec3.upFromBottomCenterOf(standPos, floor);

                for(var pose : passenger.getDismountPoses())
                {
                    if(DismountHelper.canDismountTo(level(), passenger, passenger.getLocalBoundsForPose(pose).move(location)))
                    {
                        passenger.setPose(pose);
                        return location;
                    }
                }
            }
        }

        // nowhere free beside it: stand on top of the seat block
        var shape = level().getBlockState(pos).getCollisionShape(level(), pos);
        var top = shape.isEmpty() ? 0D : shape.max(Direction.Axis.Y);
        var location = new Vec3(pos.getX() + .5D, pos.getY() + top, pos.getZ() + .5D);

        if(DismountHelper.canDismountTo(level(), passenger, passenger.getLocalBoundsForPose(Pose.STANDING).move(location)))
            return location;

        return super.getDismountLocationForPassenger(passenger);
    }

    @Override
    public PushReaction getPistonPushReaction()
    {
        return PushReaction.DESTROY;
    }

    @Override
    public boolean isIgnoringBlockTriggers()
    {
        return false;
    }

    @Override
    protected Vec3 getPassengerAttachmentPoint(Entity entity, EntityDimensions entityDimensions, float f)
    {
        var defaultOffset = entityDimensions.height() + (entity instanceof LivingEntity living && living.isBaby() ? -.19F : -.15625F) * f;
        var actualOffset = getSittingBlockComponent().map(component -> component.getSittingOffset(entity, entityDimensions, f, defaultOffset)).orElse(defaultOffset);
        return new Vec3(0D, actualOffset, 0D);
    }

    public static boolean canSit(EntityType<?> entityType)
    {
        return !entityType.is(FantasyFurniture.SEAT_BLACKLIST);
    }

    public static boolean canSit(Entity entity)
    {
        if(entity.isRemoved() || !entity.getType().isEnabled(entity.level().enabledFeatures()) || entity.isSpectator())
            return false;
        if(EntityHelper.isFakePlayer(entity))
            return false;

        return canSit(entity.getType());
    }

    public static boolean isSittable(BlockState blockState)
    {
        return blockState.getBlock() instanceof BlockComponentHolder componentHolder && componentHolder.hasComponent(SeatComponent.COMPONENT_TYPE);
    }

    public static InteractionResult tryStandUp(Level level, Entity entity)
    {
        if(entity instanceof Player)
            return InteractionResult.PASS;

        var seat = findAssociatedSeat(level, entity);

        if(seat != null)
        {
            entity.unRide();
            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        return InteractionResult.PASS;
    }

    @Nullable
    public static SeatEntity findAssociatedSeat(Level level, Entity entity)
    {
        return entity.getVehicle() instanceof SeatEntity seat ? seat : null;
    }

    public static boolean isOccupied(Level level, BlockPos pos)
    {
        return !level.getEntities(FantasyFurniture.SEAT_ENTITY, new AABB(pos),
                seat -> !seat.isRemoved() && !seat.getPassengers().isEmpty()
                        && seat.getSittingPos().filter(pos::equals).isPresent()).isEmpty();
    }

    private static void onStartSitting(Entity entity)
    {
        if(entity instanceof Camel camel)
        {
            camel.standUpInstantly();
            camel.sitDown();
        }
        else if(entity instanceof AbstractHorse horse)
            horse.setStanding(false);
        else if(entity instanceof Panda panda)
            panda.sit(true);
        else if(entity instanceof Fox fox)
            fox.setSitting(true);
        else if(entity instanceof TamableAnimal tamable)
            tamable.setInSittingPose(true);
    }

    private static void onStopSitting(Entity entity)
    {
        if(entity instanceof Camel camel)
            camel.standUp();
        else if(entity instanceof AbstractHorse horse)
            horse.setStanding(true);
        else if(entity instanceof Panda panda)
            panda.sit(false);
        else if(entity instanceof Fox fox)
            fox.setSitting(false);
        else if(entity instanceof TamableAnimal tamable)
            tamable.setInSittingPose(false);
    }
}
