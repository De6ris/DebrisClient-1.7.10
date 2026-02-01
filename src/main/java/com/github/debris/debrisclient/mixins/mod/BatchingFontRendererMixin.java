package com.github.debris.debrisclient.mixins.mod;

import com.github.debris.debrisclient.config.MainConfig;
import com.github.debris.debrisclient.feat.FontShadowWidth;
import com.gtnewhorizons.angelica.client.font.BatchingFontRenderer;
import com.gtnewhorizons.angelica.client.font.FontProvider;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = BatchingFontRenderer.class, remap = false)
public class BatchingFontRendererMixin {
    @WrapOperation(
        method = "drawString",
        at = @At(
            value = "INVOKE",
            target = "Lcom/gtnewhorizons/angelica/client/font/FontProvider;getShadowOffset()F",
            remap = false
        ),
        remap = false
    )
    private float fontShadowOverride(
        FontProvider instance,
        Operation<Float> original,
        @Local(name = "chr") char chr
    ) {
        if (!MainConfig.FontShadowOverride.getBooleanValue()) return original.call(instance);
        boolean ascii = FontShadowWidth.ASCII_CHARS.indexOf(chr) != -1;
        if (ascii) {
            return MainConfig.AsciiFontShadow.getEnumValue().isNarrow() ? 0.5F : 1.0F;
        } else {
            return MainConfig.UnicodeFontShadow.getEnumValue().isNarrow() ? 0.5F : 1.0F;
        }
    }
}
