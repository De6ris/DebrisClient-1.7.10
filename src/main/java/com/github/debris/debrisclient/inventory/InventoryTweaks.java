package com.github.debris.debrisclient.inventory;

import com.github.debris.debrisclient.config.InventoryConfig;
import com.github.debris.debrisclient.feat.ContinuousOperation;
import com.github.debris.debrisclient.feat.WheelMoving;
import com.github.debris.debrisclient.inventory.section.ContainerSection;
import com.github.debris.debrisclient.inventory.section.EnumSection;
import com.github.debris.debrisclient.inventory.section.SectionHandler;
import com.github.debris.debrisclient.util.ItemUtil;
import fi.dy.masa.malilib.util.GuiUtils;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

import java.util.Optional;
import java.util.function.BiConsumer;

public class InventoryTweaks {
    public static boolean isActive() {
        return InventoryConfig.ShouldTweakInventory.getBooleanValue();
    }

    public static boolean shouldDoTrick(Slot mouseOver) {
        return shouldDoTrick(mouseOver, true);
    }

    private static boolean shouldDoTrick(Slot mouseOver, boolean requireNonEmpty) {
        if (mouseOver == null) return false;
        if (requireNonEmpty && !mouseOver.getHasStack()) return false;
        if (!isActive()) return false;
        if (InventoryUtil.getGuiContainer() instanceof GuiContainerCreative) return false;
        return true;
    }

    private static ContainerSection expandSectionIfPossible(ContainerSection section) {
        if (GuiUtils.getCurrentScreen() instanceof GuiInventory) return section;
        if (section.isOf(EnumSection.InventoryHotBar) || section.isOf(EnumSection.InventoryStorage))
            return EnumSection.InventoryWhole.get();
        return section;
    }

    public static boolean shouldCancelLeftClick(Slot mouseOver) {
        if (!shouldDoTrick(mouseOver, false)) return false;

        if (InventoryConfig.ModifierSpreadItem.getKeybind().isKeybindHeld()) {
            if (InventoryTweaks.trySpreading(false)) {
                return true;
            }
        }

        if (!mouseOver.getHasStack()) return false;

        if (tryMoveSimilar()) {
            return true;
        }

        if (InventoryConfig.ModifierMoveAll.getKeybind().isKeybindHeld()) {
            ContainerSection section = SectionHandler.getSection(mouseOver);
            InventoryUtil.putHeldItemDown(section);
            section.notEmptyRun(InventoryUtil::quickMove);
            return true;
        }

        return false;
    }

    public static boolean shouldCancelRightClick(Slot mouseOver) {
        if (!shouldDoTrick(mouseOver, false)) return false;

        if (InventoryConfig.ModifierSpreadItem.getKeybind().isKeybindHeld()) {
            if (InventoryTweaks.trySpreading(true)) {
                return true;
            }
        }

//        if (!mouseOver.getHasStack()) return false;
        return false;
    }

    public static void onRender(GuiContainer guiContainer, int mouseX, int mouseY, Slot mouseOver) {
        if (!shouldDoTrick(mouseOver)) return;

        if (InventoryConfig.ContinuousOperation.getBooleanValue()) {
            ContinuousOperation.run(guiContainer, mouseX, mouseY, mouseOver);
        }

        WheelMoving.wheelListener(mouseOver);
    }

    public static boolean tryThrowSection() {
        Optional<ContainerSection> section = SectionHandler.getSectionMouseOver();
        if (!section.isPresent()) return false;
        section.get().notEmptyRun(InventoryUtil::dropStack);
        return true;
    }

    public static boolean trySpreading(boolean rightClick) {
        if (!InventoryUtil.isHoldingItem()) return false;

        Optional<ContainerSection> sectionOptional = SectionHandler.getSectionMouseOver();
        if (!sectionOptional.isPresent()) return false;
        ContainerSection section = sectionOptional.get();

        InventoryUtil.startSpreading(rightClick);
        section.allRun(x -> InventoryUtil.addToSpreading(x, rightClick));
        InventoryUtil.finishSpreading(rightClick);

        return true;
    }

    public static boolean tryMoveSimilar() {
        if (!InventoryConfig.ModifierMoveSimilar.getKeybind().isKeybindHeld()) return false;

        return templateRun(
            (section, template) -> {
                section = expandSectionIfPossible(section);
                section.predicateRun(
                    ItemUtil.predicateIDMeta(template),
                    InventoryUtil::quickMove
                );
            }
        );
    }

    public static boolean tryDropSimilar() {
        return templateRun(
            (section, template) ->
                section.predicateRun(
                    ItemUtil.predicateIDMeta(template),
                    InventoryUtil::dropStack
                )
        );
    }

    private static boolean templateRun(BiConsumer<ContainerSection, ItemStack> action) {
        Optional<Slot> optional = InventoryUtil.getSlotMouseOver();
        if (!optional.isPresent()) return false;
        Slot mouseOver = optional.get();
        if (!mouseOver.getHasStack()) return false;
        ItemStack template = mouseOver.getStack().copy();
        action.accept(SectionHandler.getSection(mouseOver), template);
        return true;
    }

    // try to put held item to this section, if fail then drop
    public static void clearCursor(ContainerSection section) {
        ItemStack heldItem = InventoryUtil.getHeldStack();
        if (heldItem == null) return;
        Optional<Slot> mergeSlot = section.absorbsOneScroll(heldItem);
        while (mergeSlot.isPresent()) {
            InventoryUtil.leftClick(mergeSlot.get());
            heldItem = InventoryUtil.getHeldStack();
            if (heldItem == null) {
                return;// merge success
            } else {
                mergeSlot = section.absorbsOneScroll(heldItem);// try merge to other slot
            }
        }
        if (InventoryUtil.isHoldingItem()) {// if still
            Optional<Slot> emptySlot = section.getEmptySlot();
            if (emptySlot.isPresent()) {
                InventoryUtil.leftClick(emptySlot.get());// put held to empty
            } else {
                InventoryUtil.dropHeldItem();// just drop
            }
        }
    }
}
