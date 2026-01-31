package com.github.debris.debrisclient.feat;

import com.github.debris.debrisclient.config.MainConfig;
import com.github.debris.debrisclient.util.Predicates;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Session;
import net.minecraft.world.World;

public class FreeCam {
    private static boolean STATE = false;

    private static CameraEntity freeCamera = null;

    private static EntityLivingBase cameraCache = null;

    private static float forwardRamped;
    private static float strafeRamped;
    private static float verticalRamped;

    public static void clear(Minecraft client) {
        if (STATE) {
            disable(client);
            STATE = false;
        }
    }

    public static boolean toggle(Minecraft client) {
        if (!Predicates.inGameNoGui(client)) return false;
        if (STATE) {
            disable(client);
        } else {
            enable(client);
        }
        STATE = !STATE;
        return true;
    }

    public static boolean isActive() {
        return STATE;
    }

    public static EntityClientPlayerMP getFreeCamera() {
        if (!STATE) throw new IllegalStateException("getting free camera at wrong state");
        return freeCamera;
    }

    private static void disable(Minecraft client) {
        freeCamera = null;
    }

    private static void enable(Minecraft client) {
        freeCamera = createCamera(client);
    }

    private static CameraEntity createCamera(Minecraft client) {
        CameraEntity camera = new CameraEntity(
            client,
            client.theWorld,
            client.getSession(),
            client.getNetHandler(),
            client.thePlayer.getStatFileWriter()
        );
        camera.noClip = true;

        EntityPlayerSP player = client.thePlayer;

        camera.setLocationAndAngles(player.posX, player.posY, player.posZ, player.rotationYaw, player.rotationPitch);
        camera.prevRotationYaw = camera.rotationYaw;
        camera.prevRotationPitch = camera.rotationPitch;
        camera.setRotationYawHead(camera.rotationYaw);
        camera.renderYawOffset = camera.rotationYaw;

        return camera;
    }

    public static void preRenderWorld(Minecraft client) {
        if (STATE) {
            cameraCache = client.renderViewEntity;
            client.renderViewEntity = freeCamera;
        }
    }

    public static void postRenderWorld(Minecraft client) {
        if (STATE) {
            client.renderViewEntity = cameraCache;
        }
    }

    public static void onTick(Minecraft client) {
        if (!Predicates.inGameNoGui(client)) return;
        if (!STATE) return;
        CameraEntity camera = freeCamera;

        camera.updateLastTickPosition();

        float forward = 0;
        float vertical = 0;
        float strafe = 0;

        GameSettings options = client.gameSettings;
        if (options.keyBindForward.getIsKeyPressed()) {
            forward++;
        }
        if (options.keyBindBack.getIsKeyPressed()) {
            forward--;
        }
        if (options.keyBindLeft.getIsKeyPressed()) {
            strafe++;
        }
        if (options.keyBindRight.getIsKeyPressed()) {
            strafe--;
        }
        if (options.keyBindJump.getIsKeyPressed()) {
            vertical++;
        }
        if (options.keyBindSneak.getIsKeyPressed()) {
            vertical--;
        }

        if (options.keyBindSprint.getIsKeyPressed()) {
            if (forward != 0) camera.setSprinting(true);
        }

        if (forward == 0) camera.setSprinting(false);

        float rampAmount = 0.15f;
        float speed = strafe * strafe + forward * forward;

        if (forward != 0 && strafe != 0) {
            speed = (float) Math.sqrt(speed * 0.6);
        } else {
            speed = 1;
        }

        forwardRamped = getRampedMotion(forwardRamped, forward, rampAmount) / speed;
        verticalRamped = getRampedMotion(verticalRamped, vertical, rampAmount);
        strafeRamped = getRampedMotion(strafeRamped, strafe, rampAmount) / speed;

        forward = camera.isSprinting() ? forwardRamped * 2 : forwardRamped;

        camera.handleMotion(forward, verticalRamped, strafeRamped);
    }

    private static float getRampedMotion(float current, float input, float rampAmount) {
        if (input != 0) {
            if (input < 0) {
                rampAmount *= -1f;
            }

            // Immediately kill the motion when changing direction to the opposite
            if ((input < 0) != (current < 0)) {
                current = 0;
            }

            current = MathHelper.clamp_float(current + rampAmount, -1f, 1f);
        } else {
            current *= 0.5f;
        }

        return current;
    }

    private static class CameraEntity extends EntityClientPlayerMP {

        public CameraEntity(
            Minecraft p_i45064_1_,
            World p_i45064_2_,
            Session p_i45064_3_,
            NetHandlerPlayClient p_i45064_4_,
            StatFileWriter p_i45064_5_
        ) {
            super(p_i45064_1_, p_i45064_2_, p_i45064_3_, p_i45064_4_, p_i45064_5_);
            this.movementInput = new MovementInput();// make safe
        }

        private void updateLastTickPosition() {
            this.lastTickPosX = this.posX;
            this.lastTickPosY = this.posY;
            this.lastTickPosZ = this.posZ;
            this.prevPosX = this.posX;
            this.prevPosY = this.posY;
            this.prevPosZ = this.posZ;
        }

        private void handleMotion(float forward, float up, float strafe) {
            double xFactor = Math.sin(this.rotationYaw * Math.PI / 180D);
            double zFactor = Math.cos(this.rotationYaw * Math.PI / 180D);
            double scale = getMoveSpeed();

            this.motionX = (double) (strafe * zFactor - forward * xFactor) * scale;
            this.motionY = (double) up * scale;
            this.motionZ = (double) (forward * zFactor + strafe * xFactor) * scale;

            this.moveEntity(this.motionX, this.motionY, this.motionZ);

            this.chunkCoordX = (int) Math.floor(this.posX) >> 4;
            this.chunkCoordY = (int) Math.floor(this.posY) >> 4;
            this.chunkCoordZ = (int) Math.floor(this.posZ) >> 4;
        }

        private static double getMoveSpeed() {
            double base = 0.1D;

            if (MainConfig.FastFlying.getBooleanValue()) {
                base = MainConfig.FlySpeedLevel.getDoubleValue();
            }

            return base * 6;
        }
    }
}
