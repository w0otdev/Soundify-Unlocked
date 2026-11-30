package com.soundify.ui.widget.input;

import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigInputTemplate {
   private final int innerShadow;
   public static final int BORDER_WIDTH = 1;
   private final int edge;
   public static final int TEXT_PADDING = 5;
   private final int background;

   public ConfigInputTemplate(int var1, int var2, int var3) {
      this.background = var1;
      this.edge = var2;
      this.innerShadow = var3;
   }

   public void draw(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
      var1.fill(var2, var3, var2 + var4, var3 + var5, this.edge);
      if (var4 > 2 && var5 > 2) {
         var1.fill(var2 + 1, var3 + 1, var2 + var4 - 1, var3 + var5 - 1, this.background);
         var1.fill(var2 + 1, var3 + 1, var2 + var4 - 1, var3 + 2, this.innerShadow);
         var1.fill(var2 + 1, var3 + 1, var2 + 2, var3 + var5 - 1, this.innerShadow);
      }
   }

}
