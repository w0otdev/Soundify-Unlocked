package com.soundify.sound.trigger;

import net.minecraft.sounds.SoundEvent;

public class ScreenSoundData {
   private final float volume;
   private final SoundEvent sound;
   private final float pitch;

   public SoundEvent getSound() {
      return this.sound;
   }

   public ScreenSoundData(SoundEvent var1, float var2) {
      this(var1, var2, 1.0F);
   }

   public float getPitch() {
      return this.pitch;
   }

   public ScreenSoundData(SoundEvent var1, float var2, float var3) {
      this.sound = var1;
      this.pitch = var2;
      this.volume = var3;
   }

   public ScreenSoundData(SoundEvent var1) {
      this(var1, 1.0F, 1.0F);
   }

   public float getVolume() {
      return this.volume;
   }
}
