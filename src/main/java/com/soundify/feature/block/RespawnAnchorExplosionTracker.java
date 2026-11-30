package com.soundify.feature.block;

import net.minecraft.core.BlockPos;

public final class RespawnAnchorExplosionTracker {
   private static final long MARKER_LIFETIME_NANOS = 5000000000L;
   private static final double MAX_CENTER_DISTANCE_SQUARED = 0.01;
   private static BlockPos markedPosition;
   private static long expiresAtNanos;

   public static void mark(BlockPos var0) {
      markedPosition = var0.immutable();
      expiresAtNanos = System.nanoTime() + 5000000000L;
   }

   private static void clear() {
      markedPosition = null;
      expiresAtNanos = 0L;
   }

   public static boolean consumeIfMatches(double var0, double var2, double var4) {
      if (markedPosition != null && System.nanoTime() <= expiresAtNanos) {
         double var6 = var0 - (markedPosition.getX() + 0.5);
         double var8 = var2 - (markedPosition.getY() + 0.5);
         double var10 = var4 - (markedPosition.getZ() + 0.5);
         if (var6 * var6 + var8 * var8 + var10 * var10 > 0.01) {
            return false;
         }

         clear();
         return true;
      } else {
         clear();
         return false;
      }
   }

   private RespawnAnchorExplosionTracker() {
   }
}
