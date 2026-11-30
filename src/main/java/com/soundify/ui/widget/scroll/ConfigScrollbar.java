package com.soundify.ui.widget.scroll;

import java.util.Random;

public final class ConfigScrollbar {
   private ConfigScrollbar() {
   }

   public static boolean canScrollUp(int var0, int var1) {
      byte var2;
      if (var1 > 0 && var0 > 0) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      return (var2 != 0);
   }

   public static boolean canScrollDown(int var0, int var1) {
      byte var2;
      if (var1 > 0 && var0 < var1) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      return (var2 != 0);
   }

   public static int thumbHeight(int var0, int var1, int var2) {
      return var0 <= 0 ? 0 : Math.min(var0, Math.max(var2, var0 * var0 / Math.max(var0, var1)));
   }

   public static int scrollForThumbY(int var0, int var1, int var2, int var3, double var4) {
      int var6 = Math.max(0, var1 - var2);
      return var3 > 0 && var6 != 0 ? (int)Math.round((Math.max(var0, Math.min(var0 + var6, var4)) - var0) * var3 / var6) : 0;
   }

   public static int thumbY(int var0, int var1, int var2, int var3, int var4) {
      int var5 = Math.max(0, var1 - var2);
      return var3 > 0 && var5 != 0 ? var0 + (int)Math.round(var5 * ((double)Math.max(0, Math.min(var3, var4)) / var3)) : var0;
   }
}
