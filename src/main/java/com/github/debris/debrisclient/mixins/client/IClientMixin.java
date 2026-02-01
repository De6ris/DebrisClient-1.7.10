package com.github.debris.debrisclient.mixins.client;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Minecraft.class)
public interface IClientMixin {
    @Invoker("func_147116_af")
    void dc$attack();

    @Invoker("func_147121_ag")
    void dc$use();
}
