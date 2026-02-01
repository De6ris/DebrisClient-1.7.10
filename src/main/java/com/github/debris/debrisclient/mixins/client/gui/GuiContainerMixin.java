package com.github.debris.debrisclient.mixins.client.gui;

import com.github.debris.debrisclient.inventory.InventoryTweaks;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiContainer.class)
public abstract class GuiContainerMixin extends GuiScreen {
    @Shadow
    private Slot theSlot;

    @Inject(method = "mouseClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiScreen;mouseClicked(III)V", shift = At.Shift.AFTER), cancellable = true)
    private void preTricks(int par1, int par2, int button, CallbackInfo ci) {
        if (button == 0 && InventoryTweaks.shouldCancelLeftClick(this.theSlot)) {
            ci.cancel();
        }
        if (button == 1 && InventoryTweaks.shouldCancelRightClick(this.theSlot)) {
            ci.cancel();
        }
    }

    @Inject(method = "drawScreen", at = @At("RETURN"))
    private void onRender(int par1, int par2, float par3, CallbackInfo ci) {
        InventoryTweaks.onRender((GuiContainer) (Object) this, par1, par2, this.theSlot);
    }
}
