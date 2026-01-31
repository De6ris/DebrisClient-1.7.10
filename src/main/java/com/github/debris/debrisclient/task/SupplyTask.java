package com.github.debris.debrisclient.task;

import com.github.debris.debrisclient.inventory.InventoryUtil;
import com.github.debris.debrisclient.inventory.section.ContainerSection;
import com.github.debris.debrisclient.inventory.section.EnumSection;
import com.github.debris.debrisclient.util.ItemUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class SupplyTask extends AbstractTimedTask {
    private final ItemStack template;
    private final int globalIndex;

    public SupplyTask(int ticks, ItemStack template, int globalIndex) {
        super(ticks);
        this.template = template;
        this.globalIndex = globalIndex;
    }

    @Override
    public Boolean execute(Minecraft client) {
        Slot slot = InventoryUtil.getSlots().get(this.globalIndex);
        ContainerSection section = EnumSection.InventoryWhole.get();
        for (Slot slot1 : section.slots()) {
            ItemStack stack = slot1.getStack();
            if (stack != null && ItemUtil.compareIDMeta(stack, this.template)) {
                InventoryUtil.putHeldItemDown(section);
                InventoryUtil.moveOneItem(slot, slot1);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean shouldExecute(Minecraft client) {
        return client.currentScreen instanceof GuiCrafting;
    }
}
