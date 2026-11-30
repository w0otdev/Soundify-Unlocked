package com.soundify.ui.widget.slider;

import com.soundify.ui.config.ConfigI18n;
import com.soundify.ui.widget.ConfigUi;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.util.Locale;
import java.util.Random;
import java.util.function.BiConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class PitchRangeSlider extends AbstractConfigSlider {
   private static final int STEPS = 20;
   private boolean draggingMax;
   private int maxStep;
   private final BiConsumer<Float, Float> onChange;
   private int minStep;

   private String valueLabel() {
      float var1 = stepToPitch(this.minStep);
      float var2 = stepToPitch(this.maxStep);
      String var3;
      if (this.minStep == this.maxStep) {
         var3 = formatPitch(var1) + "x";
      } else {
         var3 = formatPitch(var1) + "-" + formatPitch(var2) + "x";
      }

      return var3;
   }

   private void setFocusedStep(int var1) {
      int var2 = clampStep(var1);
      if (this.draggingMax) {
         this.setPitchSteps(this.minStep, Math.max(this.minStep, var2));
      } else {
         this.setPitchSteps(Math.min(this.maxStep, var2), this.maxStep);
      }
   }

   private void setPitchSteps(int var1, int var2) {
      int var3 = clampStep(var1);
      int var4 = Math.max(var3, clampStep(var2));
      if (this.minStep != var3 || this.maxStep != var4) {
         this.minStep = var3;
         this.maxStep = var4;
         this.updateMessage();
         SliderTickSound.play();
         this.onChange.accept(stepToPitch(var3), stepToPitch(var4));
      }
   }

   public boolean keyPressed(KeyEvent var1, int var2) {
      int var5 = 966947841 ^ 129347191 ^ 1787762341 ^ var2;
      var5 = 1040458315 ^ var5;
      if (this.active) {
         var5 = 261619689 ^ var5;
         if (var1.key() == 43) {
            var5 = 128976751 ^ var5;
            byte var3;
            if (!this.draggingMax) {
               var5 = 1045540528 ^ var5;
               var3 = 1;
               var5 = 705149976 ^ var5;
            } else {
               label25:
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var5)) {
                     case 141127885:
                        var5 ^= 622202305;
                     case 1318002839:
                        var3 = 0;
                        var5 = 826285929 ^ var5;
                        break label25;
                     case 1393550495:
                        break;
                     case 1701616558:
                     default:
                        throw com.soundify.internal.Failures.propagate(new IOException());
                  }
               }
            }

            this.draggingMax = (var3 != 0);
            var5 = 702283486 ^ var5;
            return true;
         }

         var5 = qgomvyubnalkudav(var5, 1465775405);
      } else {
         var5 = 1489636036 ^ var5;
      }

      return super.keyPressed(var1);
   }

   @Override
   protected void onDrag(MouseButtonEvent var1, double var2, double var4) {
      if (this.active) {
         if (this.minStep == this.maxStep) {
            byte var6;
            if (var2 >= 0.0) {
               var6 = 1;
            } else {
               var6 = 0;
            }

            this.draggingMax = (var6 != 0);
         }

         this.updateFromMouse(var1.x());
      }
   }

   @Override
   protected void selectHandle(double var1) {
      this.draggingMax = this.isCloserToMax(var1);
   }

   private static int pitchToStep(float var0) {
      return clampStep(Math.round(Math.max(0.0F, Math.min(2.0F, var0)) * 10.0F));
   }

   private static int clampStep(int var0) {
      return Math.max(0, Math.min(20, var0));
   }

   @Override
   protected void updateFromMouse(double var1) {
      this.setFocusedStep((int)Math.round(this.mouseProgress(var1, 893011621) * 20.0));
   }

   private boolean isCloserToMax(double var1) {
      float var7 = this.minStep / 20.0F;
      int var3 = ConfigUi.SLIDER_TEMPLATE.handleX(this.getX(), this.getWidth(), var7);
      float var8 = this.maxStep / 20.0F;
      int var4 = ConfigUi.SLIDER_TEMPLATE.handleX(this.getX(), this.getWidth(), var8);
      if (this.minStep == this.maxStep) {
         byte var5;
         if (var1 > var4) {
            var5 = 1;
         } else {
            var5 = 0;
         }

         return (var5 != 0);
      } else {
         byte var6;
         if (Math.abs(var1 - var4) <= Math.abs(var1 - var3)) {
            var6 = 1;
         } else {
            var6 = 0;
         }

         return (var6 != 0);
      }
   }

   @Override
   protected void drawWidget(GuiGraphicsExtractor var1, int var2, int var3, float var4, int var5) {
      int var15 = 1903701436 ^ 276087627 ^ 1787762341 ^ var5;
      var15 = 336968430 ^ var15;
      ConfigSliderTemplate var6 = ConfigUi.SLIDER_TEMPLATE;
      Font var7 = Minecraft.getInstance().font;
      var15 = 1248942795 ^ var15;
      int var8 = this.getX();
      int var9 = this.getY();
      int var10 = this.getWidth();
      int var11 = this.getHeight();
      float var12 = this.minStep / 20.0F;
      float var13 = this.maxStep / 20.0F;
      var15 = 1462662340 ^ var15;
      var15 = 1912943988 ^ var15;
      var6.drawRange(var1, var7, var8, var9, var10, var11, var12, var13, 0.5F, this.valueLabel());
      var15 = 972113819 ^ var15;
   }

   @Override
   protected void adjustStep(int var1, int var2) {
      int var5 = 461657855 ^ 426055971 ^ 1787762341 ^ var2;
      var5 = 1218443763 ^ var5;
      int var3;
      if (this.draggingMax) {
         var5 = 278888297 ^ var5;
         var3 = this.maxStep;
         var5 = qgomvyubnalkudav(var5, 2085739153);
      } else {
         var5 = qgomvyubnalkudav(var5, 2042480927);
         var3 = this.minStep;
         var5 = 359886055 ^ var5;
      }

      this.setFocusedStep(var3 + var1);
      var5 = 1546703657 ^ var5;
   }

   private static float stepToPitch(int var0) {
      return clampStep(var0) / 10.0F;
   }

   public PitchRangeSlider(int var1, int var2, int var3, int var4, float var5, float var6, int var7, int var8, BiConsumer<Float, Float> var9) {
      super(var1, var2, var3, var4, var7, var8);
      this.onChange = var9;
      this.minStep = pitchToStep(var5);
      this.maxStep = Math.max(this.minStep, pitchToStep(var6));
      this.updateMessage();
   }

   private void updateMessage() {
      this.setMessage(Component.literal(ConfigI18n.ui("Pitch") + " " + this.valueLabel()));
   }

   private static String formatPitch(float var0) {
      Locale var1 = Locale.ROOT;
      Object[] var2 = new Object[]{var0};
      return String.format(var1, "%.1f", var2);
   }

   private static int qgomvyubnalkudav(int var0, int var1) {
      return var0 ^ var1;
   }
}
