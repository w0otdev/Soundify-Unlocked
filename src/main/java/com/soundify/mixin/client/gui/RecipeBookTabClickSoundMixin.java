package com.soundify.mixin.client.gui;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.recipebook.RecipeBookTabButton;
import net.minecraft.client.sounds.SoundManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractWidget.class)
public abstract class RecipeBookTabClickSoundMixin {
   @Inject(method = "playDownSound", at = @At("HEAD"), cancellable = true)
   private void soundify$playRecipeBookTabClick(SoundManager var1, CallbackInfo var2) {
      if ((Object)this instanceof RecipeBookTabButton) {
         SoundPlayback.playUiConfigured("tab_click", SoundPlayback.applyConfiguredPitch("tab_click", 1.0F), 0.6F);
         var2.cancel();
      }
   }
}
