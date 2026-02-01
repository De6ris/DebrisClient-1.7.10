package com.github.debris.debrisclient.util;

public class ModReference {
    public static final String NEI = "NotEnoughItems";
    public static final String WAILA = "Waila";
    public static final String XAERO_MINI = "XaeroMinimap";
    public static final String XAERO_WORLD = "XaeroWorldMap";

    public static boolean hasMod(String modId) {
        return Platform.hasMod(modId);
    }
}
