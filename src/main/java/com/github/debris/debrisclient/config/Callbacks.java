package com.github.debris.debrisclient.config;

import com.github.debris.debrisclient.feat.*;
import com.github.debris.debrisclient.inventory.InventoryTweaks;
import com.github.debris.debrisclient.util.Predicates;
import fi.dy.masa.malilib.config.options.ConfigToggle;
import fi.dy.masa.malilib.util.SoundUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMerchant;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Callbacks {
    public static final Logger LOGGER = LogManager.getLogger(Callbacks.class);

    public static void init(Minecraft client) {
        MainConfig.OpenWindow.getKeybind().setCallback((keyAction, iKeybind) -> {
            Minecraft.getMinecraft().displayGuiScreen(MainConfig.getInstance().getConfigScreen(null));
            return true;
        });

        MainConfig.OpenModule_Inventory.getKeybind().setCallback((keyAction, iKeybind) -> {
            Minecraft.getMinecraft().displayGuiScreen(InventoryConfig.getInstance().getConfigScreen(null));
            return true;
        });

        MainConfig.CopyTP.getKeybind().setCallback((keyAction, iKeybind) -> MiscFeat.copyTPCommand(client));

        MainConfig.ToggleGameMode.getKeybind().setCallback((keyAction, iKeybind) -> {
            client.thePlayer.sendChatMessage("/gamemode " + (client.playerController.isInCreativeMode() ? 0 : 1));
            return true;
        });
        MainConfig.GammaOverride.setValueChangeCallback(
            config -> client.gameSettings.gammaSetting = ((ConfigToggle) config).isOn() ? 15.0F : 1.0F
        );
        MainConfig.Test.getKeybind().setCallback((keyAction, iKeybind) -> {
            return true;
        });

        MainConfig.FreeCam.getKeybind().setCallback((action, key) -> FreeCam.toggle(client));

        MainConfig.AddToIMBlockerWhiteList.getKeybind().setCallback((action, key) -> MiscFeat.addToIMBlockerWhiteList(client));

        MainConfig.IMBlocker.setValueChangeCallback(configBoolean -> {
            if (!configBoolean.getBooleanValue()) IMBlocker.enable();
        });

        MainConfig.AlignWithEnderEye.getKeybind().setCallback((action, key) -> MiscFeat.alignWithEnderEye(client));

        MainConfig.CopyMeasureData.getKeybind().setCallback((action, key) -> MiscFeat.copyMeasureData(client));

        InventoryConfig.SortItem.getKeybind().setCallback((keyAction, iKeybind) -> {
            if (!InventoryTweaks.isActive()) return false;
            if (Predicates.notInGuiContainer(client)) return false;
            SoundUtils.click(client);
            return SortInventory.trySort();
        });

        InventoryConfig.TradingRestock.getKeybind().setCallback((keyAction, iKeybind) -> {
            if (!InventoryTweaks.isActive()) return false;
            if (Minecraft.getMinecraft().currentScreen instanceof GuiMerchant guiMerchant) {
                TradingRestock.tryTradingRestock(guiMerchant);
                SoundUtils.click(client);
                return true;
            }
            return false;
        });

        InventoryConfig.DropSimilar.getKeybind().setCallback((keyAction, iKeybind) -> {
            if (!InventoryTweaks.isActive()) return false;
            if (Predicates.notInGuiContainer(client)) return false;
            return InventoryTweaks.tryDropSimilar();
        });

        InventoryConfig.ThrowSection.getKeybind().setCallback((keyAction, iKeybind) -> {
            if (!InventoryTweaks.isActive()) return false;
            if (Predicates.notInGuiContainer(client)) return false;
            return InventoryTweaks.tryThrowSection();
        });

        HoldClicker.setCallbacks(client);
    }

}
