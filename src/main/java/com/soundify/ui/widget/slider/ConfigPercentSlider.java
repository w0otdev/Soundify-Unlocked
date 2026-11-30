package com.soundify.ui.widget.slider;

import com.soundify.ui.config.ConfigI18n;
import com.soundify.ui.widget.ConfigUi;
import java.util.Random;
import java.util.function.IntConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public class ConfigPercentSlider extends AbstractConfigSlider {
   private final String valueSuffix;
   private final IntConsumer onChange;
   private int value;
   private final int min;
   private final int max;
   private final String label;
   private final boolean showGrid;

   private static int dmohzpntibdcmaxl(int var0, int var1) {
      return var1 ^ var0;
   }

   @Override
   protected void updateFromMouse(double var1) {
      int var3 = this.max - this.min;
      this.setValue((int)Math.round(this.min + this.mouseProgress(var1, 893011621) * var3));
   }

   @Override
   protected void adjustStep(int var1, int var2) {
      int var4 = 1660685852 ^ 474962668 ^ 1873106282 ^ var2;
      var4 = 2057510863 ^ var4;
      this.setValue(this.value + var1);
      var4 = 1462837262 ^ var4;
   }

   public ConfigPercentSlider(
      int var1, int var2, int var3, int var4, String var5, int var6, int var7, int var8, int var9, int var10, String var11, boolean var12, IntConsumer var13
   ) {
      super(var1, var2, var3, var4, var9, var10);
      this.label = var5;
      this.min = Math.min(var6, var7);
      this.max = Math.max(var6, var7);
      if (var11 == null) {
         var11 = "";
      }

      this.valueSuffix = var11;
      this.showGrid = var12;
      this.onChange = var13;
      this.value = this.clamp(var8);
      this.updateMessage();
   }

   private void updateMessage() {
      String var1 = this.valueSuffix;
      this.setMessage(Component.literal(ConfigI18n.ui(this.label) + " " + this.value + var1));
   }

   public ConfigPercentSlider(
      int var1, int var2, int var3, int var4, String var5, int var6, int var7, int var8, int var9, int var10, String var11, IntConsumer var12
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, false, var12);
   }

   public ConfigPercentSlider(int var1, int var2, int var3, int var4, String var5, int var6, int var7, int var8, int var9, int var10, IntConsumer var11) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, "%", var11);
   }

   private void setValue(int var1) {
      int var2 = this.clamp(var1);
      if (this.value != var2) {
         this.value = var2;
         this.updateMessage();
         SliderTickSound.play();
         this.onChange.accept(var2);
      }
   }

   private float progress() {
      return this.max == this.min ? 0.0F : (float)(this.value - this.min) / (this.max - this.min);
   }

   private int clamp(int var1) {
      return Math.max(this.min, Math.min(this.max, var1));
   }

   @Override
   protected void drawWidget(GuiGraphicsExtractor var1, int var2, int var3, float var4, int var5) {
      int var15 = 192389487 ^ 358514820 ^ 1873106282 ^ var5;
      var15 = 1652198523 ^ var15;
      ConfigSliderTemplate var6 = ConfigUi.SLIDER_TEMPLATE;
      Font var7 = Minecraft.getInstance().font;
      var15 = 1284164062 ^ var15;
      int var8 = this.getX();
      int var9 = this.getY();
      int var10 = this.getWidth();
      int var11 = this.getHeight();
      float var12 = this.progress();
      int var13;
      if (this.showGrid) {
         var15 = 95377307 ^ var15;
         var13 = this.max - this.min;
         var15 = dmohzpntibdcmaxl(var15, 1675208651);
      } else {
         var15 = dmohzpntibdcmaxl(var15, 1965388528);
         var13 = 0;
         var15 = 324240032 ^ var15;
      }

      var15 = 944107636 ^ var15;
      var6.drawSingle(var1, var7, var8, var9, var10, var11, var12, var13, this.value + this.valueSuffix);
      var15 = 1898351105 ^ var15;
   }
}
