package com.github.debris.debrisclient.event.tick;

import com.github.debris.debrisclient.config.MainConfig;
import com.github.debris.debrisclient.task.ClickQuitTask;
import fi.dy.masa.malilib.interfaces.IClientTickHandler;
import net.minecraft.client.Minecraft;

public class QuitGameManager implements IClientTickHandler {
    private static final QuitGameManager Instance = new QuitGameManager();
    private boolean drawn;
    private float healthBefore = Float.MAX_VALUE;

    private int nextQuitCounter = MainConfig.QuitGameCounter.getIntegerValue() * 20;

    public static QuitGameManager getInstance() {
        return Instance;
    }

    public boolean shouldDrawTip() {
        return this.nextQuitCounter < MainConfig.QuitGameCounter.getIntegerValue() * 20 && !this.drawn;
    }

    public void markAsDrawn() {
        this.drawn = true;
    }

    public int getSeconds() {
        return MainConfig.QuitGameCounter.getIntegerValue() - (this.nextQuitCounter / 20);
    }

    private void checkDanger(Minecraft minecraftClient, float healthNow) {
        if (healthNow <= MainConfig.QuitGameThreshold.getDoubleValue() && this.nextQuitCounter >= MainConfig.QuitGameCounter.getIntegerValue() * 20) {
            minecraftClient.displayInGameMenu();
            TaskManager.getInstance().addTimedTask(new ClickQuitTask(MainConfig.QuitGameSpeed.getIntegerValue()));
            this.nextQuitCounter = 0;
        }
    }

    @Override
    public void onClientTick(Minecraft minecraft) {
        this.nextQuitCounter++;
        if (!MainConfig.AutoQuitGame.getBooleanValue()) return;
        if (minecraft.theWorld == null || minecraft.playerController.isInCreativeMode()) return;
        float healthNow = minecraft.thePlayer.getHealth();
        if (healthNow != this.healthBefore) {
            if (healthNow < this.healthBefore) {
                this.checkDanger(minecraft, healthNow);
            }
            this.healthBefore = healthNow;
        }
    }
}
