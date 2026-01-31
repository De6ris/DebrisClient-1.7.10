package com.github.debris.debrisclient.feat;

import com.github.debris.debrisclient.config.InventoryConfig;
import com.github.debris.debrisclient.inventory.InventoryUtil;
import com.github.debris.debrisclient.inventory.SlotActionType;
import com.github.debris.debrisclient.util.AccessUtil;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.*;
import net.minecraft.util.MovingObjectPosition;

public class ItemSwitch {
    public static void run(Type type) {
        Minecraft client = Minecraft.getMinecraft();
        InventoryPlayer inventory = client.thePlayer.inventory;
        int slotIndex = findSlotIndex(type, client, inventory);
        if (slotIndex == -1) return;
        if (slotIndex == inventory.currentItem) return;
        if (slotIndex < InventoryPlayer.getHotbarSize()) {
            switchHotbar(client, slotIndex);
        } else {
            int destination = findDestinationHotbar(inventory);
            InventoryUtil.clickSlot(slotIndex, destination, SlotActionType.SWAP);
            switchHotbar(client, destination);
        }
    }

    private static int findSlotIndex(Type type, Minecraft client, InventoryPlayer inventory) {
        ItemStack heldItemStack = client.thePlayer.getHeldItem();
        int slotIndex = -1;
        switch (type) {
            case TOOL -> {
                MovingObjectPosition objectMouseOver = client.objectMouseOver;
                Block blockHit = client.theWorld.getBlock(objectMouseOver.blockX, objectMouseOver.blockY, objectMouseOver.blockZ);
                if (heldItemStack != null && heldItemStack.getItem().canHarvestBlock(blockHit, heldItemStack)) {
                    return -1;
                }
                slotIndex = getSuitableToolIndex(inventory.mainInventory, blockHit);
            }
            case WEAPON -> {
                if (heldItemStack != null && heldItemStack.getItem() instanceof ItemTool) {
                    return -1;
                }
                slotIndex = getWeaponIndex(inventory.mainInventory);
            }
        }
        return slotIndex;
    }

    private static int getSuitableToolIndex(ItemStack[] mainInventory, Block block) {
        switch (InventoryConfig.ToolSwitchMode.getEnumValue()) {
            case Order -> {
                for (int i = 0; i < 36; i++) {
                    ItemStack stack = mainInventory[i];
                    if (stack == null) continue;
                    if (stack.getItem().canHarvestBlock(block, stack)) {
                        return i;
                    }
                }
            }
            case Durability -> {
                int index = -1;
                int durability = 0;
                for (int i = 0; i < 36; i++) {
                    ItemStack stack = mainInventory[i];
                    if (stack == null) continue;
                    if (stack.getItem().canHarvestBlock(block, stack)) {
                        int durability1 = stack.getMaxDamage() - stack.getItemDamage();
                        if (durability1 > durability) {
                            index = i;
                            durability = durability1;
                        }
                    }
                }
                return index;
            }
            default -> {
                return -1;
            }
        }
        return -1;
    }

    private static int getWeaponIndex(ItemStack[] mainInventory) {
        for (int i = 0; i < 36; i++) {
            ItemStack stack = mainInventory[i];
            if (stack == null) continue;
            Item item = stack.getItem();
            if (item instanceof ItemSword || item instanceof ItemAxe) {
                return i;
            }
        }
        return -1;
    }

    private static int findDestinationHotbar(InventoryPlayer inventory) {
        int destination = inventory.currentItem;
        if (inventory.mainInventory[destination] != null) {
            for (int i = 8; i >= 0; i--) {
                if (inventory.mainInventory[i] == null) {
                    destination = i;
                }
            }
        }
        return destination;
    }

    private static void switchHotbar(Minecraft client, int index) {
        client.thePlayer.inventory.currentItem = index;
        AccessUtil.syncCurrentPlayItem(client.playerController);
    }

    public enum Type {
        WEAPON,
        TOOL,
        ;
    }
}
