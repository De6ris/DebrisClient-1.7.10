package com.github.debris.debrisclient.event;

import com.github.debris.debrisclient.config.MainConfig;
import com.github.debris.debrisclient.feat.FreeCam;
import com.github.debris.debrisclient.feat.HideRecipeCategory;
import com.github.debris.debrisclient.feat.IMBlocker;
import fi.dy.masa.malilib.interfaces.IWorldLoadListener;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import org.jetbrains.annotations.Nullable;

public class WorldLoadListener implements IWorldLoadListener {
    @Override
    public void onWorldLoadPre(@Nullable WorldClient worldBefore, @Nullable WorldClient worldAfter, Minecraft mc) {
        if (worldBefore != null && worldAfter == null) {
            MainConfig.getInstance().save();
        }
        FreeCam.clear(mc);
    }

    @Override
    public void onWorldLoadPost(@Nullable WorldClient worldBefore, @Nullable WorldClient worldAfter, Minecraft mc) {
        IMBlocker.onWorldLoad();
        HideRecipeCategory.refresh();
    }
}
