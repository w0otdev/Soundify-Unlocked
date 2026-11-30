package com.soundify.mixin.client.gui;

import com.soundify.feature.gui.typing.KeyboardSoundHandler;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public class KeyboardDeleteKeyReleaseMixin {
   @Inject(method = "keyPress", at = @At("HEAD"))
   private void soundify$resetDeleteKeyHold(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      if (var4.key() == 42 || var4.key() == 76) {
         if (var3 == 1) {
            KeyboardSoundHandler.pressDeleteKey(var4.hasControlDownWithQuirk());
         } else if (var3 == -1) {
            KeyboardSoundHandler.repeatDeleteKey(var4.hasControlDownWithQuirk());
         } else if (var3 == 0) {
            KeyboardSoundHandler.releaseDeleteKey();
         }
      }
   }
}
