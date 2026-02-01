package com.github.debris.debrisclient.config;

import com.github.debris.debrisclient.DebrisClient;
import com.github.debris.debrisclient.feat.FontShadowWidth;
import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.config.ConfigTab;
import fi.dy.masa.malilib.config.SimpleConfigs;
import fi.dy.masa.malilib.config.options.*;
import fi.dy.masa.malilib.hotkeys.KeybindSettings;
import fi.dy.masa.malilib.util.KeyCodes;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;

import java.util.ArrayList;
import java.util.List;

import static com.github.debris.debrisclient.config.ConfigFactory.*;

public class MainConfig extends SimpleConfigs {
    // numerical
    public static final ConfigInteger PeriodicAttackInterval = ofInteger("ommc.periodicAttackInterval", 10, 1, 200, "单位为刻");
    public static final ConfigInteger PeriodicUseInterval = ofInteger("ommc.periodicUseInterval", 10, 1, 200, "单位为刻");
    public static final ConfigDouble FlySpeedLevel = ofDouble("FlySpeedLevel", 0.99d, 0.0d, 1.0d);
    public static final ConfigDouble FlySpeedVertical = ofDouble("FlySpeedVertical", 0.99d, 0.0d, 1.0d);
    public static final ConfigStringList IMBlockerWhiteList = ofStringList("输入法修复白名单", ImmutableList.of(), "在这些GUI中不会禁用输入法\n建议用按键添加而不是手动编辑");
    public static final ConfigInteger FastLeftClickFrequency = ofInteger("左键连点频率", 16, 1, 64);
    public static final ConfigInteger FastRightClickFrequency = ofInteger("右键连点频率", 16, 1, 64);
    public static final ConfigStringList HiddenRecipeCategories = ofStringList("已隐藏的配方类型", ImmutableList.of());


    // compat
    public static final ConfigBoolean IMBlocker = ofBoolean("输入法修复", false, "已烂尾,建议使用ingameime\n根据GUI的输入需求, 启用或禁用输入法\n仅特定平台有效");
    public static final ConfigBoolean ForceASCII = ofBoolean("强制ASCII字体", false, "修改后需重载语言文件");
    public static final ConfigBoolean FontShadowOverride = ofBoolean("覆写字体阴影", false, "此选项可能会解决阴影问题");
    public static final ConfigEnum<FontShadowWidth> AsciiFontShadow = ofEnum("Ascii字体阴影", FontShadowWidth.WIDE);
    public static final ConfigEnum<FontShadowWidth> UnicodeFontShadow = ofEnum("Unicode字体阴影", FontShadowWidth.NARROW);


    // hotkey
    public static final ConfigHotkey OpenWindow = ofHotkey("OpenWindow", KeyCodes.getStorageString(Keyboard.KEY_X, Keyboard.KEY_C), "打开本模组的配置");
    public static final ConfigHotkey OpenModule_Inventory = ofHotkey("配置模块:物品栏", KeyCodes.getStorageString(Keyboard.KEY_I, Keyboard.KEY_C));
    public static final ConfigHotkey CopyTP = ofHotkey("CopyTP", "", "按下后复制到剪贴板");
    public static final ConfigHotkey ToggleGameMode = ofHotkey("ToggleGameMode", "", "在生存和创造之间切换");
    public static final ConfigHotkey FreeCam = ofHotkey("灵魂出窍");
    public static final ConfigHotkey AddToIMBlockerWhiteList = ofHotkey("添加GUI至输入法修复白名单", KeybindSettings.GUI, "在GUI中按下");
    public static final ConfigHotkey AlignWithEnderEye = ofHotkey("对齐末影之眼", "");
    public static final ConfigHotkey CopyMeasureData = ofHotkey("复制测量数据", "");
    public static final ConfigHotkey HideRecipeCategory = ofHotkey("隐藏配方类型", "", KeybindSettings.GUI);
    public static final ConfigHotkey SearchOnMcMod = ofHotkey("在模组百科搜索", KeybindSettings.GUI, "暂未实现");


    // toggle
    public static final ConfigToggle AutoForward = ofToggle("AutoForward");
    public static final ConfigToggle AutoLeft = ofToggle("AutoLeft");
    public static final ConfigToggle AutoBack = ofToggle("AutoBack");
    public static final ConfigToggle AutoRight = ofToggle("AutoRight");
    public static final ConfigToggle AutoJump = ofToggle("AutoJump");
    public static final ConfigToggle AutoSneak = ofToggle("AutoSneak");
    public static final ConfigToggle HoldAttack = ofToggle("ommc.holdAttack");
    public static final ConfigToggle PeriodicAttack = ofToggle("ommc.periodicAttack");
    public static final ConfigToggle FastLeftClick = ofToggle("左键连点", "未观察到效果");
    public static final ConfigToggle HoldUse = ofToggle("ommc.holdUse");
    public static final ConfigToggle PeriodicUse = ofToggle("ommc.periodicUse");
    public static final ConfigToggle FastRightClick = ofToggle("右键连点");
    public static final ConfigToggle FastFlying = ofToggle("FastFlying");
    public static final ConfigToggle GammaOverride = ofToggle("强制夜视");


