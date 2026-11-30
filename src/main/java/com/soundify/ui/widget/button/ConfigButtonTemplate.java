package com.soundify.ui.widget.button;

import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigButtonTemplate {
   private final ConfigButtonTemplate.Palette highlighted;
   private final ConfigButtonTemplate.Palette normal;
   private final int shadowHeight;
   private final ConfigButtonTemplate.Palette selected;
   private final ConfigButtonTemplate.Palette selectedHovered;
   private final ConfigButtonTemplate.Palette disabled;

   public int borderColor(boolean var1, boolean var2) {
      return this.palette(var1, var2).border();
   }

   public void draw(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, ConfigButtonTemplate.Palette var6) {
      if (var4 > 0 && var5 > 0) {
         int var7 = var2 + var4;
         int var8 = var3 + var5;
         int var9 = var3 + this.faceHeight(var5);
         var1.fill(var2, var3, var7, var8, var6.border());
         if (var4 >= 3 && var5 >= 3) {
            var1.fill(var2 + 1, var3 + 1, var7 - 1, var9 - 1, var6.outline());
            if (var4 > 4 && var9 - var3 > 4) {
               var1.fill(var2 + 2, var3 + 2, var7 - 2, var9 - 2, var6.background());
            }

            if (this.shadowHeight > 0) {
               var1.fill(var2 + 1, var9 - 1, var7 - 1, var8 - 1, var6.shadow());
            }
         }
      }
   }

   private ConfigButtonTemplate(
      ConfigButtonTemplate.Palette var1,
      ConfigButtonTemplate.Palette var2,
      ConfigButtonTemplate.Palette var3,
      ConfigButtonTemplate.Palette var4,
      ConfigButtonTemplate.Palette var5,
      int var6
   ) {
      this.normal = var1;
      this.highlighted = var2;
      this.disabled = var3;
      this.selected = var4;
      this.selectedHovered = var5;
      this.shadowHeight = Math.max(0, var6);
   }

   public ConfigButtonTemplate(ConfigButtonTemplate.Palette var1, ConfigButtonTemplate.Palette var2, ConfigButtonTemplate.Palette var3, int var4) {
      this(var1, var2, var3, var2, var2, var4);
   }

   public void draw(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7) {
      this.draw(var1, var2, var3, var4, var5, this.palette(var6, var7));
   }

   private static int blend(int var0, int var1, float var2) {
      int var17 = 1157509021;
      var17 = 1564318811;
      int var3 = 0;
      var17 = 954904355;
      byte var4 = 0;
      var17 = 775843155;

      label39:
      while (true) {
         if (var4 <= 24) {
            var17 = 2110773988 ^ var17;
            int var7 = var0 >>> var4;
            int var5 = var7 & 0xFF;
            var17 = 1970642390 ^ var17;
            int var8 = var1 >>> var4;
            int var6 = var8 & 0xFF;
            var17 = 1139683205 ^ var17;
            int var13 = var6 - var5;
            float var14 = var13 * var2;
            float var10 = var5 + var14;
            int var11 = Math.round(var10);
            int var12 = var11 << var4;
            int var9 = var3 | var12;
            var3 = var9;
            var17 = 692974219 ^ var17;
            var4 += 8;

            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var17)) {
                  case 59581248:
                     var17 ^= 1645845052;
                     continue label39;
                  case 332202135:
                     break;
                  case 442655073:
                     continue label39;
                  case 1310286802:
                  default:
                     throw new RuntimeException();
               }
            }
         } else {
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var17)) {
                  case 161013230:
                     var17 = 427399689 ^ var17;
                     return var3;
                  case 1038896162:
                  default:
                     throw new RuntimeException();
                  case 1215715399:
                     return var3;
                  case 1646981836:
               }
            }
         }
      }
   }

   public ConfigButtonTemplate withSelectedPalette(ConfigButtonTemplate.Palette var1, ConfigButtonTemplate.Palette var2) {
      return new ConfigButtonTemplate(this.normal, this.highlighted, this.disabled, var1, var2, this.shadowHeight);
   }

   public int textColor(boolean var1, boolean var2) {
      return this.palette(var1, var2).text();
   }

   public int faceHeight(int var1) {
      return var1 - Math.min(this.shadowHeight, Math.max(0, var1 - 3));
   }

   private ConfigButtonTemplate.Palette palette(boolean var1, boolean var2) {
      ConfigButtonTemplate.Palette var3;
      if (!var1) {
         var3 = this.disabled;
      } else if (var2) {
         var3 = this.highlighted;
      } else {
         var3 = this.normal;
      }

      return var3;
   }

   public ConfigButtonTemplate.Palette palette(boolean var1, boolean var2, float var3) {
      if (!var1) {
         return this.disabled;
      }

      ConfigButtonTemplate.Palette var5;
      if (var2) {
         var5 = this.selected;
      } else {
         var5 = this.normal;
      }

      ConfigButtonTemplate.Palette var7;
      if (var2) {
         var7 = this.selectedHovered;
      } else {
         var7 = this.highlighted;
      }

      float var4 = Math.max(0.0F, Math.min(1.0F, var3));
      if (var4 == 0.0F) {
         return var5;
      }

      if (var4 == 1.0F) {
         return var7;
      }

      int var8 = blend(var5.background(), var7.background(), var4);
      int var9 = blend(var5.outline(), var7.outline(), var4);
      int var10 = blend(var5.shadow(), var7.shadow(), var4);
      return new ConfigButtonTemplate.Palette(var8, var9, var10, blend(var5.border(), var7.border(), var4), blend(var5.text(), var7.text(), var4));
   }

   public ConfigButtonTemplate withHighlightedPalette(ConfigButtonTemplate.Palette var1) {
      return new ConfigButtonTemplate(this.normal, var1, this.disabled, this.selected, this.selectedHovered, this.shadowHeight);
   }

   public record Palette(int background, int outline, int shadow, int border, int text) {
      static {

      }
   }
}
