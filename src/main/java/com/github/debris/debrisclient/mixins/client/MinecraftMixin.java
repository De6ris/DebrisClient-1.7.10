package com.github.debris.debrisclient.mixins.client;

import com.github.debris.debrisclient.config.InventoryConfig;
import com.github.debris.debrisclient.feat.FastClicker;
import com.github.debris.debrisclient.feat.IMBlocker;
import com.github.debris.debrisclient.feat.ItemSwitch;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Shadow
    public PlayerControllerMP playerController;

    @Inject(method = "func_147116_af", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/PlayerControllerMP;attackEntity(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/entity/Entity;)V"))
    private void switchWeapon(CallbackInfo ci) {
        if (!InventoryConfig.WeaponSwitch.getBooleanValue() || this.playerController.isInCreativeMode()) return;
        ItemSwitch.run(ItemSwitch.Type.WEAPON);
    }

    @Inject(method = "func_147116_af", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/PlayerControllerMP;clickBlock(IIII)V"))
    private void switchTool(CallbackInfo ci) {
        if (!InventoryConfig.ToolSwitch.getBooleanValue() || this.playerController.isInCreativeMode()) return;
        ItemSwitch.run(ItemSwitch.Type.TOOL);
    }

    @Inject(method = "displayGuiScreen", at = @At(value = "RETURN", ordinal = 1))
    private void onNewScreen(GuiScreen guiScreenIn, CallbackInfo ci) {
        IMBlocker.onNewScreen(guiScreenIn);
    }

    @Inject(method = "runTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;func_147116_af()V"))
    private void fastLeftClick(CallbackInfo ci) {
        FastClicker.onAttack(Minecraft.getMinecraft());
    }

    @Inject(method = "runTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;func_147121_ag()V"))
    private void fastRightClick(CallbackInfo ci) {
        FastClicker.onUse(Minecraft.getMinecraft());
    }
}
