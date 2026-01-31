package com.github.debris.debrisclient.util;

import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;

public class MathUtil {
    public static Vec3 position(Entity entity) {
        return Vec3.createVectorHelper(entity.posX, entity.posY, entity.posZ);
    }
}
