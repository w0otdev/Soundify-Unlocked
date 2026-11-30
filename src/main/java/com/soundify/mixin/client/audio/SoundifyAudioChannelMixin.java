package com.soundify.mixin.client.audio;

import com.mojang.blaze3d.audio.Channel;
import com.soundify.sound.audio.ReverbAcoustics;
import com.soundify.sound.audio.SoundifyAudioChannel;
import com.soundify.sound.audio.SoundifyAudioEffects;
import org.lwjgl.openal.AL;
import org.lwjgl.openal.AL10;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Channel.class)
public abstract class SoundifyAudioChannelMixin implements SoundifyAudioChannel {
   @Unique
   private float soundify$basePitch = 1.0F;
   @Unique
   private float soundify$underwaterAmount;
   @Unique
   private float soundify$underwaterPitchMultiplier = 1.0F;
   @Unique
   private static final float SOUNDIFY_AUDIO_EPSILON = 0.001F;
   @Shadow
   @Final
   private int source;
   @Unique
   private float soundify$reverbAmount;
   @Unique
   private float soundify$underwaterBassReverbAmount;
   @Unique
   private ReverbAcoustics.Frame soundify$reverb = ReverbAcoustics.Frame.DEFAULT;

   @Inject(method = "linearAttenuation", at = @At("TAIL"))
   private void soundify$enableStereoSpatialization(float var1, CallbackInfo var2) {
      this.soundify$setSpatialization(1);
   }

   @Inject(method = "destroy", at = @At("HEAD"))
   private void soundify$clearAudioEnvironmentOnDestroy(CallbackInfo var1) {
      this.soundify$clearAudioEnvironment();
   }

   @Unique
   private void soundify$clearAudioEnvironment() {
      this.soundify$underwaterAmount = 0.0F;
      this.soundify$reverb = ReverbAcoustics.Frame.DEFAULT;
      this.soundify$reverbAmount = 0.0F;
      this.soundify$underwaterBassReverbAmount = 0.0F;
      this.soundify$underwaterPitchMultiplier = 1.0F;
      SoundifyAudioEffects.clearSource(this.source);
      this.soundify$applyPitch();
   }

   @Unique
   private void soundify$applyPitch() {
      AL10.alSourcef(this.source, 4099, Math.max(0.05F, this.soundify$basePitch * this.soundify$underwaterPitchMultiplier));
   }

   @Inject(method = "play", at = @At("HEAD"))
   private void soundify$applyAudioEnvironmentOnPlay(CallbackInfo var1) {
      SoundifyAudioEffects.applyToSource(
         this.source, this.soundify$underwaterAmount, this.soundify$reverbAmount, this.soundify$underwaterBassReverbAmount, this.soundify$reverb
      );
      this.soundify$applyPitch();
   }

   @Inject(method = "setPitch", at = @At("TAIL"))
   private void soundify$applyUnderwaterPitch(float var1, CallbackInfo var2) {
      this.soundify$basePitch = var1;
      this.soundify$applyPitch();
   }

   @Inject(method = "stop", at = @At("HEAD"))
   private void soundify$clearAudioEnvironmentOnStop(CallbackInfo var1) {
      this.soundify$clearAudioEnvironment();
   }

   @Inject(method = "disableAttenuation", at = @At("TAIL"))
   private void soundify$restoreAutomaticSpatialization(CallbackInfo var1) {
      this.soundify$setSpatialization(2);
   }

   @Override
   public void soundify$setAudioEnvironment(float var1, float var2, float var3, float var4, ReverbAcoustics.Frame var5) {
      if (!(Math.abs(this.soundify$underwaterAmount - var1) < 0.001F)
         || !(Math.abs(this.soundify$reverbAmount - var2) < 0.001F)
         || !(Math.abs(this.soundify$underwaterBassReverbAmount - var3) < 0.001F)
         || !(Math.abs(this.soundify$underwaterPitchMultiplier - var4) < 0.001F)
         || !this.soundify$reverb.equals(var5)) {
         this.soundify$underwaterAmount = var1;
         this.soundify$reverb = var5;
         this.soundify$reverbAmount = var2;
         this.soundify$underwaterBassReverbAmount = var3;
         this.soundify$underwaterPitchMultiplier = var4;
         SoundifyAudioEffects.applyToSource(this.source, var1, var2, var3, var5);
         this.soundify$applyPitch();
      }
   }

   @Unique
   private void soundify$setSpatialization(int var1) {
      if (AL.getCapabilities() != null && AL.getCapabilities().AL_SOFT_source_spatialize) {
         AL10.alSourcei(this.source, 4628, var1);
      }
   }
}
