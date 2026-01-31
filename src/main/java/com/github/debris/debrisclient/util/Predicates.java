package com.github.debris.debrisclient.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.creativetab.CreativeTabs;

public class Predicates {
    public static boolean notInGame(Minecraft client) {
        return client.theWorld == null || client.thePlayer == null;
    }

    public static boolean notInGuiContainer(Minecraft client) {
        if (notInGame(client)) return true;
        GuiScreen screen = client.currentScreen;
        if (screen instanceof GuiContainer) {
            if (screen instanceof GuiContainerCreative guiContainerCreative && guiContainerCreative.func_147056_g() != CreativeTabs.tabInventory.getTabIndex())
                return true;
            return false;
        }
        return true;
    }

    public static boolean inGameNoGui(Minecraft client) {
        if (notInGame(client)) return false;
        return client.currentScreen == null;
    }
}
