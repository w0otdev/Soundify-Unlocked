package com.soundify.feature.item.arrow;

import com.soundify.client.performance.SoundifyPerformanceMetrics;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.arrow.SpectralArrow;

public final class LocalArrowEntityImpactTracker {
   private static final double MATCH_DISTANCE_SQR = 9.0;
   private static final Queue<LocalArrowEntityImpactTracker.Impact> IMPACTS = new ArrayDeque<>();
   private static final long TTL_MILLIS = 1500L;

   private LocalArrowEntityImpactTracker() {
   }

   public static synchronized void record(AbstractArrow var0, Entity var1) {
      Minecraft var2 = Minecraft.getInstance();
      Entity var3 = var0.getOwner();
      if ((var0 instanceof Arrow || var0 instanceof SpectralArrow) && var2.player != null && var3 != null && var3.getUUID().equals(var2.player.getUUID())) {
         long var4 = System.currentTimeMillis();
         removeExpired(var4);
         IMPACTS.add(new LocalArrowEntityImpactTracker.Impact(var4, var0.getX(), var0.getY(), var0.getZ(), var1 instanceof Player, var0.isOnFire()));

         while (IMPACTS.size() > 16) {
            IMPACTS.poll();
         }

         SoundifyPerformanceMetrics.recordQueueSize("arrow.entityImpacts", IMPACTS.size());
      }
   }

   private static void removeExpired(long var0) {
      IMPACTS.removeIf(var2 -> var0 - var2.createdMillis > 1500L);
   }

   public static synchronized LocalArrowEntityImpactTracker.Impact consume(SoundEvent var0, double var1, double var3, double var5) {
      long var7 = System.currentTimeMillis();
      removeExpired(var7);
      SoundifyPerformanceMetrics.recordQueueSize("arrow.entityImpacts", IMPACTS.size());
      var var9 = IMPACTS.iterator();

      while (var9.hasNext()) {
         LocalArrowEntityImpactTracker.Impact var10 = (LocalArrowEntityImpactTracker.Impact)var9.next();
         if (var10.near(var1, var3, var5)) {
            var9.remove();
            return var10;
         }
      }

      return null;
   }

   public record Impact(long createdMillis, double x, double y, double z, boolean player, boolean onFire) {
      private boolean near(double var1, double var3, double var5) {
         double var7 = this.x - var1;
         double var9 = this.y - var3;
         double var11 = this.z - var5;
         return var7 * var7 + var9 * var9 + var11 * var11 <= 9.0;
      }
   }
}
