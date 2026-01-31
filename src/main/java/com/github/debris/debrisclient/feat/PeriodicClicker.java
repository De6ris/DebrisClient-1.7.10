package com.github.debris.debrisclient.feat;

import com.github.debris.debrisclient.config.MainConfig;
import com.github.debris.debrisclient.util.AccessUtil;
import com.github.debris.debrisclient.util.Predicates;
import net.minecraft.client.Minecraft;

public class PeriodicClicker {
    private static int leftClickCounter = 0;
    private static int rightClickCounter = 0;

    public static void onTick(Minecraft client) {
        if (!Predicates.inGameNoGui(client)) return;
        if (MainConfig.PeriodicAttack.isOn()) {
            periodicAttack(client);
        }
        if (MainConfig.PeriodicUse.isOn()) {
            periodicUse(client);
        }
    }

    private static void periodicAttack(Minecraft mc) {
        if (leftClickCounter >= MainConfig.PeriodicAttackInterval.getIntegerValue()) {
            leftClick(mc);
            leftClickCounter = 0;
        } else {
            leftClickCounter++;
        }
    }

    private static void periodicUse(Minecraft mc) {
        if (rightClickCounter >= MainConfig.PeriodicUseInterval.getIntegerValue()) {
            rightClick(mc);
            rightClickCounter = 0;
        } else {
            rightClickCounter++;
        }
    }

    private static void leftClick(Minecraft mc) {
        FastClicker.onAttack(mc);
        AccessUtil.attack(mc);
    }

    private static void rightClick(Minecraft mc) {
        FastClicker.onUse(mc);
        AccessUtil.use(mc);
    }
}
