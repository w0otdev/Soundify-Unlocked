package com.soundify.mixin.client.gui;

import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.screens.recipebook.RecipeBookTabButton;
import net.minecraft.client.gui.screens.recipebook.RecipeButton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractWidget.class)
public abstract class WidgetHoverSoundMixin {
   @Shadow
   public boolean active;
   @Unique
   private boolean soundify$wasHovered = false;
   @Shadow
   public boolean visible;

   @Unique
   private boolean soundify$isRecipeBookWidget() {
      Object var1 = this;
      return var1 instanceof RecipeButton || var1 instanceof RecipeBookTabButton || var1 instanceof ImageButton;
   }

   @Shadow
   public abstract boolean isHovered();

   @Inject(method = "extractRenderState", at = @At("HEAD"))
   private void onRender(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      boolean var6 = this.isHovered();
      if (this.visible && this.active && var6 && !this.soundify$wasHovered) {
         if (this.soundify$isRecipeBookWidget()) {
            this.soundify$wasHovered = var6;
            return;
         }

         SoundPlayback.playUi(SoundTriggers.get("button_hover"), 1.0F, 1.0F);
      }

      this.soundify$wasHovered = var6;
   }
}
