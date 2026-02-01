package com.github.debris.debrisclient.mixins.client.gui;

import com.github.debris.debrisclient.config.MainConfig;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.scoreboard.ScoreObjective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GuiIngame.class)
public class GuiIngameMixin {
    @WrapWithCondition(method = "renderGameOverlay", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiIngame;func_96136_a(Lnet/minecraft/scoreboard/ScoreObjective;IILnet/minecraft/client/gui/FontRenderer;)V"))
    private boolean cancelScoreBoardRender(GuiIngame instance, ScoreObjective var10, int var11, int var8, FontRenderer var21) {
        return !MainConfig.DisableScoreBoard.getBooleanValue();
    }
}
