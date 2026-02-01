package com.github.debris.debrisclient.mixin;

import com.gtnewhorizon.gtnhmixins.ILateMixinLoader;
import com.gtnewhorizon.gtnhmixins.LateMixin;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@LateMixin
public class LateMixins implements ILateMixinLoader {
    @Override
    public String getMixinConfig() {
        return "mixins.debrisclient.late.json";
    }

    @Override
    public @NotNull List<String> getMixins(Set<String> loadedMods) {
        List<String> mixins = new ArrayList<>();

        for (Mixins mixin : Mixins.values()) {
            if (mixin.shouldApply(loadedMods)) {
                mixin.register(mixins);
            }
        }

        return mixins;
    }
}
