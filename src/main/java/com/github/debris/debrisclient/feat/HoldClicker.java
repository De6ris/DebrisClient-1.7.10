package com.github.debris.debrisclient.feat;

import com.github.debris.debrisclient.config.MainConfig;
import com.github.debris.debrisclient.util.Predicates;
import fi.dy.masa.malilib.config.interfaces.IConfigBoolean;
import fi.dy.masa.malilib.hotkeys.IKeybind;
import fi.dy.masa.malilib.hotkeys.KeyAction;
import fi.dy.masa.malilib.hotkeys.KeyCallbackToggleBooleanConfigWithMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;

public class HoldClicker {
    public static void setCallbacks(Minecraft client) {
        MainConfig.HoldAttack.getKeybind().setCallback(
            new HoldKeyCallback(MainConfig.HoldAttack, client.gameSettings.keyBindAttack)
        );
        MainConfig.HoldUse.getKeybind().setCallback(
            new HoldKeyCallback(MainConfig.HoldUse, client.gameSettings.keyBindUseItem)
        );
    }

    public static void onTick(Minecraft client) {
        if (!Predicates.inGameNoGui(client)) return;

        KeyBinding keyBinding = client.gameSettings.keyBindAttack;
        if (!keyBinding.getIsKeyPressed() && MainConfig.HoldAttack.getBooleanValue()) {
            KeyBinding.setKeyBindState(keyBinding.getKeyCode(), true);
        }

        keyBinding = client.gameSettings.keyBindUseItem;
        if (!keyBinding.getIsKeyPressed() && MainConfig.HoldUse.getBooleanValue()) {
            KeyBinding.setKeyBindState(keyBinding.getKeyCode(), true);
        }
    }

    private static class HoldKeyCallback extends KeyCallbackToggleBooleanConfigWithMessage {
        private final KeyBinding key;

        public HoldKeyCallback(IConfigBoolean config, KeyBinding key) {
            super(config);
            this.key = key;
        }

        @Override
        public boolean onKeyAction(KeyAction action, IKeybind key) {
            super.onKeyAction(action, key);
            if (Predicates.inGameNoGui(Minecraft.getMinecraft())) {
                KeyBinding.setKeyBindState(this.key.getKeyCode(), this.config.getBooleanValue());
            }
            return true;
        }
    }
}
