package com.soundify.ui.widget.card;

import com.soundify.ui.widget.ConfigUi;
import com.soundify.ui.widget.button.ConfigExpandButton;
import com.soundify.ui.widget.button.ConfigToggleButton;
import java.util.List;
import java.util.Random;
import java.util.function.UnaryOperator;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class ConfigExpandableCard {
   private int clipTop;
   private int cardY;
   private final List<String> children;
   private int cardWidth;
   private final String title;
   private int cardX;
   private final ConfigExpandButton expandButton;
   public static final int EXPAND_GAP = 6;
   private int cardHeight;
   private int headerHeight;
   private Runnable layoutChanged = () -> {};
   private final ConfigToggleButton valueButton;
   public static final int EXPAND_SIZE = 18;
   private boolean expanded;
   private int clipBottom;

   private void toggleExpanded() {
      byte var1;
      if (!this.expanded) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      this.expanded = (var1 != 0);
      this.layoutChanged.run();
   }

   public boolean isExpanded() {
      return this.expanded;
   }

   public void configureControls(int var1, int var2, int var3, int var4, int var5, boolean var6, UnaryOperator<String> var7, Runnable var8, Runnable var9) {
      this.layoutChanged = var9;
      int var10 = var3 - 18 - 6;
      ConfigToggleButton var11 = this.valueButton;
      String var18;
      if (var6) {
         var18 = "On";
      } else {
         var18 = "Off";
      }

      Object var17 = var7.apply(var18);
      MutableComponent var14 = Component.literal(var7.apply(this.title) + ": " + (String)var17);
      var11.configure(var1 + var10 - 30, var2 + 1, var6, var14, var4, var5, var8);
      ConfigExpandButton var12 = this.expandButton;
      String var16;
      if (this.isExpanded()) {
         var16 = "Collapse";
      } else {
         var16 = "Expand";
      }

      Object var15 = var7.apply(this.title);
      String var13 = var7.apply(var16) + " " + (String)var15;
      var12.configure(var1 + var10 + 6, var2, Component.literal(var13), this.isExpanded(), true, var4, var5);
   }

   public void draw(
      GuiGraphicsExtractor var1,
      Font var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      UnaryOperator<String> var9,
      UnaryOperator<String> var10,
      int var11,
      int var12,
      boolean var13
   ) {
      this.headerHeight = var8;
      ConfigUi.card(var1, var3, var4, var5, this.height(var7, var8), false);
      int var14 = this.visibleChildCount();
      if (var14 > 0) {
         var1.fill(var3, var4 + var7, var3 + var5, var4 + this.height(var7, var8) - 2, -13553101);
      }

      boolean var15 = this.isRowHovered(var3, var4, var5, var8, var11, var12, var13);
      this.expandButton.setCardHovered(var15);
      String var29 = this.title;
      drawLabel(var1, var2, var3, var4, var6, var8, var9.apply(this.title), var10.apply(var29), var15);

      for (int var16 = 0; var16 < var14; var16++) {
         int var18 = var16 + 1;
         int var19 = var18 * var7;
         int var17 = var4 + var19;
         int var21 = var3 + var5;
         int var22 = var17 + 1;
         var1.fill(var3, var17, var21, var22, -14671582);
         int var20 = var3 + 12;
         int var24 = var6 - 12;
         int var23 = Math.max(1, var24);
         var var26 = this.children;
         Object var27 = var26.get(var16);
         Object var25 = var9.apply((String)var27);
         var var30 = this.children;
         Object var31 = var30.get(var16);
         Object var28 = var10.apply((String)var31);
         boolean var32 = this.isRowHovered(var3, var17, var5, var8, var11, var12, var13);
         drawLabel(var1, var2, var20, var17, var23, var8, (String)var25, (String)var28, var32);
      }
   }

   public ConfigExpandButton expandButton() {
      return this.expandButton;
   }

   public void draw(
      GuiGraphicsExtractor var1,
      Font var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      UnaryOperator<String> var9,
      int var10,
      int var11,
      boolean var12
   ) {
      this.draw(var1, var2, var3, var4, var5, var6, var7, var8, var9, var0 -> "", var10, var11, var12);
   }

   public void setBounds(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.cardX = var1;
      this.cardY = var2;
      this.cardWidth = var3;
      this.cardHeight = var4;
      this.clipTop = var5;
      this.clipBottom = var6;
   }

   private static void drawLabel(GuiGraphicsExtractor var0, Font var1, int var2, int var3, int var4, int var5, String var6, String var7, boolean var8) {
      int var9 = var2 + 21;
      int var10 = var3 + Math.max(4, (var5 - 22) / 2);
      var0.text(var1, ConfigUi.fitText(var1, var6, var4), var9, var10, -1);
      if (!var7.isBlank()) {
         var0.text(var1, ConfigUi.fitText(var1, var7, var4), var9, var10 + 12, -5197390);
      }
   }

   private boolean isRowHovered(int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      byte var8;
      if (var7 && var6 >= this.clipTop && var6 < this.clipBottom && ConfigUi.contains(var5, var6, var1, var2, var3, var4)) {
         var8 = 1;
      } else {
         var8 = 0;
      }

      return (var8 != 0);
   }

   public ConfigExpandableCard(String var1, String[] var2) {
      this.title = var1;
      this.children = List.of(var2);
      ConfigToggleButton var3 = new ConfigToggleButton();
      this.valueButton = var3;
      ConfigExpandButton var4 = new ConfigExpandButton(0, 0, 18, Component.empty(), false, 0, 0, () -> this.toggleExpanded());
      this.expandButton = var4;
   }

   public int visibleChildCount() {
      int var1;
      if (this.isExpanded()) {
         var1 = this.children.size();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public boolean toggleAt(double var1, double var3) {
      if (!(var3 < this.clipTop)
         && !(var3 >= this.clipBottom)
         && !(var3 >= this.cardY + this.headerHeight)
         && ConfigUi.contains(var1, var3, this.cardX, this.cardY, this.cardWidth, this.cardHeight)) {
         this.toggleExpanded();
         return true;
      } else {
         return false;
      }
   }

   public void resetCollapsed() {
      this.expanded = false;
   }

   public int height(int var1, int var2) {
      return var2 + this.visibleChildCount() * var1;
   }

   public ConfigToggleButton valueButton() {
      return this.valueButton;
   }
}
