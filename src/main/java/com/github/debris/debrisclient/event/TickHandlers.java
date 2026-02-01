package com.github.debris.debrisclient.event;

import com.github.debris.debrisclient.feat.FreeCam;
import com.github.debris.debrisclient.feat.HoldClicker;
import com.github.debris.debrisclient.feat.PeriodicClicker;
import fi.dy.masa.malilib.interfaces.IClientTickHandler;
import net.minecraft.client.Minecraft;

public class TickHandlers implements IClientTickHandler {
    private static final TickHandlers Instance = new TickHandlers();

    public static TickHandlers getInstance() {
        return Instance;
    }

    private TickHandlers() {
    }

    @Override
    public void onClientTick(Minecraft client) {
        FreeCam.onTick(client);
        HoldClicker.onTick(client);
        PeriodicClicker.onTick(client);
    }
}
