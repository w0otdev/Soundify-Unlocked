package com.soundify.sound.trigger;

import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public final class PotionEffectSoundResolver {
   private static final int TICKS_PER_SECOND = 20;
   private static final List<PotionEffectSoundResolver.EffectSoundRule> EFFECT_SOUNDS = List.of(
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.POISON, "poison"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.HUNGER, "hunger"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.WITHER, "player_died"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.SPEED, "speed"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.JUMP_BOOST, "leaping"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.SLOW_FALLING, "slow_falling"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.WEAKNESS, "weakness"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.SLOWNESS, "slowness"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.MINING_FATIGUE, "mining_fatigue"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.INVISIBILITY, "invisibility"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.ABSORPTION, "absorption"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.REGENERATION, "regen"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.RESISTANCE, "resistance"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.STRENGTH, "strength"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.FIRE_RESISTANCE, "fire_resistance"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.NIGHT_VISION, "nightvision"),
      new PotionEffectSoundResolver.EffectSoundRule(MobEffects.WATER_BREATHING, "water_breathing")
   );

   private PotionEffectSoundResolver() {
   }

   private static boolean hasDecimalSecondDuration(MobEffectInstance var0) {
      int var1 = var0.getDuration();
      return var1 > 0 && var1 % 20 != 0;
   }

   public static SoundEvent resolve(MobEffectInstance var0) {
      return hasDecimalSecondDuration(var0) && !var0.getEffect().is(MobEffects.POISON) ? null : resolve(var0.getEffect());
   }

   public static SoundEvent resolve(Holder<MobEffect> var0) {
      for (PotionEffectSoundResolver.EffectSoundRule var2 : EFFECT_SOUNDS) {
         if (var0.is(var2.effect())) {
            return SoundTriggers.get(var2.soundId());
         }
      }

      return null;
   }

   private record EffectSoundRule(Holder<MobEffect> effect, String soundId) {
   }
}
