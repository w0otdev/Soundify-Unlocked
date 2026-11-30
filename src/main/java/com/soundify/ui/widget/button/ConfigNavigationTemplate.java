package com.soundify.ui.widget.button;

import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigNavigationTemplate {
   private final int darkEdge;
   private final int background;
   private final int lightEdge;

   public void draw(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, boolean var6) {
      var1.fill(var2, var3, var2 + var4, var3 + var5, this.background);
      int var8;
      if (var6) {
         var8 = this.darkEdge;
      } else {
         var8 = this.lightEdge;
      }

      var1.fill(var2, var3, var2 + var4, var3 + 1, var8);
      int var7;
      if (var6) {
         var7 = this.lightEdge;
      } else {
         var7 = this.darkEdge;
      }

      var1.fill(var2, var3 + var5 - 1, var2 + var4, var3 + var5, var7);
   }

   public ConfigNavigationTemplate(int var1, int var2, int var3) {
      this.background = var1;
      this.lightEdge = var2;
      this.darkEdge = var3;
   }
}
