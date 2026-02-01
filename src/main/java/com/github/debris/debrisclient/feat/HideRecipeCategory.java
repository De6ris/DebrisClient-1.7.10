package com.github.debris.debrisclient.feat;

import codechicken.nei.NEIClientConfig;
import com.github.debris.debrisclient.config.MainConfig;

import java.util.List;

public class HideRecipeCategory {
    public static void overwrite(List<String> list) {
        NEIClientConfig.hiddenHandlers.clear();
        NEIClientConfig.hiddenHandlers.addAll(list);
    }

    public static void refresh() {
        List<String> list = MainConfig.HiddenRecipeCategories.getStringListValue();
        if (list.isEmpty()) return;
        overwrite(list);
    }

    public static void toggle(String name) {
        List<String> list = MainConfig.HiddenRecipeCategories.getStringListValue();
        if (list.contains(name)) {
            list.remove(name);
        } else {
            list.add(name);
        }
        overwrite(list);
    }

    public static String getTooltip(String name) {
        if (MainConfig.HiddenRecipeCategories.getStringListValue().contains(name)) {
            return "将隐藏该配方类型.再次点击取消";
        } else {
            return "点击隐藏该配方类型";
        }
    }
}
