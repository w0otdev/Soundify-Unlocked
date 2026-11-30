package com.soundify.ui.widget.panel;

import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigPanelTemplate {
   private final int contentBackground;
   private final int border;
   private final int background;
   private final int headerEdge;

   public void divider(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      var1.fill(var2, var3, var2 + var4, var3 + 1, this.border);
      var1.fill(var2, var3 + 1, var2 + var4, var3 + 2, this.headerEdge);
   }

   public void drawContent(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6) {
      this.draw(var1, var2, var3, var4, var5);
      var1.fill(var2 + 1, var3 + var6, var2 + var4 - 1, var3 + var5 - 1, this.contentBackground);
      this.divider(var1, var2 + 1, var3 + var6 - 2, var4 - 2);
   }

   public ConfigPanelTemplate(int var1, int var2, int var3, int var4) {
      this.background = var1;
      this.border = var2;
      this.contentBackground = var3;
      this.headerEdge = var4;
   }

   public void backdrop(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      var1.fill(0, 0, var2, var3, var4);
   }

   public void draw(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
      var1.fill(var2, var3, var2 + var4, var3 + var5, this.background);
      var1.fill(var2, var3, var2 + var4, var3 + 1, this.border);
      var1.fill(var2, var3 + var5 - 1, var2 + var4, var3 + var5, this.border);
      var1.fill(var2, var3, var2 + 1, var3 + var5, this.border);
      var1.fill(var2 + var4 - 1, var3, var2 + var4, var3 + var5, this.border);
   }
}
