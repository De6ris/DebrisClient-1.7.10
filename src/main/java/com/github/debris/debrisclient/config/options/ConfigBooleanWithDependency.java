package com.github.debris.debrisclient.config.options;

import fi.dy.masa.malilib.config.options.ConfigBoolean;
import fi.dy.masa.malilib.util.Color4f;
import fi.dy.masa.malilib.util.Platform;

public class ConfigBooleanWithDependency extends ConfigBoolean {
    private final String modId;

    public ConfigBooleanWithDependency(String name, String modId, String comment) {
        super(name, comment);
        this.modId = modId;
    }

    @Override
    public Color4f getDisplayColor() {
        return this.getBooleanValue() && !Platform.hasMod(this.modId) ? Color4f.fromColor(0xFFFF0000) : super.getDisplayColor();
    }
}
