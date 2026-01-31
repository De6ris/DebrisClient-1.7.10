package com.github.debris.debrisclient.modmixins.xaerominimap;

import com.github.debris.debrisclient.feat.FreeCam;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xaero.common.minimap.waypoints.render.WaypointsIngameRenderer;

@Mixin(value = WaypointsIngameRenderer.class, remap = false)
public class WaypointsIngameRendererMixin {
    @WrapOperation(
        method = "render",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/Minecraft;renderViewEntity:Lnet/minecraft/entity/EntityLivingBase;",
            remap = true
        ),
        remap = false
    )
    private EntityLivingBase freeCamCompat(Minecraft instance, Operation<EntityLivingBase> original) {
        if (FreeCam.isActive()) return FreeCam.getFreeCamera();
        return original.call(instance);
    }
}
