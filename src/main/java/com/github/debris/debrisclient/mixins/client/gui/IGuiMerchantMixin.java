package com.github.debris.debrisclient.mixins.client.gui;

import net.minecraft.client.gui.GuiMerchant;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GuiMerchant.class)
public interface IGuiMerchantMixin {
    @Accessor("field_147041_z")
    int dc$getTradeIndex();
}
