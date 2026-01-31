package com.github.debris.debrisclient.feat;

import com.github.debris.debrisclient.config.InventoryConfig;
import com.github.debris.debrisclient.inventory.InventoryTweaks;
import com.github.debris.debrisclient.inventory.InventoryUtil;
import com.github.debris.debrisclient.inventory.section.ContainerSection;
import com.github.debris.debrisclient.inventory.section.EnumSection;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.inventory.Slot;

import java.util.List;

public class BetterQuickMoving {
    public static void onQuickMove(int index, int button) {
        if (button != 0) return;
        if (!InventoryTweaks.isActive()) return;
        if (!InventoryConfig.BetterQuickMoving.getBooleanValue()) return;

        GuiContainer guiContainer = InventoryUtil.getGuiContainer();
        Slot slot = InventoryUtil.getSlots().get(index);

        if (!slot.getHasStack()) return;

        if (guiContainer instanceof GuiCrafting) {

            ContainerSection craftMatrix = EnumSection.CraftMatrix.get();
            ContainerSection inventoryWhole = EnumSection.InventoryWhole.get();
            if (craftMatrix.hasSlot(slot)) {
                inventoryWhole.moveToEmpty(slot);
            }
            if (inventoryWhole.hasSlot(slot)) {
                craftMatrix.moveToEmpty(slot);
            }

            return;
        }

        if (guiContainer instanceof GuiEnchantment) {

            if (slot.getStack().isItemEnchantable()) return;// for vanilla clicking
            ContainerSection inventoryStorage = EnumSection.InventoryStorage.get();
            if (inventoryStorage.hasSlot(slot)) {
                EnumSection.InventoryHotBar.get().moveToEmpty(slot);
            } else {
                inventoryStorage.moveToEmpty(slot);
            }

            return;
        }

        if (guiContainer instanceof GuiMerchant) {

            ContainerSection merchantInSection = EnumSection.MerchantIn.get();
            if (merchantInSection.hasSlot(slot) || EnumSection.MerchantOut.get().hasSlot(slot)) {
                return;// for vanilla clicking
            }
            List<Slot> slots = merchantInSection.slots();
            Slot emptyMerchantSlot = slots.get(0);
            if (emptyMerchantSlot.getHasStack()) {
                emptyMerchantSlot = slots.get(1);
                if (emptyMerchantSlot.getHasStack()) {
                    return;
                }
            }
            InventoryUtil.moveToEmpty(slot, emptyMerchantSlot);

        }
    }
}
