package com.github.debris.debrisclient.util;

import fi.dy.masa.malilib.util.StringUtils;
import net.minecraft.item.Item;

import java.util.Collection;
import java.util.stream.Collectors;

public class StringUtil {
    public static String translateItem(Item item) {
        return StringUtils.translate(item.getUnlocalizedName());
    }

    public static String translateItemCollection(Collection<Item> items) {
        return items.stream().map(StringUtil::translateItem).collect(Collectors.toList()).toString();
    }
}
