package com.soundify.mixin.client.combat;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public class MaceSmashSoundMixin {
   @Unique
   private static final SoundPitch soundify$macePitch = new SoundPitch("mace_attack");

   @Inject(method = "playSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZJ)V", at = @At("HEAD"))
   private void onMaceSmashSound(
      double var1, double var3, double var5, SoundEvent var7, SoundSource var8, float var9, float var10, boolean var11, long var12, CallbackInfo var14
   ) {
      if (var7.location().equals(SoundEvents.MACE_SMASH_GROUND.location()) || var7.location().equals(SoundEvents.MACE_SMASH_GROUND_HEAVY.location())) {
         ClientLevel var15 = (ClientLevel)(Object)this;
         float var16 = soundify$macePitch.next(var15.getRandom());
         SoundPlayback.playLocalConfigured(var15, var1, var3, var5, SoundTriggers.get("mace_attack"), var8, 0.65F, var16, var11);
      }
   }
}
