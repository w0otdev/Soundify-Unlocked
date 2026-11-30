package com.soundify.mixin.client.audio;

import com.soundify.sound.DirectionalSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundEngine.class)
public abstract class SoundDirectionEngineMixin {
   @Inject(method = "play(Lnet/minecraft/client/resources/sounds/SoundInstance;)Lnet/minecraft/client/sounds/SoundEngine$PlayResult;", at = @At("HEAD"))
   private void soundify$applyDirection(SoundInstance var1, CallbackInfoReturnable<PlayResult> var2) {
      if (var1 instanceof DirectionalSoundInstance var3) {
         var3.soundify$applyDirection();
      }
   }
}
