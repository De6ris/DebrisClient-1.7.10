package com.github.debris.debrisclient.feat;

import com.github.debris.debrisclient.config.MainConfig;
import com.github.debris.debrisclient.util.AccessUtil;
import net.minecraft.client.Minecraft;

/**
 * Should be called on real invokes
 */
public class FastClicker {
    public static void onAttack(Minecraft client) {
        if (MainConfig.FastLeftClick.isOn()) {
            for (int i = 1; i < MainConfig.FastLeftClickFrequency.getIntegerValue(); i++) {
                AccessUtil.attack(client);
            }
        }
    }

    public static void onUse(Minecraft client) {
        if (MainConfig.FastRightClick.isOn()) {
            for (int i = 1; i < MainConfig.FastRightClickFrequency.getIntegerValue(); i++) {
                AccessUtil.use(client);
            }
        }
    }
}
