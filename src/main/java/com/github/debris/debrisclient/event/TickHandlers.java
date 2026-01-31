package com.github.debris.debrisclient.event;

import com.github.debris.debrisclient.event.tick.QuitGameManager;
import com.github.debris.debrisclient.event.tick.TaskManager;
import com.github.debris.debrisclient.feat.FreeCam;
import com.github.debris.debrisclient.feat.HoldClicker;
import com.github.debris.debrisclient.feat.PeriodicClicker;
import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.interfaces.IClientTickHandler;
import net.minecraft.client.Minecraft;

import java.util.List;

public class TickHandlers implements IClientTickHandler {
    private static final TickHandlers Instance = new TickHandlers();
    private final List<IClientTickHandler> tickHandlers;

    public static TickHandlers getInstance() {
        return Instance;
    }

    TickHandlers() {
        this.tickHandlers = ImmutableList.of(
            QuitGameManager.getInstance()
            , TaskManager.getInstance()
//                , TestTicker.getInstance()
        );
    }

    @Override
    public void onClientTick(Minecraft client) {
        this.tickHandlers.forEach(iClientTickHandler -> iClientTickHandler.onClientTick(client));
        FreeCam.onTick(client);
        HoldClicker.onTick(client);
        PeriodicClicker.onTick(client);
    }
}
