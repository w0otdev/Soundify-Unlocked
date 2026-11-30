package com.soundify.ui.widget;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;

public abstract class ConfigClippedWidget extends AbstractWidget {
   private int clipBottom;
   private int clipTop;

   protected int renderClipRight() {
      return this.getX() + this.getWidth();
   }

   protected abstract void drawWidget(GuiGraphicsExtractor var1, int var2, int var3, float var4, int var5);

   public final boolean isHighlighted(double var1, double var3) {
      byte var5;
      if (!this.active || !this.isMouseOver(var1, var3) && (!this.isFocused() || !Minecraft.getInstance().getLastInputType().isKeyboard())) {
         var5 = 0;
      } else {
         var5 = 1;
      }

      return (var5 != 0);
   }

   @Override
   public boolean isMouseOver(double var1, double var3) {
      byte var5;
      if (!(var3 >= this.clipTop) || !(var3 < this.clipBottom) || !super.isMouseOver(var1, var3) && !this.isAdditionalMouseOver(var1, var3)) {
         var5 = 0;
      } else {
         var5 = 1;
      }

      return (var5 != 0);
   }

   protected int renderClipLeft() {
      return this.getX();
   }

   public final void setClipBounds(int var1, int var2) {
      this.clipTop = var1;
      this.clipBottom = var2;
   }

   @Override
   protected final void extractWidgetRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (this.getY() < this.clipBottom && this.getY() + this.getHeight() > this.clipTop) {
         if (this.clipTop == Integer.MIN_VALUE && this.clipBottom == Integer.MAX_VALUE) {
            this.drawWidget(var1, var2, var3, var4, 844206214);
         } else {
            int var6 = this.clipTop;
            int var7 = this.clipBottom;
            var1.enableScissor(this.renderClipLeft(), var6, this.renderClipRight(), var7);
            ConfigClippedWidget var10000 = this;
            GuiGraphicsExtractor var10001 = var1;
            int var10002 = var2;
            int var10003 = var3;
            float var10004 = var4;
            int var10005 = 844206214;

            try {
               var10000.drawWidget(var10001, var10002, var10003, var10004, var10005);
            } catch (Throwable var8) {
               var1.disableScissor();
               throw var8;
            }

            var1.disableScissor();
         }
      }
   }

   protected boolean isAdditionalMouseOver(double var1, double var3) {
      return false;
   }

   @Override
   protected void updateWidgetNarration(NarrationElementOutput var1) {
      this.defaultButtonNarrationText(var1);
   }

   protected ConfigClippedWidget(int var1, int var2, int var3, int var4, Component var5, int var6, int var7) {
      super(var1, var2, var3, var4, var5);
      this.setClipBounds(var6, var7);
   }
}
