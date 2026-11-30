package com.soundify.mixin.client.item;

import com.soundify.feature.item.elytra.ElytraFlightSoundHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.syncher.EntityDataAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public class ElytraFlightStateMixin {
   @Inject(
      method = "onSyncedDataUpdated",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/sounds/SoundManager;play(Lnet/minecraft/client/resources/sounds/SoundInstance;)Lnet/minecraft/client/sounds/SoundEngine$PlayResult;",
         shift = Shift.BEFORE
      )
   )
   private void soundify$playElytraStartSound(EntityDataAccessor<?> var1, CallbackInfo var2) {
      ElytraFlightSoundHandler.onFallFlyingStarted((LocalPlayer)(Object)this);
   }
}
