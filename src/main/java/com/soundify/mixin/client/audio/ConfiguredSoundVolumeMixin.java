package com.soundify.mixin.client.audio;

import com.soundify.config.SoundifyConfig;
import com.soundify.sound.catalog.CustomSounds;
import com.soundify.sound.replacement.CustomSoundReplacements;
import com.soundify.ui.config.PreviewSound;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractSoundInstance.class)
public abstract class ConfiguredSoundVolumeMixin {
   @Inject(method = "getVolume", at = @At("RETURN"), cancellable = true)
   private void soundify$applyVolumeConfig(CallbackInfoReturnable<Float> var1) {
      AbstractSoundInstance var2 = (AbstractSoundInstance)(Object)this;
      if (var2.getIdentifier() != null) {
         if (var2 instanceof PreviewSound) {
            return;
         }

         float var3 = (Float)var1.getReturnValue();
         String var4 = CustomSoundReplacements.volumeSoundId(var2.getIdentifier());
         if (!CustomSounds.contains(var4)) {
            return;
         }

         float var5 = SoundifyConfig.get().getVolumeMultiplier(var4);
         var1.setReturnValue(var3 * var5);
      }
   }
}
