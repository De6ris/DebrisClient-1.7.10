package com.github.debris.debrisclient.forge;

import com.github.debris.debrisclient.DebrisClient;
import com.github.debris.debrisclient.Tags;
import com.github.debris.debrisclient.event.InitHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import fi.dy.masa.malilib.event.InitializationHandler;

@Mod(
    modid = DebrisClient.MODID,
    version = Tags.VERSION,
    name = "DebrisClient",
    acceptedMinecraftVersions = "[1.7.10]",
    guiFactory = "com.github.debris.debrisclient.config.MainConfigScreen"
)
public class ModImpl {
    @Mod.EventHandler
    // preInit "Run before anything else. Read your config, create blocks, items, etc, and register them with the
    // GameRegistry." (Remove if not needed)
    public void preInit(FMLPreInitializationEvent event) {
        InitializationHandler.getInstance().registerInitializationHandler(new InitHandler());
    }

    @Mod.EventHandler
    // load "Do your mod setup. Build whatever data structures you care about. Register recipes." (Remove if not needed)
    public void init(FMLInitializationEvent event) {
    }

    @Mod.EventHandler
    // postInit "Handle interaction with other mods, complete your setup based on this." (Remove if not needed)
    public void postInit(FMLPostInitializationEvent event) {
    }
}
