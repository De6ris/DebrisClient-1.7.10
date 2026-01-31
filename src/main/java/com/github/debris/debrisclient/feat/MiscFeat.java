package com.github.debris.debrisclient.feat;

import com.github.debris.debrisclient.config.Callbacks;
import com.github.debris.debrisclient.config.MainConfig;
import com.github.debris.debrisclient.util.Predicates;
import fi.dy.masa.malilib.render.RenderUtils;
import fi.dy.masa.malilib.util.StringUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.util.AxisAlignedBB;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.util.List;
import java.util.Locale;

public class MiscFeat {
    public static boolean copyTPCommand(Minecraft client) {
        RenderUtils.setGuiIngameInfo(StringUtils.translate("ommc.CopyTP.success"));
        EntityPlayerSP player = client.thePlayer;
        setClipboard(
            String.format(
                Locale.ROOT,
                "/tp %.2f %.2f %.2f",
                player.posX,
                player.posY,
                player.posZ
            )
        );
        return true;
    }

    public static void setClipboard(String content) {
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        StringSelection selection = new StringSelection(content);
        clipboard.setContents(selection, null);
    }

    public static boolean copyMeasureData(Minecraft client) {
        EntityPlayerSP player = client.thePlayer;
        setClipboard(
            String.format(
                Locale.ROOT,
                "%.2f %.2f %.2f",
                player.posX,
                player.posZ,
                player.rotationYaw
            )
        );
        return true;
    }

    public static boolean addToIMBlockerWhiteList(Minecraft client) {
        GuiScreen screen = client.currentScreen;
        if (screen == null) {
            Callbacks.LOGGER.warn("adding null screen to im blocker white list?");
            return false;
        }
        String name = screen.getClass().getName();
        List<String> strings = MainConfig.IMBlockerWhiteList.getStringListValue();
        if (strings.contains(name)) return false;
        strings.add(name);
        return true;
    }

    public static boolean alignWithEnderEye(Minecraft client) {
        if (Predicates.notInGame(client)) return false;

        EntityPlayerSP player = client.thePlayer;

        double size = 32.0D;
        AxisAlignedBB box = player.boundingBox.expand(size, size, size);

        List<EntityEnderEye> eyes = client.theWorld.getEntitiesWithinAABB(EntityEnderEye.class, box);

        if (eyes.isEmpty()) return false;

        PlayerRotation.lookAtEntity(player, eyes.get(0));
        return true;
    }
}
