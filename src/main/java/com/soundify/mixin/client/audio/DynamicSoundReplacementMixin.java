package com.soundify.mixin.client.audio;

import com.soundify.sound.replacement.CustomSoundReplacements;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundManager.class)
public abstract class DynamicSoundReplacementMixin {
   @Inject(
      method = "getSoundEvent(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/sounds/WeighedSoundEvents;",
      at = @At("HEAD"),
      cancellable = true
   )
   private void soundify$getDynamicReplacement(Identifier var1, CallbackInfoReturnable<WeighedSoundEvents> var2) {
      if (CustomSoundReplacements.dynamicLookupMayMatch(var1)) {
         WeighedSoundEvents var3 = CustomSoundReplacements.dynamicSoundEvents(var1);
         if (var3 != null) {
            var2.setReturnValue(var3);
         }
      }
   }
}
