package com.soundify.ui.widget.card;

import com.soundify.ui.widget.ConfigUi;
import com.soundify.ui.widget.button.ConfigButtonTemplate;
import java.nio.ByteBuffer;
import java.util.Random;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigGroupTemplate {
   private final int horizontalPadding;
   public static final int HEIGHT = 28;
   private final ConfigButtonTemplate surface;
   private final ConfigGroupTemplate.Palette palette;

   public ConfigGroupTemplate(ConfigGroupTemplate.Palette var1, int var2) {
      this.palette = var1;
      ConfigButtonTemplate.Palette var3 = new ConfigButtonTemplate.Palette(var1.background(), var1.outline(), var1.shadow(), var1.border(), var1.text());
      ConfigButtonTemplate var4 = new ConfigButtonTemplate(var3, var3, var3, 0);
      this.surface = var4;
      this.horizontalPadding = Math.max(0, var2);
   }

   static {
      ByteBuffer.wrap(jvksiwgdoflgxfs()).asCharBuffer().toString();

   }

   public int faceHeight(int var1) {
      return this.surface.faceHeight(var1);
   }

   private static byte[] jvksiwgdoflgxfs() {
      return new byte[0];
   }

   public void draw(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, String var7) {
      if (var5 > 0 && var6 > 0) {
         this.surface.draw(var1, var3, var4, var5, var6, true, false);
         if (var5 >= 3 && var6 >= 3) {
            String var8 = ConfigUi.fitText(var2, var7, var5 - this.horizontalPadding * 2);
            int var9 = var2.width(var8);
            int var10 = this.palette.text();
            var1.text(var2, var8, var3 + (var5 - var9) / 2, var4 + (this.faceHeight(var6) - 8) / 2, var10, false);
         }
      }
   }

   public record Palette(int background, int outline, int shadow, int border, int text) {
      static {

      }
   }
}
