package com.github.debris.debrisclient.modmixins.nei;

import codechicken.nei.Button;
import codechicken.nei.NEIClientUtils;
import codechicken.nei.recipe.GuiRecipe;
import com.github.debris.debrisclient.feat.HideRecipeCategory;
import fi.dy.masa.malilib.gui.DrawContext;
import fi.dy.masa.malilib.render.RenderUtils;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Container;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = GuiRecipe.class, remap = false)
public abstract class GuiRecipeMixin extends GuiContainer {
    @Shadow(remap = false)
    private GuiButton nextpage;

    @Shadow(remap = false)
    public abstract String getHandlerName();

    @Unique
    private static final Button hideCategory = new Button("隐") {
        @Override
        public boolean onButtonPress(boolean rightclick) {
            return true;// dummy
        }
    };

    public GuiRecipeMixin(Container p_i1072_1_) {
        super(p_i1072_1_);
    }

    @Inject(method = "initGui", at = @At("RETURN"), remap = true)
    private void onInitGui(CallbackInfo ci) {
        hideCategory.w = 12;
        hideCategory.h = 12;
        hideCategory.x = this.nextpage.xPosition - 13;
        hideCategory.y = this.guiTop + 17;
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true, remap = true)
    private void onClick(int mousex, int mousey, int button, CallbackInfo ci) {
        if (button == 0 && hideCategory.contains(mousex, mousey)) {
            NEIClientUtils.playClickSound();
            HideRecipeCategory.toggle(this.getHandlerName());
            ci.cancel();
        }
    }

    @Inject(method = "drawJEITabs", at = @At("RETURN"), remap = false)
    private void onRender(int mouseX, int mouseY, CallbackInfo ci) {
        hideCategory.draw(mouseX, mouseY);
        if (hideCategory.contains(mouseX, mouseY)) {
            RenderUtils.drawCreativeTabHoveringText(
                HideRecipeCategory.getTooltip(this.getHandlerName()), mouseX, mouseY, new DrawContext()
            );
        }
    }
}
