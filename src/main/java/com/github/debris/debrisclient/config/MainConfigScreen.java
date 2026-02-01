package com.github.debris.debrisclient.config;

import com.github.debris.debrisclient.feat.HideRecipeCategory;
import com.google.common.collect.ImmutableSet;
import cpw.mods.fml.client.IModGuiFactory;
import fi.dy.masa.malilib.gui.screen.DefaultConfigScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

import java.util.Set;

public class MainConfigScreen extends DefaultConfigScreen implements IModGuiFactory {
    public MainConfigScreen() {
        this(null);
    }

    public MainConfigScreen(GuiScreen parent) {
        super(parent, MainConfig.getInstance());
    }

    @Override
    public void onGuiClosed() {
        HideRecipeCategory.refresh();
        super.onGuiClosed();
    }

    @Override
    public void initialize(Minecraft client) {

    }

    @Override
    public Class<? extends GuiScreen> mainConfigGuiClass() {
        return MainConfigScreen.class;
    }

    @Override
    public Set<RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return ImmutableSet.of();
    }

    @Override
    public RuntimeOptionGuiHandler getHandlerFor(RuntimeOptionCategoryElement element) {
        return null;
    }
}
