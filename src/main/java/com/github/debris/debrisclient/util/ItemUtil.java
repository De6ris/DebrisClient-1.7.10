package com.github.debris.debrisclient.util;

import net.minecraft.item.ItemStack;

import java.util.function.Predicate;

public class ItemUtil {
    public static boolean compareID(ItemStack itemStack, ItemStack other) {
        return itemStack.getItem() == other.getItem();
    }

    public static boolean compareMeta(ItemStack itemStack, ItemStack other) {
        return itemStack.getItemDamage() == other.getItemDamage();
    }

    public static boolean compareIDMeta(ItemStack itemStack, ItemStack other) {
        return compareID(itemStack, other) && compareMeta(itemStack, other);
    }

    public static Predicate<ItemStack> predicateIDMeta(ItemStack template) {
        return x -> compareIDMeta(x, template);
    }

    public static boolean canMerge(ItemStack to, ItemStack from) {
        if (to.stackSize >= to.getMaxStackSize()) return false;// full slot can not merge
        return compareIDMeta(to, from);
    }

    public static boolean isContainer(ItemStack itemStack) {
        return false;
    }
}
