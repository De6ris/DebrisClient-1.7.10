package com.github.debris.debrisclient.util;

import com.github.debris.debrisclient.inventory.section.IContainer;
import com.github.debris.debrisclient.mixins.client.IClientMixin;
import com.github.debris.debrisclient.mixins.client.IPlayerControllerMPMixin;
import com.github.debris.debrisclient.mixins.client.gui.IGuiContainerMixin;
import com.github.debris.debrisclient.mixins.client.gui.IGuiMerchantMixin;
import com.github.debris.debrisclient.mixins.client.gui.IGuiScreenMixin;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;

public class AccessUtil {
    public static String getTypeString(Container container) {
        return ((IContainer) container).dc$getTypeString();
    }

    public static Slot getSlotMouseOver(GuiContainer guiContainer) {
        return ((IGuiContainerMixin) guiContainer).dc$getSlotMouseOver();
    }

    public static int getTradeIndex(GuiMerchant guiMerchant) {
        return ((IGuiMerchantMixin) guiMerchant).dc$getTradeIndex();
    }

    public static void attack(Minecraft client) {
        ((IClientMixin) client).dc$attack();
    }

    public static void use(Minecraft client) {
        ((IClientMixin) client).dc$use();
    }

    public static void actionPerformed(GuiScreen screen, GuiButton button) {
        ((IGuiScreenMixin) screen).dc$actionPerformed(button);
    }

    public static void mouseClicked(GuiScreen screen, int mouseX, int mouseY, int mouseButton) {
        ((IGuiScreenMixin) screen).dc$mouseClicked(mouseX, mouseY, mouseButton);
    }

    public static void syncCurrentPlayItem(PlayerControllerMP controller) {
        ((IPlayerControllerMPMixin) controller).dc$syncCurrentPlayItem();
    }
}
