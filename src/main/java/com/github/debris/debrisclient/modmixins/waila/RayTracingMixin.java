package com.github.debris.debrisclient.modmixins.waila;

import com.github.debris.debrisclient.feat.FreeCam;
import mcp.mobius.waila.overlay.RayTracing;
import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = RayTracing.class, remap = false)
public class RayTracingMixin {
    @ModifyArg(
        method = "fire",
        at = @At(
            value = "INVOKE",
            target = "Lmcp/mobius/waila/overlay/RayTracing;rayTrace(Lnet/minecraft/entity/EntityLivingBase;DF)Lnet/minecraft/util/MovingObjectPosition;",
            remap = false
        ),
        index = 0,
        remap = false
    )
    private EntityLivingBase freeCamCompat(EntityLivingBase entity) {
        if (FreeCam.isActive()) return FreeCam.getFreeCamera();
        return entity;
    }
}
