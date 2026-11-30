package com.soundify.mixin.client.effects;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.PotionEffectSoundResolver;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class PotionEffectApplySoundMixin {
   @Unique
   private static final int soundify$JOIN_EFFECT_GRACE_TICKS = 40;
   @Unique
   private Set<Holder<MobEffect>> soundify$activeSoundEffects = new HashSet<>();
   @Unique
   private Set<Holder<MobEffect>> soundify$pendingEffects = new HashSet<>();
   @Unique
   private static final int soundify$BEACON_EFFECT_MAX_DURATION_TICKS = 400;
   @Unique
   private boolean soundify$effectSoundScheduled = false;
   @Unique
   private static final SoundPitch soundify$potionPitch = new SoundPitch(0.9F, 1.1F);

   @Inject(method = "removeEffectNoUpdate", at = @At("RETURN"))
   private void soundify$removeEffectNoUpdate(Holder<MobEffect> var1, CallbackInfoReturnable<MobEffectInstance> var2) {
      if ((Object)this instanceof Player) {
         if (var2.getReturnValue() != null) {
            this.soundify$forgetActiveEffect(var1);
         }
      }
   }

   @Unique
   private void soundify$playPotionSound(Holder<MobEffect> var1, Player var2) {
      SoundEvent var3 = PotionEffectSoundResolver.resolve(var1);
      if (var3 != null) {
         float var4 = soundify$potionPitch.nextForSound(var3.location().toString(), var2.level().getRandom());
         SoundPlayback.playOnPlayerConfigured(var2, var3, 1.0F, var4);
      }
   }

   @Inject(method = "onEffectsRemoved", at = @At("HEAD"))
   private void soundify$onEffectsRemoved(Collection<MobEffectInstance> var1, CallbackInfo var2) {
      if ((Object)this instanceof Player) {
         for (MobEffectInstance var4 : var1) {
            this.soundify$forgetActiveEffect(var4.getEffect());
         }
      }
   }

   @Unique
   private boolean soundify$shouldTrackEffect(Player var1, MobEffectInstance var2) {
      Holder var3 = var2.getEffect();
      if (var2.getDuration() > 12000) {
         return false;
      } else {
         return var1.getAbilities().instabuild && var3.is(MobEffects.WITHER) ? false : PotionEffectSoundResolver.resolve(var2) != null;
      }
   }

   @Inject(method = "onEffectUpdated", at = @At("HEAD"))
   private void soundify$onEffectUpdated(MobEffectInstance var1, boolean var2, Entity var3, CallbackInfo var4) {
      if ((Object)this instanceof Player) {
         if (this.soundify$activeSoundEffects == null) {
            this.soundify$activeSoundEffects = new HashSet<>();
         }

         this.soundify$activeSoundEffects.add(var1.getEffect());
      }
   }

   @Unique
   private void soundify$schedulePendingEffects() {
      if (!this.soundify$effectSoundScheduled) {
         this.soundify$effectSoundScheduled = true;
         Minecraft.getInstance().schedule(this::soundify$processPendingEffects);
      }
   }

   @Unique
   private void soundify$processPendingEffects() {
      this.soundify$effectSoundScheduled = false;
      LivingEntity var1 = (LivingEntity)(Object)this;
      if (!(var1 instanceof Player var2)) {
         if (this.soundify$pendingEffects != null) {
            this.soundify$pendingEffects.clear();
         }
      } else {
         Holder var3 = null;
         if (this.soundify$containsEffect(MobEffects.RESISTANCE)) {
            var3 = MobEffects.RESISTANCE;
         } else if (this.soundify$containsEffect(MobEffects.ABSORPTION)) {
            var3 = MobEffects.ABSORPTION;
         } else if (this.soundify$pendingEffects != null) {
            var var4 = this.soundify$pendingEffects.iterator();
            if (var4.hasNext()) {
               var3 = (Holder)var4.next();
            }
         }

         if (var3 != null) {
            this.soundify$playPotionSound(var3, var2);
         }

         if (this.soundify$pendingEffects != null) {
            this.soundify$pendingEffects.clear();
         }
      }
   }

   @Unique
   private void soundify$forgetActiveEffect(Holder<MobEffect> var1) {
      if (this.soundify$activeSoundEffects != null) {
         this.soundify$activeSoundEffects.removeIf(var1x -> var1x.is(var1));
      }

      if (this.soundify$pendingEffects != null) {
         this.soundify$pendingEffects.removeIf(var1x -> var1x.is(var1));
      }
   }

   @Unique
   private void soundify$queueEffectSound(MobEffectInstance var1) {
      LivingEntity var2 = (LivingEntity)(Object)this;
      if (var2 instanceof Player var3) {
         if (var2.level().isClientSide() && var3 == Minecraft.getInstance().player) {
            if (var3.tickCount >= 40) {
               if (this.soundify$shouldTrackEffect(var3, var1)) {
                  if (this.soundify$activeSoundEffects == null) {
                     this.soundify$activeSoundEffects = new HashSet<>();
                  }

                  if (this.soundify$pendingEffects == null) {
                     this.soundify$pendingEffects = new HashSet<>();
                  }

                  Holder var4 = var1.getEffect();
                  if (this.soundify$isBeaconEffect(var1)) {
                     this.soundify$activeSoundEffects.add(var4);
                  } else if (this.soundify$activeSoundEffects.add(var4)) {
                     this.soundify$pendingEffects.add(var4);
                     this.soundify$schedulePendingEffects();
                  }
               }
            }
         }
      }
   }

   @Unique
   private boolean soundify$isBeaconEffect(MobEffectInstance var1) {
      return var1.isAmbient() && var1.isVisible() && var1.getDuration() <= 400;
   }

   @Inject(method = "onEffectAdded", at = @At("HEAD"))
   private void soundify$onEffectAdded(MobEffectInstance var1, Entity var2, CallbackInfo var3) {
      if ((Object)this instanceof Player) {
         this.soundify$queueEffectSound(var1);
      }
   }

   @Unique
   private boolean soundify$containsEffect(Holder<MobEffect> var1) {
      if (this.soundify$pendingEffects == null) {
         return false;
      }

      for (Holder var3 : this.soundify$pendingEffects) {
         if (var3.is(var1)) {
            return true;
         }
      }

      return false;
   }
}
