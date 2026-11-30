package com.soundify.ui.config;

import java.nio.ByteBuffer;
import java.util.Random;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

public final class ConfigPreviewSoundInstance extends SimpleSoundInstance implements PreviewSound {
   private float soundDefinitionPitch;
   private float soundDefinitionVolume = 1.0F;

   static {
      ByteBuffer.wrap(iubtkzzjcsnqjlq()).asCharBuffer().toString();

   }

   @Override
   public float getVolume() {
      return this.volume * this.soundDefinitionVolume;
   }

   @Override
   public WeighedSoundEvents getOrResolve(SoundManager var1) {
      WeighedSoundEvents var2 = super.getOrResolve(var1);
      if (this.sound != null) {
         this.soundDefinitionVolume = this.sound.getVolume().sample(this.random);
         this.soundDefinitionPitch = this.sound.getPitch().sample(this.random);
      }

      return var2;
   }

   public ConfigPreviewSoundInstance(
      Identifier var1,
      SoundSource var2,
      float var3,
      float var4,
      RandomSource var5,
      boolean var6,
      int var7,
      Attenuation var8,
      double var9,
      double var11,
      double var13,
      boolean var15
   ) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11, var13, var15);
      this.soundDefinitionPitch = 1.0F;
   }

   private static byte[] iubtkzzjcsnqjlq() {
      return new byte[0];
   }

   public ConfigPreviewSoundInstance(
      SoundEvent var1,
      SoundSource var2,
      float var3,
      float var4,
      RandomSource var5,
      boolean var6,
      int var7,
      Attenuation var8,
      double var9,
      double var11,
      double var13,
      boolean var15
   ) {
      this(var1.location(), var2, var3, var4, var5, var6, var7, var8, var9, var11, var13, var15);
   }

   @Override
   public float getPitch() {
      return this.pitch * this.soundDefinitionPitch;
   }
}
