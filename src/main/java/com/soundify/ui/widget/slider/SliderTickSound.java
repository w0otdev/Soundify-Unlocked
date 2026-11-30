package com.soundify.ui.widget.slider;

import com.soundify.sound.SoundPlayback;
import java.nio.ByteBuffer;
import java.util.Random;
import net.minecraft.sounds.SoundEvents;

final class SliderTickSound {
   private static long lastPlayNanos;
   private static final float PITCH_STEP = 0.1F;
   private static final long RESET_INTERVAL_NANOS = 250000000L;
   private static int ticksInSequence;
   private static final long MIN_INTERVAL_NANOS = 30000000L;
   private static final float MAX_PITCH = 2.0F;
   private static final float MIN_PITCH = 0.5F;

   static {
      ByteBuffer.wrap(ctqqyofkhobaxbg()).asCharBuffer().toString();

   }

   private static byte[] ctqqyofkhobaxbg() {
      return new byte[0];
   }

   private SliderTickSound() {
   }

   static void play() {
      long var0 = System.nanoTime();
      if (var0 - lastPlayNanos >= 30000000L) {
         if (var0 - lastPlayNanos > 250000000L) {
            ticksInSequence = 0;
         }

         lastPlayNanos = var0;
         SoundPlayback.playUi(SoundEvents.NOTE_BLOCK_HAT.value(), pitch(), 0.35F);
         ticksInSequence++;
      }
   }

   private static float pitch() {
      return Math.max(0.5F, Math.min(2.0F, 0.5F + ticksInSequence * 0.1F));
   }
}
