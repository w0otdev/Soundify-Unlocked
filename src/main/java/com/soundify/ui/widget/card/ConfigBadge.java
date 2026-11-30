package com.soundify.ui.widget.card;

import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.Random;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public final class ConfigBadge {
   private static final long SHINE_ACTIVE_NANOS = 1200000000L;
   private final int topOutlineColor;
   private final int shadowColor;
   private final int outlineColor;
   private static final double SHINE_SLOPE = 1.0 / Math.sqrt(3.0);
   private static final int SHINE_CORE_COLOR = 1493172223;
   private static final long SHINE_DELAY_NANOS = 450000000L;
   private static final int SHINE_WIDTH = 4;
   private final ConfigBadge.Style style;
   private static final long SHINE_PERIOD_NANOS = 1650000000L;
   private final int textColor;
   private static final int SHINE_EDGE_COLOR = 620756991;

   public ConfigBadge(ConfigBadge.Style var1, int var2, ConfigBadge.Palette var3) {
      this.style = Objects.requireNonNull(var1, "style");
      Objects.requireNonNull(var3, "palette");
      this.topOutlineColor = var3.topOutlineColor();
      this.outlineColor = var3.sideBottomOutlineColor();
      this.shadowColor = var3.shadowColor();
      this.textColor = var2;
   }

   private static int contrastingTextColor(int var0) {
      double var1 = 0.2126 * linearChannel(var0 >>> 16 & 0xFF) + 0.7152 * linearChannel(var0 >>> 8 & 0xFF) + 0.0722 * linearChannel(var0 & 0xFF);
      int var3;
      if ((var1 + 0.05) / 0.05 >= 1.05 / (var1 + 0.05)) {
         var3 = -16777216;
      } else {
         var3 = -1;
      }

      return var3;
   }

   private static double linearChannel(int var0) {
      double var1 = var0 / 255.0;
      double var3;
      if (var1 <= 0.04045) {
         var3 = var1 / 12.92;
      } else {
         var3 = Math.pow((var1 + 0.055) / 1.055, 2.4);
      }

      return var3;
   }

   public ConfigBadge(ConfigBadge.Style var1, int var2) {
      int var4 = var1.backgroundColor();
      ConfigBadge.Palette var3 = new ConfigBadge.Palette(
         shade(var1.backgroundColor(), 0.65F, true), shade(var1.backgroundColor(), 0.45F, true), shade(var4, var1.shadowDarken(), false)
      );
      this(var1, var2, var3);
   }

   private static int shadeChannel(int var0, float var1, boolean var2) {
      float var3;
      if (var2) {
         var3 = var0 + (255 - var0) * var1;
      } else {
         var3 = var0 * (1.0F - var1);
      }

      return Math.round(var3);
   }

   public ConfigBadge(int var1) {
      ConfigBadge.Style var2 = new ConfigBadge.Style(var1, 8, 5, 1, 2, 0.25F);
      this(var2);
   }

   public int textColor() {
      return this.textColor;
   }

   public int topOutlineColor() {
      return this.topOutlineColor;
   }

   public int width(Font var1, Component var2) {
      return var1.width(var2) + this.style.paddingX() * 2 + this.style.outlineWidth() * 2;
   }

   public void draw(GuiGraphicsExtractor var1, Font var2, Component var3, int var4, int var5) {
      int var6 = this.width(var2, var3);
      int var7 = this.height(var2);
      int var8 = this.style.outlineWidth();
      int var9 = var4 + var8;
      int var10 = var5 + var7 - this.style.shadowHeight();
      var1.fill(var4, var5, var4 + var6, var10, this.outlineColor);
      var1.fill(var4, var5, var4 + var6, var5 + var8, this.topOutlineColor);
      var1.fill(var9, var5 + var8, var4 + var6 - var8, var10 - var8, this.style.backgroundColor());
      drawShineMask(var1, var4, var5, var4 + var6, var10);
      if (this.style.shadowHeight() > 0) {
         var1.fill(var4, var10, var4 + var6, var5 + var7, this.shadowColor);
      }

      ConfigBadge.Style var11 = this.style;
      int var12 = this.textColor;
      var1.text(var2, var3, var9 + this.style.paddingX(), var5 + var8 + var11.paddingY(), var12);
   }

   public ConfigBadge(ConfigBadge.Style var1) {
      this(var1, contrastingTextColor(var1.backgroundColor()));
   }

   private static void drawShineMask(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      int var5 = var3 - var1;
      int var6 = var4 - var2;
      if (var5 > 0 && var6 > 0) {
         double var14 = Math.ceil((var6 - 1) * SHINE_SLOPE);
         long var7 = Math.floorMod(System.nanoTime(), 1650000000L);
         if (var7 < 1200000000L) {
            double var9 = var7 / 1.2E9;
            long var16 = Math.round(var9 * var9 * var9 * (var5 + (int)var14 + 4));

            for (int var11 = 0; var11 < var6; var11++) {
               double var26 = SHINE_SLOPE;
               double var18 = var11 * var26;
               long var20 = Math.round(var18);
               int var22 = var1 - 4;
               int var23 = var22 + (int)var16;
               int var12 = var23 - (int)var20;
               int var13 = var2 + var11;
               drawShinePixel(var0, var12, var13, var1, var3, 620756991);
               int var24 = var12 + 1;
               drawShinePixels(var0, var24, 2, var13, var1, var3, 1493172223);
               int var25 = var12 + 3;
               drawShinePixel(var0, var25, var13, var1, var3, 620756991);
            }
         }
      }
   }

   private static void drawShinePixels(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = Math.max(var4, var1);
      int var8 = Math.min(var5, var1 + var2);
      if (var7 < var8) {
         var0.fill(var7, var3, var8, var3 + 1, var6);
      }
   }

   public int height(Font var1) {
      Objects.requireNonNull(var1);
      ConfigBadge.Style var3 = this.style;
      int var4 = this.style.shadowHeight();
      return 9 + this.style.paddingY() * 2 + var3.outlineWidth() * 2 + var4;
   }

   public int shadowColor() {
      return this.shadowColor;
   }

   private static void drawShinePixel(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.max(var3, var1);
      int var7 = Math.min(var4, var1 + 1);
      if (var6 < var7) {
         var0.fill(var6, var2, var7, var2 + 1, var5);
      }
   }

   private static int shade(int var0, float var1, boolean var2) {
      return var0 & 0xFF000000
         | shadeChannel(var0 >>> 16 & 0xFF, var1, var2) << 16
         | shadeChannel(var0 >>> 8 & 0xFF, var1, var2) << 8
         | shadeChannel(var0 & 0xFF, var1, var2);
   }

   public ConfigBadge.Style style() {
      return this.style;
   }

   public int outlineColor() {
      return this.outlineColor;
   }

   public record Palette(int topOutlineColor, int sideBottomOutlineColor, int shadowColor) {
      static {

      }
   }

   public record Style(int backgroundColor, int paddingX, int paddingY, int outlineWidth, int shadowHeight, float shadowDarken) {
      static {
         ByteBuffer.wrap(cycclltfsfuwqdx()).asCharBuffer().toString();

      }

      private static byte[] cycclltfsfuwqdx() {
         return new byte[0];
      }

      public Style(int backgroundColor, int paddingX, int paddingY, int outlineWidth, int shadowHeight, float shadowDarken) {
         if (paddingX < 0 || paddingY < 0 || outlineWidth < 1 || shadowHeight < 0) {
            IllegalArgumentException var8 = new IllegalArgumentException("Padding and shadow must be nonnegative; outline must be positive");
            throw var8;
         }

         if (Float.isFinite(shadowDarken) && !(shadowDarken < 0.0F) && !(shadowDarken > 1.0F)) {
            this.backgroundColor = backgroundColor;
            this.paddingX = paddingX;
            this.paddingY = paddingY;
            this.outlineWidth = outlineWidth;
            this.shadowHeight = shadowHeight;
            this.shadowDarken = shadowDarken;
         } else {
            IllegalArgumentException var7 = new IllegalArgumentException("Shade strengths must be finite and between 0 and 1");
            throw var7;
         }
      }
   }
}
