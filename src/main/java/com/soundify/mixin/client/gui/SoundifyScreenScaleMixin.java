package com.soundify.mixin.client.gui;

import com.soundify.ui.UiScale;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class SoundifyScreenScaleMixin {
   @Inject(method = "setScreen", at = @At("TAIL"))
   private void soundify$refreshScreenScale(Screen var1, CallbackInfo var2) {
      UiScale.refresh();
   }
}
