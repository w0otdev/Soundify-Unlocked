package com.soundify.ui.widget.panel;

import com.soundify.ui.widget.ConfigUi;
import java.util.Random;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigSectionHeaderTemplate {
   private final int text;
   private final int separatorBottom;
   private final int separatorTop;
   private final int background;
   public static final int LABEL_HEIGHT = 24;
   public static final int LABEL_VERTICAL_PADDING = 6;
   private final int padding;

   public ConfigSectionHeaderTemplate(int var1, int var2, int var3, int var4, int var5) {
      this.background = var1;
      this.text = var2;
      this.padding = var3;
      this.separatorTop = var4;
      this.separatorBottom = var5;
   }

   public void drawLabel(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, String var7, boolean var8) {
      var1.fill(var3, var4, var3 + var5, var4 + var6, this.background);
      var1.fill(var3, var4 + var6 - 2, var3 + var5, var4 + var6 - 1, this.separatorTop);
      var1.fill(var3, var4 + var6 - 1, var3 + var5, var4 + var6, this.separatorBottom);
      String var9 = ConfigUi.fitText(var2, var7, var5 - this.padding * 2);
      int var10;
      if (var8) {
         var10 = var3 + (var5 - var2.width(var9)) / 2;
      } else {
         var10 = var3 + this.padding;
      }

      var1.text(var2, var9, var10, var4 + (var6 - 8) / 2, this.text);
   }

   public void drawColumns(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
      var1.fill(var2, var3, var2 + var4, var3 + var5, this.background);
      ConfigUi.PANEL_TEMPLATE.divider(var1, var2, var3 + var5 - 2, var4);
   }
}
