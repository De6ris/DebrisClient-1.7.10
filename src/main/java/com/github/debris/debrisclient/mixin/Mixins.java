package com.github.debris.debrisclient.mixin;

import com.google.common.collect.ImmutableList;

import java.util.List;
import java.util.Set;

public enum Mixins {
    WAILA("Waila", ImmutableList.of("waila.RayTracingMixin")),
    XAERO_MINI(
        "XaeroMinimap",
        ImmutableList.of(
            "xaerominimap.GuiAddWaypointMixin",
            "xaerominimap.MinimapFBORendererMixin",
            "xaerominimap.MinimapRendererMixin",
            "xaerominimap.MinimapSafeModeRendererMixin",
            "xaerominimap.WaypointsIngameRendererMixin"
        )
    ),
    XAERO_WORLD(
        "XaeroWorldMap",
        ImmutableList.of(
            "xaeroworldmap.GuiMapMixin"
        )
    );


    private final String modId;
    private final List<String> mixins;

    Mixins(String modId, List<String> mixins) {
        this.modId = modId;
        this.mixins = mixins;
    }

    public boolean shouldApply(Set<String> loadedMods) {
        return loadedMods.contains(this.modId);
    }

    public void register(List<String> list) {
        list.addAll(this.mixins);
    }
}
