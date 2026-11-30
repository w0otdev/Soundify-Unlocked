package com.soundify.mixin.client.audio;

import com.soundify.config.SoundifyConfig;
import com.soundify.sound.ConfiguredPitchSound;
import com.soundify.sound.catalog.CustomSounds;
import com.soundify.sound.replacement.CustomSoundReplacements;
import com.soundify.ui.config.PreviewSound;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractSoundInstance.class)
public abstract class ConfiguredSoundPitchMixin {
   @Unique
   private boolean soundify$pitchMultiplierSampled;
   @Unique
   private float soundify$pitchMultiplier = 1.0F;

   @Inject(method = "getPitch", at = @At("RETURN"), cancellable = true)
   private void soundify$applyPitchConfig(CallbackInfoReturnable<Float> var1) {
      AbstractSoundInstance var2 = (AbstractSoundInstance)(Object)this;
      if (var2.getIdentifier() != null) {
         if (!(var2 instanceof PreviewSound) && !(var2 instanceof ConfiguredPitchSound)) {
            if (!this.soundify$pitchMultiplierSampled) {
               String var3 = CustomSoundReplacements.volumeSoundId(var2.getIdentifier());
               if (!CustomSounds.contains(var3)) {
                  return;
               }

               this.soundify$pitchMultiplier = SoundifyConfig.get().samplePitchMultiplier(var3);
               this.soundify$pitchMultiplierSampled = true;
            }

            var1.setReturnValue((Float)var1.getReturnValue() * this.soundify$pitchMultiplier);
         }
      }
   }
}
