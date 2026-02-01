package com.github.debris.debrisclient.event;

import com.github.debris.debrisclient.config.Callbacks;
import com.github.debris.debrisclient.config.InventoryConfig;
import com.github.debris.debrisclient.config.MainConfig;
import fi.dy.masa.malilib.config.ConfigManager;
import fi.dy.masa.malilib.event.TickHandler;
import fi.dy.masa.malilib.event.WorldLoadHandler;
import fi.dy.masa.malilib.interfaces.IInitializationHandler;
import net.minecraft.client.Minecraft;

public class InitHandler implements IInitializationHandler {
    @Override
    public void registerModHandlers() {
        ConfigManager.getInstance().registerConfig(MainConfig.getInstance());
        ConfigManager.getInstance().registerConfig(InventoryConfig.getInstance());
        WorldLoadListener worldLoadListener = new WorldLoadListener();
        WorldLoadHandler.getInstance().registerWorldLoadPreHandler(worldLoadListener);
        WorldLoadHandler.getInstance().registerWorldLoadPostHandler(worldLoadListener);
        TickHandler.getInstance().registerClientTickHandler(TickHandlers.getInstance());
        Callbacks.init(Minecraft.getMinecraft());
        if (MainConfig.GammaOverride.getBooleanValue()) MainConfig.GammaOverride.onValueChanged();
    }
}
