package com.kizio.itemdisplaycontrol.client.interaction;

import com.kizio.itemdisplaycontrol.common.config.ProtectionTarget;
import com.kizio.itemdisplaycontrol.common.interaction.ProtectionTargetResolver;
import com.kizio.itemdisplaycontrol.common.math.ProjectionMath;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public final class ClientPlacementHelper {

    private ClientPlacementHelper() {
    }

    public static BlockHitResult createPlacementHitResultFromBlockHit(BlockHitResult originalHitResult) {
        if (originalHitResult == null) {
            return null;
        }

        Direction clickedSide = originalHitResult.getDirection();
        BlockPos placementPos = originalHitResult.getBlockPos().relative(clickedSide);
        Direction placementSide = clickedSide.getOpposite();
        return new BlockHitResult(
                projectHitPosition(originalHitResult.getLocation(), placementPos, placementSide),
                placementSide,
                placementPos,
                false
        );
    }

    public static BlockHitResult createPlacementHitResultFromEntityHit(Entity entity, EntityHitResult hitResult) {
        if (!(entity instanceof ItemFrame itemFrame) || hitResult == null) {
            return null;
        }

        Direction frameFacing = itemFrame.getDirection();
        BlockPos targetPos = itemFrame.blockPosition();
        Direction placementSide = frameFacing.getOpposite();
        return new BlockHitResult(
                projectHitPosition(hitResult.getLocation(), targetPos, placementSide),
                placementSide,
                targetPos,
                false
        );
    }

    public static Vec3 projectHitPosition(Vec3 originalPos, BlockPos blockPos, Direction side) {
        double x = ProjectionMath.clampToBlock(originalPos.x, blockPos.getX());
        double y = ProjectionMath.clampToBlock(originalPos.y, blockPos.getY());
        double z = ProjectionMath.clampToBlock(originalPos.z, blockPos.getZ());

        return switch (side.getAxis()) {
            case X -> new Vec3(side == Direction.WEST ? blockPos.getX() : blockPos.getX() + 1.0D, y, z);
            case Y -> new Vec3(x, side == Direction.DOWN ? blockPos.getY() : blockPos.getY() + 1.0D, z);
            case Z -> new Vec3(x, y, side == Direction.NORTH ? blockPos.getZ() : blockPos.getZ() + 1.0D);
        };
    }

    public static ProtectionTarget resolveBlockTarget(Block block) {
        Identifier blockId = BuiltInRegistries.BLOCK.getKey(block);
        return ProtectionTargetResolver.resolveBlockTarget(blockId.getNamespace(), blockId.getPath());
    }

    public static ProtectionTarget resolveEntityTarget(Entity entity) {
        Identifier entityId = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
        return ProtectionTargetResolver.resolveEntityTarget(entityId.getNamespace(), entityId.getPath());
    }

    public static String resolveItemId(Item item) {
        return BuiltInRegistries.ITEM.getKey(item).toString();
    }
}
