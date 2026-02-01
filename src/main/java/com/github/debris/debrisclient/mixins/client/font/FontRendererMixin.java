package com.github.debris.debrisclient.mixins.client.font;

import com.github.debris.debrisclient.config.MainConfig;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.FontRenderer;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = FontRenderer.class, priority = Integer.MIN_VALUE)
public class FontRendererMixin {
    // fails on smooth font
    // angelica has a new engine
    @Shadow
    private boolean unicodeFlag;
    @Unique
    private boolean is_current_char_ascii = false;

    @ModifyExpressionValue(
        method = "renderStringAtPos",
        at = @At(
            value = "INVOKE",
            target = "Ljava/lang/String;indexOf(I)I",
            ordinal = 1
        )
    )
    private int fontShadowOverride(int j) {
        this.is_current_char_ascii = j != -1;
        return j;
    }

    @Redirect(
        method = "renderStringAtPos",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/FontRenderer;unicodeFlag:Z",
            ordinal = 0,
            opcode = Opcodes.GETFIELD
        )
    )
    private boolean fontShadowOverride(FontRenderer instance) {
        if (!MainConfig.FontShadowOverride.getBooleanValue()) {
            return this.unicodeFlag;
        }
        if (this.is_current_char_ascii) return MainConfig.AsciiFontShadow.getEnumValue().isNarrow();
        return MainConfig.UnicodeFontShadow.getEnumValue().isNarrow();
    }
}
