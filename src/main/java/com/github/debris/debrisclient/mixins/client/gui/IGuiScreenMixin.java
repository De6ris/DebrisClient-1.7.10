package com.github.debris.debrisclient.mixins.client.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GuiScreen.class)
public interface IGuiScreenMixin {
    @Invoker("actionPerformed")
    void dc$actionPerformed(GuiButton button);

    @Invoker("mouseClicked")
    void dc$mouseClicked(int mouseX, int mouseY, int mouseButton);
}
