package com.soundify.mixin.client.gui;

import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.client.gui.components.toasts.AdvancementToast;
import net.minecraft.sounds.SoundEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AdvancementToast.class)
public abstract class AdvancementToastSoundMixin {
   @Final
   @Shadow
   private AdvancementHolder advancement;

   @Inject(method = "getSoundEvent", at = @At("RETURN"), cancellable = true)
   private void soundify$greenAdvancementSound(CallbackInfoReturnable<SoundEvent> var1) {
      if (var1.getReturnValue() == null) {
         DisplayInfo var2 = this.advancement.value().display().orElse(null);
         if (var2 != null && (var2.type() == AdvancementType.TASK || var2.type() == AdvancementType.GOAL)) {
            var1.setReturnValue(SoundTriggers.get("advancement"));
         }
      }
   }
}
