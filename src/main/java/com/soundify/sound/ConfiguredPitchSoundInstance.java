package com.soundify.sound;

import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

public final class ConfiguredPitchSoundInstance extends SimpleSoundInstance implements ConfiguredPitchSound {
   public static ConfiguredPitchSoundInstance forConfiguredUi(SoundEvent var0, float var1, float var2) {
      return new ConfiguredPitchSoundInstance(var0, var1, var2);
   }

   private ConfiguredPitchSoundInstance(SoundEvent var1, float var2, float var3) {
      super(var1.location(), SoundSource.UI, var3, var2, SoundInstance.createUnseededRandom(), false, 0, Attenuation.NONE, 0.0, 0.0, 0.0, true);
   }

   public ConfiguredPitchSoundInstance(SoundEvent var1, SoundSource var2, float var3, float var4, RandomSource var5, double var6, double var8, double var10) {
      super(var1, var2, var3, var4, var5, var6, var8, var10);
   }
}
