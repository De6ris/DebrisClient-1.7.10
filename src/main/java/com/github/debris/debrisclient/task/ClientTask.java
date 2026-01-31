package com.github.debris.debrisclient.task;


import net.minecraft.client.Minecraft;

public interface ClientTask<T> {
    boolean shouldExecute(Minecraft client);

    T execute(Minecraft client);
}
