package com.github.debris.debrisclient.util;

import cpw.mods.fml.common.Loader;

public class Platform {
    public static boolean hasMod(String modId) {
        return Loader.isModLoaded(modId);
    }
}
