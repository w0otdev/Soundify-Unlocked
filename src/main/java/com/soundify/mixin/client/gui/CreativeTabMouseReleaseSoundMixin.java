package com.soundify.mixin.client.gui;

import com.soundify.feature.gui.CreativeTabSoundState;
import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class CreativeTabMouseReleaseSoundMixin {
   @Inject(method = "onButton", at = @At("RETURN"))
   private void soundify$playCreativeTabSoundOnRelease(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      if (var4 == 0) {
         boolean var6 = CreativeTabSoundState.isMouseDownInCreative();
         boolean var7 = CreativeTabSoundState.consumePendingReleaseSound();
         CreativeTabSoundState.clearMouseDown();
         if (var6 && var7) {
            if (Minecraft.getInstance().gui.screen() instanceof CreativeModeInventoryScreen) {
               SoundPlayback.playUiConfigured("tab_click", SoundPlayback.applyConfiguredPitch("tab_click", 1.0F), 0.6F);
            }
         }
      }
   }

   @Inject(method = "onButton", at = @At("HEAD"))
   private void soundify$captureCreativeMousePress(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      if (var4 == 1) {
         CreativeTabSoundState.setMouseDownInCreative(Minecraft.getInstance().gui.screen() instanceof CreativeModeInventoryScreen);
      }
   }
}
