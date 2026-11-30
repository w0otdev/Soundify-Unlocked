package com.soundify.mixin.client.gui;

import com.soundify.feature.gui.GuiSoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Screen.class)
public class ScreenKeyboardSoundMixin {
   @Inject(method = "keyPressed", at = @At("HEAD"))
   private void onKeyPressed(KeyEvent var1, CallbackInfoReturnable<Boolean> var2) {
      if (var1.isEscape() || Minecraft.getInstance().options.keyInventory.matches(var1)) {
         GuiSoundPlayback.isClosedByKey = true;
      }
   }
}