    // yeets
    public static final ConfigToggle DisableScoreBoard = ofToggle("禁止渲染计分板");
    public static final ConfigToggle DisableNausea = ofToggle("禁用反胃");
    public static final ConfigToggle DisableBlindness = ofToggle("禁用失明");
    public static final ConfigToggle CullEntityRender = ofToggle("CullEntityRender");
    public static final ConfigToggle HideSpecificButtons = ofToggle("隐藏特定按钮", true, "超级秘密设置\n直播设置");


    // debug
    public static final ConfigHotkey Test = ofHotkey("测试", Keyboard.KEY_Y, "仅供测试");


    private static final MainConfig Instance;


    public static final List<ConfigBase<?>> numerical;
    public static final List<ConfigBase<?>> compat;
    public static final List<ConfigHotkey> hotkey;
    public static final List<ConfigToggle> toggle;
    public static final List<ConfigToggle> yeet;


    public static final List<ConfigBase<?>> ALL_VALUES;
    public static final List<ConfigHotkey> ALL_HOTKEYS;
    public static final List<ConfigBase<?>> ALL_CONFIGS;
    public static final List<ConfigTab> configTabs;

    public MainConfig(String name, List<ConfigHotkey> hotkeys, List<?> values, String comment) {
        super(name, hotkeys, values, comment);
    }

    public static MainConfig getInstance() {
        return Instance;
    }

    @Override
    public List<ConfigTab> getConfigTabs() {
        return configTabs;
    }

    @Override
    public GuiScreen getConfigScreen(GuiScreen parentScreen) {
        return new MainConfigScreen(parentScreen);
    }

    static {
        numerical = ImmutableList.of(
            PeriodicAttackInterval,
            PeriodicUseInterval,
            FlySpeedLevel,
            FlySpeedVertical,
            IMBlockerWhiteList,
            FastLeftClickFrequency,
            FastRightClickFrequency,
            HiddenRecipeCategories
        );

        compat = ImmutableList.of(
            IMBlocker,
            ForceASCII,
            FontShadowOverride,
            AsciiFontShadow,
            UnicodeFontShadow
        );

        hotkey = ImmutableList.of(
            OpenWindow,
            OpenModule_Inventory,
            CopyTP,
            ToggleGameMode,
            FreeCam,
            AddToIMBlockerWhiteList,
            AlignWithEnderEye,
            CopyMeasureData,
            HideRecipeCategory,
            SearchOnMcMod
        );

        toggle = ImmutableList.of(
            AutoForward,
            AutoLeft,
            AutoBack,
            AutoRight,
            AutoJump,
            AutoSneak,
            HoldAttack,
            PeriodicAttack,
            FastLeftClick,
            HoldUse,
            PeriodicUse,
            FastRightClick,
            FastFlying,
            GammaOverride
        );

        yeet = ImmutableList.of(
            DisableScoreBoard,
            DisableNausea,
            DisableBlindness,
            CullEntityRender,
            HideSpecificButtons
        );

        ImmutableList.Builder<ConfigBase<?>> valuesBuilder = ImmutableList.builder();
        valuesBuilder.addAll(numerical);
        valuesBuilder.addAll(compat);
        valuesBuilder.addAll(hotkey);
        valuesBuilder.addAll(toggle);
        valuesBuilder.addAll(yeet);
        ALL_CONFIGS = valuesBuilder.build();


        ALL_HOTKEYS = new ArrayList<>();
        ALL_VALUES = new ArrayList<>();

        for (ConfigBase<?> config : ALL_CONFIGS) {
            if (config instanceof ConfigHotkey configHotkey) {
                ALL_HOTKEYS.add(configHotkey);
            } else {
                ALL_VALUES.add(config);
            }
        }


        ImmutableList.Builder<ConfigTab> configTabBuilder = ImmutableList.builder();
        configTabBuilder.add(new ConfigTab("generic", ALL_CONFIGS));
        configTabBuilder.add(new ConfigTab("ommc.numerical", numerical));
        configTabBuilder.add(new ConfigTab("ommc.compat", compat));
        configTabBuilder.add(new ConfigTab("ommc.hotkey", hotkey));
        configTabBuilder.add(new ConfigTab("ommc.toggle", toggle));
        configTabBuilder.add(new ConfigTab("ommc.yeet", yeet));
        configTabs = configTabBuilder.build();

        Instance = new MainConfig(DebrisClient.MOD_NAME + "Main", ALL_HOTKEYS, ALL_VALUES, "一些生电功能");

        Instance.load();
    }
}
