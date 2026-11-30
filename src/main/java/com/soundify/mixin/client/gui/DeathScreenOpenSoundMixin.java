package com.soundify.mixin.client.gui;

import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class DeathScreenOpenSoundMixin {
   @Shadow
   private Screen screen;

   @Inject(method = "setScreen", at = @At("HEAD"))
   private void soundify$playDeathSoundOnDeathScreen(Screen var1, CallbackInfo var2) {
      if (var1 instanceof DeathScreen && !(this.screen instanceof DeathScreen)) {
         this.soundify$playDeathSound();
      }
   }

   @Unique
   private void soundify$playDeathSound() {
      SoundPlayback.playUi(SoundTriggers.get("player_died"), 1.0F, 1.0F);
   }
}
