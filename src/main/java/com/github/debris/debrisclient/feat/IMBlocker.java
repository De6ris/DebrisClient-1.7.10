package com.github.debris.debrisclient.feat;

import com.github.debris.debrisclient.config.MainConfig;
import com.github.debris.debrisclient.unsafe.windows.WindowsImManager;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.inventory.GuiEditSign;
import org.apache.commons.lang3.SystemUtils;

public class IMBlocker {
    public static final boolean VALID = detectPlatform();

    private static boolean detectPlatform() {
        String osName = System.getProperty("os.name");
        if (!osName.startsWith("Windows")) return false;

        if (!SystemUtils.IS_JAVA_1_8) return false;// not sure why fails on java21

        try {
            Class.forName("com.sun.jna.Native");
        } catch (ClassNotFoundException ignored) {
            return false;
        }
        return true;
    }

    public static boolean isActive() {
        return MainConfig.IMBlocker.getBooleanValue();
    }

    public static void onNewScreen(GuiScreen guiScreenIn) {
        if (isActive()) {
            if (IMBlocker.handleIndividually(guiScreenIn)) return;
            IMBlocker.setState(IMBlocker.shouldUseIM(guiScreenIn));
        }
    }

    public static void onNewChat(String defaultInputFieldText) {
        if (isActive()) {
            IMBlocker.setState(!defaultInputFieldText.startsWith("/"));
        }
    }

    public static void onTextFieldFocus(boolean isFocusedIn) {
        if (isActive()) {
            IMBlocker.setState(isFocusedIn);
        }
    }

    public static void onWorldLoad() {
        if (isActive()) disable();
    }

    /**
     * If true, skip the default behavior, at handle this at {@link GuiScreen#initGui()}
     */
    public static boolean handleIndividually(GuiScreen guiScreenIn) {
        if (guiScreenIn instanceof GuiChat) return true;
        return false;
    }

    public static boolean shouldUseIM(GuiScreen guiScreenIn) {
        if (guiScreenIn == null) return false;
        if (guiScreenIn instanceof GuiScreenBook) return true;
        if (guiScreenIn instanceof GuiEditSign) return true;
        if (MainConfig.IMBlockerWhiteList.getStringListValue().contains(guiScreenIn.getClass().getName())) return true;
        return false;
    }

    public static void setState(boolean state) {
        if (state) {
            enable();
        } else {
            disable();
        }
    }

    public static void enable() {
        if (VALID) WindowsImManager.makeOn();
    }

    public static void disable() {
        if (VALID) WindowsImManager.makeOff();
    }

    public static Mode getMode() {
        return Mode.ENGLISH;// TODO
    }

    public static void switchMode() {
        if (getMode() == Mode.ENGLISH) {
            switchToChinese();
        } else {
            switchToEnglish();
        }
    }

    public static void switchToEnglish() {
        if (VALID) WindowsImManager.switchToEnglish();
    }

    public static void switchToChinese() {
        if (VALID) WindowsImManager.switchToChinese();
    }

    public enum Mode {
        ENGLISH,
        CHINESE,
        ;
    }
}
