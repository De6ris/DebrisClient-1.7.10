package com.github.debris.debrisclient.mixins.client.render;

import com.github.debris.debrisclient.config.MainConfig;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RenderManager.class)
public class RenderManagerMixin {
    @Inject(method = "renderEntityStatic", at = @At("HEAD"), cancellable = true)
    private void inject_1(Entity p_147936_1_, float p_147936_2_, boolean p_147936_3_, CallbackInfoReturnable<Boolean> cir) {
        if (MainConfig.CullEntityRender.isOn()) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "renderEntityWithPosYaw", at = @At("HEAD"), cancellable = true)
    private void inject_2(Entity p_147940_1_, double p_147940_2_, double p_147940_4_, double p_147940_6_, float p_147940_8_, float p_147940_9_, CallbackInfoReturnable<Boolean> cir) {
        if (MainConfig.CullEntityRender.isOn()) {
            cir.setReturnValue(true);
        }
    }
}
