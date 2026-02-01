package com.github.debris.debrisclient.mixins.client;

import com.github.debris.debrisclient.config.MainConfig;
import com.github.debris.debrisclient.inventory.section.SectionHandler;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Session;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityPlayerSP.class)
public abstract class ClientPlayerMixin extends AbstractClientPlayer {
    @Shadow
    public MovementInput movementInput;

    public ClientPlayerMixin(World p_i45074_1_, GameProfile p_i45074_2_) {
        super(p_i45074_1_, p_i45074_2_);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void onInit(Minecraft par1Minecraft, World par2World, Session par3Session, int par4, CallbackInfo ci) {
        SectionHandler.onClientPlayerInit(this.inventoryContainer);
    }

    @Inject(method = "onLivingUpdate", at = @At("TAIL"))
    private void inject(CallbackInfo ci) {
        if (this.capabilities.isFlying && MainConfig.FastFlying.isOn()) {
            if (this.movementInput.sneak) {
                this.motionY -= MainConfig.FlySpeedVertical.getDoubleValue();
            }
            if (this.movementInput.jump) {
                this.motionY += MainConfig.FlySpeedVertical.getDoubleValue();
            }
        }
    }
}
