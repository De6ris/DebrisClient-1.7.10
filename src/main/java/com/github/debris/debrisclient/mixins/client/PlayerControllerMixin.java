package com.github.debris.debrisclient.mixins.client;

import com.github.debris.debrisclient.feat.BetterQuickMoving;
import com.github.debris.debrisclient.inventory.SlotActionType;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerControllerMP.class)
public class PlayerControllerMixin {
    @Inject(method = "windowClick", at = @At("HEAD"))
    private void onClick(int windowID, int index, int button, int clickType, EntityPlayer clientPlayer, CallbackInfoReturnable<ItemStack> cir) {
        if (clickType == SlotActionType.QUICK_MOVE.ordinal()) {
            BetterQuickMoving.onQuickMove(index, button);
        }
    }
}
