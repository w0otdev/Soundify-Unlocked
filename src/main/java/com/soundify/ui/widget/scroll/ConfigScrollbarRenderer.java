package com.soundify.ui.widget.scroll;

import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigScrollbarRenderer {
   private static final int BORDER = 1;
   private static final int SHADOW_HEIGHT = 2;
   private static final int TRACK_WIDTH = 2;
   public static final int WIDTH = 6;

   public static void draw(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var3 > 0 && var5 > 0) {
         int var7 = var1 + 2;
         var0.fill(var7, var2, var7 + 2, var2 + var3, -11184811);
         int var8 = Math.max(0, Math.min(var3, var4));
         if (var8 != 0) {
            int var9 = ConfigScrollbar.thumbY(var2, var3, var8, var5, var6);
            int var10 = var9 + var8;
            var0.fill(var1, var9, var1 + 6, var10, -16777216);
            if (var8 > 2) {
               int var11 = var1 + 1;
               int var12 = var1 + 6 - 1;
               int var13 = var9 + 1;
               int var14 = var10 - 1;
               int var15 = Math.max(var13, var14 - 2);
               var0.fill(var11, var13, var12, var14, -1644826);
               if (var15 > var13) {
                  var0.fill(var11, var13, var11 + 1, var15, -1);
               }

               var0.fill(var11, var15, var12, var14, -6710887);
            }
         }
      }
   }

   private ConfigScrollbarRenderer() {
   }
}
