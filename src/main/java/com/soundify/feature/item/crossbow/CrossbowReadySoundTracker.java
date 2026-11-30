package com.soundify.feature.item.crossbow;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.jspecify.annotations.Nullable;

public final class CrossbowReadySoundTracker {
   private static final long READY_TIMEOUT_MS = 4000L;
   private static long loadingStartedAtMs;
   private static final double READY_SOUND_DISTANCE_SQR = 16.0;
   private static CrossbowReadySoundTracker.@Nullable ReadySound pendingReadySound;

   public static CrossbowReadySoundTracker.@Nullable ReadySound consumeReadySound(Minecraft var0, double var1, double var3, double var5) {
      LocalPlayer var7 = var0.player;
      long var8 = System.currentTimeMillis();
      if (var7 != null && var8 - loadingStartedAtMs <= 4000L) {
         double var10 = var7.getX() - var1;
         double var12 = var7.getY() - var3;
         double var14 = var7.getZ() - var5;
         if (var10 * var10 + var12 * var12 + var14 * var14 > 16.0) {
            return null;
         }

         CrossbowReadySoundTracker.ReadySound var16 = pendingReadySound;
         clear();
         return var16;
      } else {
         clear();
         return null;
      }
   }

   public static void recordPiercingLoad() {
      record(CrossbowReadySoundTracker.ReadySound.PIERCING);
   }

   private static void clear() {
      pendingReadySound = null;
      loadingStartedAtMs = 0L;
   }

   private static void record(CrossbowReadySoundTracker.ReadySound var0) {
      pendingReadySound = var0;
      loadingStartedAtMs = System.currentTimeMillis();
   }

   public static void recordFireworkLoad() {
      record(CrossbowReadySoundTracker.ReadySound.FIREWORK);
   }

   private CrossbowReadySoundTracker() {
   }

   public enum ReadySound {
      FIREWORK,
      PIERCING;
   }
}
