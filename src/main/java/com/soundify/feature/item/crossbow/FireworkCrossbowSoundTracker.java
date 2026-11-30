package com.soundify.feature.item.crossbow;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.phys.AABB;

public final class FireworkCrossbowSoundTracker {
   private static long shotAtMs;
   private static double blastY;
   private static double blastZ;
   private static final double FIREWORK_ENTITY_DISTANCE_SQR = 64.0;
   private static final long SHOT_TIMEOUT_MS = 12000L;
   private static double blastX;
   private static long blastMarkedAtMs;
   private static final long BLAST_MARK_TIMEOUT_MS = 1000L;

   private static void clearShot() {
      shotAtMs = 0L;
      blastMarkedAtMs = 0L;
   }

   public static void recordLoadingFirework() {
      CrossbowReadySoundTracker.recordFireworkLoad();
   }

   private static boolean matchesMarkedExplosion(long var0, double var2, double var4, double var6) {
      if (var0 - blastMarkedAtMs > 1000L) {
         return false;
      }

      double var8 = blastX - var2;
      double var10 = blastY - var4;
      double var12 = blastZ - var6;
      return var8 * var8 + var10 * var10 + var12 * var12 <= 64.0;
   }

   private FireworkCrossbowSoundTracker() {
   }

   public static boolean matchesRecentLocalShot(FireworkRocketEntity var0) {
      if (!var0.isShotAtAngle()) {
         return false;
      }

      Minecraft var1 = Minecraft.getInstance();
      Entity var2 = var0.getOwner();
      return var1.player != null && var2 != null && var2.getUUID().equals(var1.player.getUUID()) ? true : System.currentTimeMillis() - shotAtMs <= 12000L;
   }

   public static void recordFireworkShot() {
      shotAtMs = System.currentTimeMillis();
   }

   public static boolean consumeFireworkBlast(Minecraft var0, double var1, double var3, double var5) {
      LocalPlayer var7 = var0.player;
      long var8 = System.currentTimeMillis();
      if (var0.level == null || var7 == null || var8 - shotAtMs > 12000L) {
         return false;
      }

      if (!matchesMarkedExplosion(var8, var1, var3, var5) && !hasMatchingFireworkEntity(var0, var1, var3, var5)) {
         return false;
      }

      clearShot();
      return true;
   }

   private static boolean hasMatchingFireworkEntity(Minecraft var0, double var1, double var3, double var5) {
      AABB var7 = new AABB(var1 - 8.0, var3 - 8.0, var5 - 8.0, var1 + 8.0, var3 + 8.0, var5 + 8.0);

      for (Entity var9 : var0.level.getEntities((Entity)null, var7, var0x -> var0x instanceof FireworkRocketEntity)) {
         if (var9 instanceof FireworkRocketEntity var10 && matchesRecentLocalShot(var10)) {
            double var11 = var10.getX() - var1;
            double var13 = var10.getY() - var3;
            double var15 = var10.getZ() - var5;
            if (var11 * var11 + var13 * var13 + var15 * var15 <= 64.0) {
               return true;
            }
         }
      }

      return false;
   }

   public static void markFireworkExplosion(FireworkRocketEntity var0) {
      if (var0.level().isClientSide() && matchesRecentLocalShot(var0)) {
         blastMarkedAtMs = System.currentTimeMillis();
         blastX = var0.getX();
         blastY = var0.getY();
         blastZ = var0.getZ();
      }
   }
}
