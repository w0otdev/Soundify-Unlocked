package com.soundify.ui.widget.button;

import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigArrowTemplate {
   public static void solid(GuiGraphicsExtractor var0, int var1, int var2, int var3, boolean var4, int var5) {
      int var17 = 41190109;
      var17 = 802406830;
      int var6 = 0;
      var17 = 1480884505;

      while (var6 < var3) {
         var17 = 197976483 ^ var17;
         int var8;
         if (var4) {
            var17 = 1296563702 ^ var17;
            var8 = var6;
            var17 = 2007963263 ^ var17;
         } else {
            label25:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var17)) {
                  case 30959840:
                     var17 ^= 1218488921;
                  case 279352633:
                     break label25;
                  case 1192648146:
                     break;
                  case 1844189205:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
               }
            }

            int var7 = var3 - var6;
            var8 = var7 - 1;
            var17 = 1917338064 ^ var17;
         }

         var17 = 442350267 ^ var17;
         int var9 = var1 - var8;
         int var10 = var2 + var6;
         int var11 = var1 + var8;
         int var12 = var11 + 1;
         int var13 = var2 + var6;
         int var14 = var13 + 1;
         var0.fill(var9, var10, var12, var14, var5);
         var17 = 220854280 ^ var17;
         var6++;
         var17 = 642795673 ^ var17;
      }

      while (true) {
         switch (ewghpsnuxtikprom.intfxjihstfbuyra(var17)) {
            case 184869476:
               var17 = 1071331015 ^ var17;
               return;
            case 287957199:
               break;
            case 561978565:
               return;
            case 764185498:
            default:
               throw com.soundify.internal.Failures.propagate(new IOException());
         }
      }
   }

   public static void outlineDown(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      for (int var5 = 0; var5 < var3; var5++) {
         int var7 = var3 - var5;
         int var6 = var7 - 1;
         int var8 = var1 - var6;
         int var10 = var2 + var5;
         int var12 = var1 - var6;
         int var13 = var12 + 1;
         int var16 = var2 + var5;
         int var17 = var16 + 1;
         var0.fill(var8, var10, var13, var17, var4);
         int var9 = var1 + var6;
         int var11 = var2 + var5;
         int var14 = var1 + var6;
         int var15 = var14 + 1;
         int var18 = var2 + var5;
         int var19 = var18 + 1;
         var0.fill(var9, var11, var15, var19, var4);
      }
   }

   private ConfigArrowTemplate() {
   }

}
