package com.github.debris.debrisclient.task;


import com.github.debris.debrisclient.util.AccessUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiIngameMenu;

public class ClickQuitTask extends AbstractTimedTask {
    private static final GuiButton DUMMY = new GuiButton(1, 0, 0, "");

    public ClickQuitTask(int ticks) {
        super(ticks);
    }

    @Override
    public boolean shouldExecute(Minecraft client) {
        return client.currentScreen instanceof GuiIngameMenu && super.shouldExecute(client);
    }

    @Override
    public Boolean execute(Minecraft client) {
        AccessUtil.actionPerformed(client.currentScreen, DUMMY);
        return true;
    }
}
