package com.github.debris.debrisclient.feat;

import com.github.debris.debrisclient.inventory.InventoryTweaks;
import com.github.debris.debrisclient.inventory.InventoryUtil;
import fi.dy.masa.malilib.gui.GuiBase;
import fi.dy.masa.malilib.hotkeys.KeybindMulti;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Slot;

public class ContinuousOperation {
    public static void run(GuiContainer guiContainer, int mouseX, int mouseY, Slot mouseOver) {
        if (GuiBase.isLeftClicking() && !InventoryUtil.isHoldingItem()) {
            if (GuiBase.isShiftDown()) {
                InventoryUtil.getSlotMouseOver().ifPresent(InventoryUtil::quickMove);
            }
            InventoryTweaks.tryMoveSimilar();// TODO why crash
        }
        if (GuiBase.isCtrlDown() && KeybindMulti.isKeyDown(Minecraft.getMinecraft().gameSettings.keyBindDrop.getKeyCode())) {
            InventoryUtil.getSlotMouseOver().ifPresent(InventoryUtil::dropStack);
        }
    }
}
