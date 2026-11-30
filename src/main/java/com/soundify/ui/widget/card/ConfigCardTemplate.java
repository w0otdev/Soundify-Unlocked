package com.soundify.ui.widget.card;

import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigCardTemplate {
   private final ConfigCardTemplate.Palette palette;
   private final int stripeWidth;

   public void draw(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, boolean var6) {
      int var7;
      if (var6) {
         var7 = this.palette.activeBackground();
      } else {
         var7 = this.palette.background();
      }

      var1.fill(var2, var3, var2 + var4, var3 + var5, var7);
      this.separator(var1, var2, var3 + var5, var4);
      if (var6) {
         var1.fill(var2, var3, var2 + this.stripeWidth, var3 + var5 - 2, this.palette.accent());
      }
   }

   public void separator(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      var1.fill(var2, var3 - 2, var2 + var4, var3 - 1, this.palette.topEdge());
      var1.fill(var2, var3 - 1, var2 + var4, var3, this.palette.bottomEdge());
   }

   public void drawChanged(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, boolean var6, int var7, int var8, int var9, int var10) {
      this.draw(var1, var2, var3, var4, var5, false);
      int var11 = var3 + var5 - 4;
      var1.fill(var2, var3, var2 + 4, var11, var9);
      var1.fill(var2, var3, var2 + 4, var3 + 1, var8);
      var1.fill(var2 + 1, var3 + 1, var2 + 4 - 1, var11 - 1, var7);
      var1.fill(var2, var11, var2 + 4, var3 + var5 - 2, var10);
   }

   public void feedback(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      var1.fill(var2, var3, var2 + var4, var3 + var5, var6);
      int var9;
      if (var8) {
         var9 = var5 - 2;
      } else {
         var9 = var5;
      }

      var1.fill(var2, var3, var2 + this.stripeWidth, var3 + var9, var7);
      if (var8) {
         this.separator(var1, var2, var3 + var5, var4);
      }
   }

   public ConfigCardTemplate(ConfigCardTemplate.Palette var1, int var2) {
      this.palette = var1;
      this.stripeWidth = var2;
   }

   public record Palette(int background, int activeBackground, int topEdge, int bottomEdge, int accent) {
      static {

      }
   }
}
