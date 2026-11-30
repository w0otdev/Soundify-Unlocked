package com.soundify.ui.widget.button;

import com.soundify.ui.widget.ConfigClippedWidget;
import com.soundify.ui.widget.ConfigUi;
import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class ConfigToggleButton extends ConfigClippedWidget {
   public static final int HEIGHT = 16;
   private boolean enabled;
   private Runnable action = () -> {};
   public static final int WIDTH = 30;

   public ConfigToggleButton() {
      super(0, 0, 30, 16, Component.empty(), Integer.MIN_VALUE, Integer.MAX_VALUE);
   }

   @Override
   public void onClick(MouseButtonEvent var1, boolean var2) {
      if (this.active) {
         this.action.run();
      }
   }

   public void configure(int var1, int var2, boolean var3, Component var4, int var5, int var6, Runnable var7) {
      this.setX(var1);
      this.setY(var2);
      this.setMessage(var4);
      this.enabled = var3;
      this.setClipBounds(var5, var6);
      this.action = var7;
   }

   @Override
   protected void drawWidget(GuiGraphicsExtractor var1, int var2, int var3, float var4, int var5) {
      int var7 = 621172911 ^ 1074493518 ^ 988851616 ^ var5;
      var7 = 961059824 ^ var7;
      ConfigUi.TOGGLE_TEMPLATE.draw(var1, this.getX(), this.getY(), this.enabled, this.isHighlighted(var2, var3));
      var7 = 1382911168 ^ var7;
   }
}
