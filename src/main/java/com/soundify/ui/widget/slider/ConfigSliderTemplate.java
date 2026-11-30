package com.soundify.ui.widget.slider;

import com.soundify.ui.widget.ConfigUi;
import com.soundify.ui.widget.button.ConfigButtonTemplate;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.util.Random;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public final class ConfigSliderTemplate {
   private final ConfigSliderTemplate.Palette palette;
   private final ConfigSliderTemplate.Style style;

   public int trackWidth(int var1) {
      return Math.max(1, var1 - this.style.trackPadding() * 2);
   }

   private void drawTrack(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, float var6, float var7) {
      int var8 = this.trackY(var3, var5);
      this.drawBaseTrack(var1, var2, var3, var4, var5);
      this.drawFill(var1, this.handleX(var2, var4, var6), this.handleX(var2, var4, var7), var8);
   }

   public void drawRange(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, float var7, float var8, float var9, String var10) {
      int var11 = this.trackY(var4, var6);
      this.drawBaseTrack(var1, var3, var4, var5, var6);
      this.drawFill(var1, this.handleX(var3, var5, var7), this.handleX(var3, var5, var8), var11);
      this.drawMarker(var1, this.handleX(var3, var5, var9), var11, this.palette.marker(), false);
      this.drawHandle(var1, this.handleX(var3, var5, var7), var11);
      this.drawHandle(var1, this.handleX(var3, var5, var8), var11);
      this.drawLabel(var1, var2, var3, var4, var5, var10);
   }

   private void drawMarker(GuiGraphicsExtractor var1, int var2, int var3, int var4, boolean var5) {
      if (var5) {
         var1.fill(var2 - 1, var3 - 2, var2 + 2, var3 + 3, ConfigUi.BUTTON_TEMPLATE.borderColor(true, false));
         var1.fill(var2, var3 - 1, var2 + 1, var3 + 2, var4);
      } else {
         var1.fill(var2, var3 - 2, var2 + 1, var3 + 3, var4);
      }
   }

   public ConfigSliderTemplate(ConfigSliderTemplate.Style var1, ConfigSliderTemplate.Palette var2) {
      this.style = var1;
      this.palette = var2;
   }

   private static int yisgxktumzugrjgz(int var0, int var1) {
      return var1 ^ var0;
   }

   private void drawFill(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      if (var3 > var2) {
         var1.fill(var2 - 1, var4 - 1, var3 + 1, var4 + 2, ConfigUi.BUTTON_TEMPLATE.borderColor(true, false));
         var1.fill(var2, var4, var3, var4 + 1, this.palette.fill());
      }
   }

   public void drawSingle(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, float var7, int var8, String var9) {
      int var19 = 806833240;
      var19 = 1657048792;
      int var10 = this.trackY(var4, var6);
      var19 = 1940463166;
      this.drawTrack(var1, var3, var4, var5, var6, 0.0F, var7);
      var19 = 685059007;
      if (var8 <= 0) {
         var19 = 450658007;
      } else {
         var19 = 387658387;
         int var11 = 0;
         var19 = 2028628402;

         label56:
         while (true) {
            if (var11 <= var8) {
               var19 = 322493334 ^ var19;
               float var12 = (float)var11 / var8;
               var19 = 695764528 ^ var19;
               int var14;
               if (var12 <= var7) {
                  var19 = 1230573912 ^ var19;
                  ConfigSliderTemplate.Palette var13 = this.palette;
                  var14 = var13.fill();
                  var19 = yisgxktumzugrjgz(var19, 432616953);
               } else {
                  var19 = yisgxktumzugrjgz(var19, 164568324);
                  ConfigSliderTemplate.Palette var15 = this.palette;
                  var14 = var15.track();
                  var19 = 1499412901 ^ var19;
               }

               var19 = 1178983506 ^ var19;
               int var16 = this.handleX(var3, var5, var12);
               byte var17;
               if (var12 <= var7) {
                  var19 = 1808851458 ^ var19;
                  var17 = 1;
                  var19 = yisgxktumzugrjgz(var19, 1836394733);
               } else {
                  var19 = yisgxktumzugrjgz(var19, 1979131775);
                  var17 = 0;
                  var19 = 1934814608 ^ var19;
               }

               this.drawMarker(var1, var16, var10, var14, (var17 != 0));
               var19 = 606527271 ^ var19;
               var11++;

               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var19)) {
                     case 109679159:
                        var19 ^= 236368029;
                        continue label56;
                     case 287527590:
                     default:
                        throw com.soundify.internal.Failures.propagate(new IOException());
                     case 667311266:
                        break;
                     case 1642814773:
                        continue label56;
                  }
               }
            } else {
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var19)) {
                     case 141100237:
                        break;
                     case 172381218:
                        var19 ^= 1647712101;
                        break label56;
                     case 1750689834:
                     default:
                        throw com.soundify.internal.Failures.propagate(new IOException());
                     case 1904130332:
                        break label56;
                  }
               }
            }
         }
      }

      this.drawHandle(var1, this.handleX(var3, var5, var7), var10);
      var19 = 2054896291 ^ var19;
      this.drawLabel(var1, var2, var3, var4, var5, var9);
      var19 = 892651227 ^ var19;
   }

   public double progressAt(int var1, int var2, double var3) {
      return (var3 - this.trackX(var1)) / this.trackWidth(var2);
   }

   private void drawHandle(GuiGraphicsExtractor var1, int var2, int var3) {
      ConfigButtonTemplate var4 = ConfigUi.BUTTON_TEMPLATE;
      int var5 = this.style.handleHalfWidth();
      int var6 = this.style.handleHalfHeight();
      ConfigSliderTemplate.Style var7 = this.style;
      var4.draw(var1, var2 - var5, var3 - var6, var7.handleHalfWidth() * 2, this.style.handleHalfHeight() * 2 + 1, true, false);
   }

   private void drawBaseTrack(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
      int var6 = this.trackX(var2);
      int var7 = this.trackY(var3, var5);
      int var8 = var6 + this.trackWidth(var4);
      var1.fill(var6 + 1, var7 + 1, var8 + 1, var7 + 2, this.palette.shadow());
      var1.fill(var6, var7, var8, var7 + 1, this.palette.track());
   }

   public boolean containsTrack(int var1, int var2, int var3, int var4, double var5, double var7) {
      int var9 = this.trackX(var1);
      int var10 = this.trackY(var2, var4);
      byte var11;
      if (var5 >= var9 - this.style.hitPaddingX()
         && var5 <= var9 + this.trackWidth(var3) + this.style.hitPaddingX()
         && var7 >= var10 - this.style.hitPaddingY()
         && var7 <= var10 + this.style.hitPaddingY()) {
         var11 = 1;
      } else {
         var11 = 0;
      }

      return (var11 != 0);
   }

   private void drawLabel(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, String var6) {
      var1.centeredText(
         var2,
         Component.literal(ConfigUi.fitText(var2, var6, Math.max(1, var5 - this.style.labelPadding() * 2))),
         var3 + var5 / 2,
         var4 + this.style.labelTop(),
         this.palette.text()
      );
   }

   public int trackX(int var1) {
      return var1 + this.style.trackPadding();
   }

   public int trackY(int var1, int var2) {
      return var1 + var2 - this.style.trackBottom();
   }

   public int handleX(int var1, int var2, float var3) {
      return this.trackX(var1) + Math.round(this.trackWidth(var2) * var3);
   }

   public record Palette(int track, int fill, int shadow, int marker, int text) {
      static {

      }
   }

   public record Style(
      int trackPadding, int trackBottom, int handleHalfWidth, int handleHalfHeight, int hitPaddingX, int hitPaddingY, int labelTop, int labelPadding
   ) {
      static {

      }
   }
}
