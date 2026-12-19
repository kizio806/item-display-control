package com.kizio.itemdisplaycontrol.neoforge;

import com.kizio.itemdisplaycontrol.client.interaction.ClientPlacementHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ClientPlacementHelperTest {

    @Test
    void shouldProjectAdjacentBlockHitResultOnClickedFace() {
        BlockPos hitBlock = new BlockPos(10, 64, -5);
        BlockHitResult original = new BlockHitResult(new Vec3(10.5D, 64.5D, -4.0D), Direction.SOUTH, hitBlock, false);

        BlockHitResult projected = ClientPlacementHelper.createPlacementHitResultFromBlockHit(original);

        assertNotNull(projected);
        assertEquals(new BlockPos(10, 64, -4), projected.getBlockPos());
        assertEquals(Direction.NORTH, projected.getDirection());
        assertEquals(-4.0D, projected.getLocation().z, 1.0e-6);
    }

    @Test
    void shouldReturnNullWhenBlockOrEntityHitResultIsNull() {
        assertNull(ClientPlacementHelper.createPlacementHitResultFromBlockHit(null));
        assertNull(ClientPlacementHelper.createPlacementHitResultFromEntityHit(null, null));
    }
}
