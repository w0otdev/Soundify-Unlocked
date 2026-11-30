package com.soundify.feature.bedwars;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

public final class BedwarsSoundConditions {
   private static final long BEDWARS_CHECK_INTERVAL_MS = 2000L;
   private static long lastBedwarsCheck;
   private static boolean cachedIsBedwars;

   public static boolean isBedwars(ClientLevel var0) {
      long var1 = System.currentTimeMillis();
      if (var1 - lastBedwarsCheck < 2000L) {
         return cachedIsBedwars;
      }

      lastBedwarsCheck = var1;
      cachedIsBedwars = BedwarsContext.hasBedwarsScoreboard(var0);
      return cachedIsBedwars;
   }

   private BedwarsSoundConditions() {
   }

   public static boolean canPlayBedwarsSounds(LocalPlayer var0, ClientLevel var1) {
      return var0 != null && isBedwars(var1) && BedwarsContext.hasMatchingLeatherArmor(var0);
   }
}
