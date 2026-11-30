package com.soundify.ui.widget.slider;

import com.soundify.ui.widget.ConfigClippedWidget;
import com.soundify.ui.widget.ConfigUi;
import java.util.Random;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public abstract class AbstractConfigSlider extends ConfigClippedWidget {
   protected abstract void updateFromMouse(double var1);

   @Override
   public void onClick(MouseButtonEvent var1, boolean var2) {
      if (this.active && this.isMouseOver(var1.x(), var1.y())) {
         this.setFocused(true);
         this.selectHandle(var1.x());
         this.updateFromMouse(var1.x());
      }
   }

   @Override
   public boolean isMouseOver(double var1, double var3) {
      byte var5;
      if (super.isMouseOver(var1, var3) && ConfigUi.SLIDER_TEMPLATE.containsTrack(this.getX(), this.getY(), this.getWidth(), this.getHeight(), var1, var3)) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      return (var5 != 0);
   }

   protected abstract void adjustStep(int var1, int var2);

   @Override
   public boolean keyPressed(KeyEvent var1) {
      if (!this.active) {
         return false;
      }

      if (var1.key() != 80 && var1.key() != 79) {
         return super.keyPressed(var1);
      }

      byte var2;
      if (var1.key() == 80) {
         var2 = -1;
      } else {
         var2 = 1;
      }

      this.adjustStep(var2, 1510752993);
      return true;
   }

   protected final double mouseProgress(double var1, int var3) {
      int var6 = 1189905353 ^ 1640548777 ^ 1673693594 ^ var3;
      var6 = 653493025 ^ var6;
      return ConfigUi.SLIDER_TEMPLATE.progressAt(this.getX(), this.getWidth(), var1);
   }

   protected AbstractConfigSlider(int var1, int var2, int var3, int var4, int var5, int var6) {
      super(var1, var2, var3, var4, Component.empty(), var5, var6);
   }

   @Override
   protected void onDrag(MouseButtonEvent var1, double var2, double var4) {
      if (this.active) {
         this.updateFromMouse(var1.x());
      }
   }

   protected void selectHandle(double var1) {
   }
}
