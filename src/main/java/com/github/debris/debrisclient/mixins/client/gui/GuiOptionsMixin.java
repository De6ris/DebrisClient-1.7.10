package com.github.debris.debrisclient.mixins.client.gui;

import com.github.debris.debrisclient.config.MainConfig;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiOptions.class)
public abstract class GuiOptionsMixin extends GuiScreen {
    @Inject(method = "initGui", at = @At("RETURN"))
    private void hideButtons(CallbackInfo ci) {
        if (MainConfig.HideSpecificButtons.getBooleanValue()) {
            for (GuiButton guiButton : this.buttonList) {
                int id = guiButton.id;
                if (id == 107 || id == 8675309) {
                    guiButton.visible = false;
                }
            }
        }
    }
}
