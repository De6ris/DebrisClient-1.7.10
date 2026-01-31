package com.github.debris.debrisclient.feat;

import com.github.debris.debrisclient.util.MathUtil;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;

public class PlayerRotation {
    public static void lookAtEntity(EntityPlayerSP player, Entity entity) {
        lookAtDirection(player, getDirection(player, entity));
    }

    public static void lookAtDirection(EntityPlayerSP player, Vec3 directionVec) {
        double dx = directionVec.xCoord;
        double dy = directionVec.yCoord;
        double dz = directionVec.zCoord;
        double dh = Math.sqrt(dx * dx + dz * dz);
        float yaw = (float) Math.toDegrees(Math.atan2(dz, dx)) - 90;
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, dh));
        lookAtAngles(player, yaw, pitch);
    }

    public static void lookAtAngles(EntityPlayerSP player, float yaw, float pitch) {
        player.setLocationAndAngles(
            player.posX,
            player.posY - player.yOffset,//to counteract
            player.posZ,
            yaw + 180,
            -pitch
        );
    }

    private static Vec3 getDirection(Entity from, Entity to) {
        return MathUtil.position(to).subtract(MathUtil.position(from));
    }
}
