package com.soundify.ui.widget.slider;

import com.soundify.ui.config.ConfigI18n;
import com.soundify.ui.widget.ConfigUi;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.util.Locale;
import java.util.Random;
import java.util.function.DoubleConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public final class ConfigDecimalSlider extends AbstractConfigSlider {
   private final float max;
   private final DoubleConsumer onChange;
   private final boolean showValue;
   private int stepValue;
   private final float min;
   private final String valueSuffix;
   private final String label;
   private final float step;
   private final boolean showGrid;

   public void setValue(float var1) {
      this.setStepValue(this.stepFor(var1));
   }

   private float progress() {
      int var1 = this.maxStep();
      float var2;
      if (var1 == 0) {
         var2 = 0.0F;
      } else {
         var2 = (float)this.stepValue / var1;
      }

      return var2;
   }

   private String valueLabel() {
      int var1 = 0;
      float var2 = this.step;

      while (var1 < 4) {
         int var7 = Math.round(var2);
         float var3 = var2 - var7;
         float var4 = Math.abs(var3);
         if (!(var4 > 1.0E-4F)) {
            break;
         }

         float var5 = var2 * 10.0F;
         var2 = var5;
         var1++;
      }

      Locale var6 = Locale.ROOT;
      String var8 = "%." + Math.max(1, var1) + "f";
      Object[] var10 = new Object[]{this.value()};
      String var9 = this.valueSuffix;
      return String.format(var6, var8, var10) + var9;
   }

   private int stepFor(float var1) {
      float var2 = Math.max(this.min, Math.min(this.max, var1));
      return Math.max(0, Math.min(this.maxStep(), Math.round((var2 - this.min) / this.step)));
   }

   @Override
   protected void updateFromMouse(double var1) {
      this.setStepValue((int)Math.round(this.mouseProgress(var1, 893011621) * this.maxStep()));
   }

   private int maxStep() {
      return Math.round((this.max - this.min) / this.step);
   }

   public ConfigDecimalSlider(
      int var1,
      int var2,
      int var3,
      int var4,
      String var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      boolean var12,
      boolean var13,
      DoubleConsumer var14
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, "", var14);
   }

   public ConfigDecimalSlider(
      int var1,
      int var2,
      int var3,
      int var4,
      String var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      boolean var12,
      DoubleConsumer var13
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, true, var13);
   }

   private float value() {
      return this.min + this.stepValue * this.step;
   }

   @Override
   protected void adjustStep(int var1, int var2) {
      int var4 = 4814611 ^ 29453891 ^ 1915445701 ^ var2;
      var4 = 999995910 ^ var4;
      this.setStepValue(this.stepValue + var1);
      var4 = 92002533 ^ var4;
   }

   @Override
   protected void drawWidget(GuiGraphicsExtractor var1, int var2, int var3, float var4, int var5) {
      int var16 = 1078685688 ^ 147895339 ^ 1915445701 ^ var5;
      var16 = 94825843 ^ var16;
      ConfigSliderTemplate var6 = ConfigUi.SLIDER_TEMPLATE;
      Font var7 = Minecraft.getInstance().font;
      var16 = 1836977964 ^ var16;
      int var8 = this.getX();
      int var9 = this.getY();
      int var10 = this.getWidth();
      int var11 = this.getHeight();
      float var12 = this.progress();
      int var13;
      if (!this.showGrid) {
         var16 = 1695429648 ^ var16;
         var13 = 0;
         var16 = 1296872022 ^ var16;
      } else {
         var16 = 697966857 ^ var16;
         var13 = this.maxStep();

         label28:
         while (true) {
            switch (ewghpsnuxtikprom.intfxjihstfbuyra(var16)) {
               case 246275404:
                  var16 ^= 30975823;
                  break label28;
               case 666700327:
               default:
                  throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
               case 1239492100:
                  break;
               case 1609371420:
                  break label28;
            }
         }
      }

      String var14;
      if (this.showValue) {
         var16 = 960334602 ^ var16;
         var14 = this.valueLabel();
         var16 = zpnuwbnbaebqacjh(var16, 713324943);
      } else {
         var16 = zpnuwbnbaebqacjh(var16, 339747596);
         var14 = ConfigI18n.ui(this.label);
         var16 = 133812617 ^ var16;
      }

      var6.drawSingle(var1, var7, var8, var9, var10, var11, var12, var13, var14);
      var16 = 678691633 ^ var16;
   }

   public ConfigDecimalSlider(
      int var1, int var2, int var3, int var4, String var5, float var6, float var7, float var8, float var9, int var10, int var11, DoubleConsumer var12
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, false, var12);
   }

   public ConfigDecimalSlider(
      int var1,
      int var2,
      int var3,
      int var4,
      String var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      boolean var12,
      boolean var13,
      String var14,
      DoubleConsumer var15
   ) {
      super(var1, var2, var3, var4, var10, var11);
      this.label = var5;
      this.min = Math.min(var6, var7);
      this.max = Math.max(var6, var7);
      this.step = Math.max(1.0E-4F, var8);
      this.onChange = var15;
      this.showGrid = var12;
      this.showValue = var13;
      if (var14 == null) {
         var14 = "";
      }

      this.valueSuffix = var14;
      this.stepValue = this.stepFor(var9);
      this.updateMessage();
   }

   private static int zpnuwbnbaebqacjh(int var0, int var1) {
      return var0 ^ var1;
   }

   private void setStepValue(int var1) {
      int var2 = Math.max(0, Math.min(this.maxStep(), var1));
      if (this.stepValue != var2) {
         this.stepValue = var2;
         this.updateMessage();
         SliderTickSound.play();
         this.onChange.accept(this.value());
      }
   }

   private void updateMessage() {
      String var1 = ConfigI18n.ui(this.label);
      String var2;
      if (this.showValue) {
         var2 = " " + this.valueLabel();
      } else {
         var2 = "";
      }

      this.setMessage(Component.literal(var1 + var2));
   }

}
