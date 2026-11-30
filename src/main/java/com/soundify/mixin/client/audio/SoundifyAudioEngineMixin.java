package com.soundify.mixin.client.audio;

import com.soundify.client.performance.SoundifyPerformanceMetrics;
import com.soundify.sound.audio.ReverbAcoustics;
import com.soundify.sound.audio.SoundifyAudioChannel;
import com.soundify.sound.audio.SoundifyAudioEffects;
import java.util.ConcurrentModificationException;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.ChannelAccess;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.ChannelAccess.ChannelHandle;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundEngine.class)
public abstract class SoundifyAudioEngineMixin {
   @Unique
   private ClientLevel soundify$lastLevel;
   @Unique
   private boolean soundify$effectsApplied;
   @Shadow
   @Final
   private Map<SoundInstance, ChannelHandle> instanceToChannel;
   @Final
   @Shadow
   private ChannelAccess channelAccess;
   @Unique
   private final Map<SoundInstance, SoundifyAudioEngineMixin.AppliedEnvironment> soundify$lastEnvironments = new IdentityHashMap<>();
   @Unique
   private long soundify$metricsTickStarted;

   @Inject(method = "tick", at = @At("RETURN"))
   private void soundify$finishMetricsTick(boolean var1, CallbackInfo var2) {
      SoundifyPerformanceMetrics.recordSoundEngineTick(this.soundify$metricsTickStarted);
      this.soundify$metricsTickStarted = 0L;
   }

   @Unique
   private void soundify$applyEnvironment(SoundInstance var1, ChannelHandle var2, SoundifyAudioEffects.EnvironmentSnapshot var3) {
      float var4 = SoundifyAudioEffects.underwaterAmount(var1, var3);
      float var5 = SoundifyAudioEffects.wideReverbAmount(var1, var3);
      float var6 = SoundifyAudioEffects.underwaterBassReverbAmount(var1, var3);
      float var7 = SoundifyAudioEffects.underwaterPitchMultiplier(var1, var3);
      SoundifyAudioEngineMixin.AppliedEnvironment var8 = this.soundify$lastEnvironments.get(var1);
      if (var8 == null || var8.channel() != var2 || !var8.reverb().equals(var3.reverb()) || !var8.matches(var4, var5, var6, var7)) {
         this.soundify$lastEnvironments.put(var1, new SoundifyAudioEngineMixin.AppliedEnvironment(var2, var4, var5, var6, var7, var3.reverb()));
         var2.execute(var5x -> ((SoundifyAudioChannel)var5x).soundify$setAudioEnvironment(var4, var5, var6, var7, var3.reverb()));
      }
   }

   @Inject(method = "play(Lnet/minecraft/client/resources/sounds/SoundInstance;)Lnet/minecraft/client/sounds/SoundEngine$PlayResult;", at = @At("RETURN"))
   private void soundify$recordSoundInstance(SoundInstance var1, CallbackInfoReturnable<PlayResult> var2) {
      if (var2.getReturnValue() != PlayResult.NOT_STARTED) {
         SoundifyPerformanceMetrics.recordSoundInstance();
         ChannelHandle var3 = this.instanceToChannel.get(var1);
         if (var3 != null && SoundifyAudioEffects.effectsConfigured()) {
            SoundifyAudioEffects.EnvironmentSnapshot var4 = SoundifyAudioEffects.capture();
            this.soundify$effectsApplied = var4.effectsEnabled();
            this.soundify$applyEnvironment(var1, var3, var4);
         }
      }
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void soundify$startMetricsTick(boolean var1, CallbackInfo var2) {
      this.soundify$metricsTickStarted = SoundifyPerformanceMetrics.startTimer();
   }

   @Inject(method = {"reload", "destroy"}, at = @At("HEAD"))
   private void soundify$resetAudioEffects(CallbackInfo var1) {
      SoundifyAudioEffects.resetEnvironment();
      this.soundify$effectsApplied = false;
      this.soundify$lastEnvironments.clear();
      this.channelAccess.executeOnChannels(var0 -> {
         var0.forEach(var0x -> ((SoundifyAudioChannel)var0x).soundify$setAudioEnvironment(0.0F, 0.0F, 0.0F, 1.0F, ReverbAcoustics.Frame.DEFAULT));
         SoundifyAudioEffects.reset();
      });
   }

   @Inject(method = "tick", at = @At("TAIL"))
   private void soundify$updateAudioEnvironment(boolean var1, CallbackInfo var2) {
      ClientLevel var3 = Minecraft.getInstance().level;
      if (var3 != this.soundify$lastLevel) {
         this.soundify$lastLevel = var3;
         this.soundify$effectsApplied = false;
         this.soundify$lastEnvironments.clear();
         SoundifyAudioEffects.resetEnvironment();
         this.channelAccess.executeOnChannels(var0 -> {
            var0.forEach(var0x -> ((SoundifyAudioChannel)var0x).soundify$setAudioEnvironment(0.0F, 0.0F, 0.0F, 1.0F, ReverbAcoustics.Frame.DEFAULT));
            SoundifyAudioEffects.reset();
         });
      }

      if (!var1) {
         boolean var4 = SoundifyAudioEffects.effectsConfigured();
         if (this.instanceToChannel.isEmpty()) {
            if (!var4) {
               this.soundify$effectsApplied = false;
               this.soundify$lastEnvironments.clear();
            }
         } else if (var4 || this.soundify$effectsApplied) {
            SoundifyAudioEffects.EnvironmentSnapshot var5 = SoundifyAudioEffects.capture();
            this.soundify$effectsApplied = var5.effectsEnabled();

            try {
               for (Entry var7 : this.instanceToChannel.entrySet()) {
                  if (this.instanceToChannel.get(var7.getKey()) == var7.getValue()) {
                     this.soundify$applyEnvironment((SoundInstance)var7.getKey(), (ChannelHandle)var7.getValue(), var5);
                  }
               }
            } catch (ConcurrentModificationException var9) {
               this.soundify$lastEnvironments.clear();
               return;
            }

            if (!var5.effectsEnabled()) {
               this.soundify$lastEnvironments.clear();
            } else {
               try {
                  this.soundify$lastEnvironments.keySet().retainAll(this.instanceToChannel.keySet());
               } catch (ConcurrentModificationException var8) {
                  this.soundify$lastEnvironments.clear();
               }
            }
         }
      }
   }

   @Unique
   private record AppliedEnvironment(
      ChannelHandle channel,
      float underwaterAmount,
      float reverbAmount,
      float underwaterBassReverbAmount,
      float underwaterPitchMultiplier,
      ReverbAcoustics.Frame reverb
   ) {
      private boolean matches(float var1, float var2, float var3, float var4) {
         return Math.abs(this.underwaterAmount - var1) < 0.001F
            && Math.abs(this.reverbAmount - var2) < 0.001F
            && Math.abs(this.underwaterBassReverbAmount - var3) < 0.001F
            && Math.abs(this.underwaterPitchMultiplier - var4) < 0.001F;
      }
   }
}
