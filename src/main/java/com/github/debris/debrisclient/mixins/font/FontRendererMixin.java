package com.github.debris.debrisclient.mixins.font;

import com.github.debris.debrisclient.config.MainConfig;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.FontRenderer;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FontRenderer.class)
public class FontRendererMixin {
    @WrapOperation(
        method = "renderStringAtPos",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/gui/FontRenderer;unicodeFlag:Z",
            ordinal = 0,
            opcode = Opcodes.GETFIELD
        ),
        require = 0
    )// fails on smooth font
    private boolean fontShadowOverride(
        FontRenderer instance,
        Operation<Boolean> original,
        @Local(ordinal = 1) int j
    ) {
        if (!MainConfig.FontShadowOverride.getBooleanValue()) {
            return original.call(instance);
        }
        boolean ascii = j != -1;
        if (ascii) return MainConfig.AsciiFontShadow.getEnumValue().isNarrow();
        return MainConfig.UnicodeFontShadow.getEnumValue().isNarrow();
    }
}
