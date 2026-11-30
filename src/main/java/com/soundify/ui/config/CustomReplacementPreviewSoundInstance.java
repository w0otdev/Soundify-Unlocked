package com.soundify.ui.config;

import com.soundify.sound.replacement.ExternalAudioStreamFactory;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.Sound.Type;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.ConstantFloat;

final class CustomReplacementPreviewSoundInstance extends AbstractSoundInstance implements PreviewSound {
   private final List<Identifier> soundLocations;

   private static byte[] sodhyvnmbrxhupu() {
      return new byte[0];
   }

   @Override
   public WeighedSoundEvents getOrResolve(SoundManager var1) {
      if (this.soundLocations.isEmpty()) {
         return super.getOrResolve(var1);
      }

      WeighedSoundEvents var3 = new WeighedSoundEvents(this.identifier, null);
      var var4 = this.soundLocations.iterator();

      while (true) {
         boolean var5 = var4.hasNext();
         if (!var5) {
            this.soundEvent = var3;
            this.sound = var3.getSound(this.random);
            return var3;
         }

         Object var6 = var4.next();
         ConstantFloat var8 = ConstantFloat.of(1.0F);
         ConstantFloat var9 = ConstantFloat.of(1.0F);
         Type var2 = Type.FILE;
         boolean var10 = ExternalAudioStreamFactory.shouldStream((Identifier)var6);
         Sound var7 = new Sound((Identifier)var6, var8, var9, 1, var2, var10, false, 16);
         var3.addSound(var7);
      }
   }

   CustomReplacementPreviewSoundInstance(Identifier var1, List<Identifier> var2, SoundSource var3, RandomSource var4) {
      this(var1, var2, var3, var4, 1.0F);
   }

   CustomReplacementPreviewSoundInstance(Identifier var1, List<Identifier> var2, SoundSource var3, RandomSource var4, float var5) {
      this(var1, var2, var3, var4, var5, 1.0F);
   }

   CustomReplacementPreviewSoundInstance(Identifier var1, List<Identifier> var2, SoundSource var3, RandomSource var4, float var5, float var6) {
      super(var1, var3, var4);
      this.soundLocations = var2;
      this.volume = var5;
      this.pitch = var6;
      this.relative = true;
      this.attenuation = Attenuation.NONE;
   }

   static {
      ByteBuffer.wrap(sodhyvnmbrxhupu()).asCharBuffer().toString();

   }
}
