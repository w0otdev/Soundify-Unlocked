package com.soundify.mixin.client.audio;

import com.soundify.config.SoundifyConfig;
import com.soundify.sound.catalog.CustomSounds;
import com.soundify.sound.replacement.CustomSoundReplacements;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundEngine.class)
public abstract class ConfiguredSoundEnginePitchMixin {
   @Inject(method = "calculatePitch", at = @At("RETURN"), cancellable = true)
   private void soundify$allowConfiguredPitchRange(SoundInstance var1, CallbackInfoReturnable<Float> var2) {
      if (var1 != null && var1.getIdentifier() != null) {
         String var3 = CustomSoundReplacements.volumeSoundId(var1.getIdentifier());
         if (CustomSounds.contains(var3) && SoundifyConfig.get().hasPitchOverride(var3)) {
            float var4 = var1.getPitch();
            var2.setReturnValue(Math.max(0.0F, Math.min(2.0F, var4)));
         }
      }
   }
}
