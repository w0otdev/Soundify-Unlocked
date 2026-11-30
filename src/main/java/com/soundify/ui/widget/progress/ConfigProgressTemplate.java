package com.soundify.ui.widget.progress;

import com.soundify.ui.widget.ConfigUi;
import com.soundify.ui.widget.button.ConfigButtonTemplate;
import com.soundify.ui.widget.input.ConfigInputTemplate;
import java.util.Random;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigProgressTemplate {
   private final ConfigButtonTemplate.Palette palette;
   private final ConfigInputTemplate track;
   private static final int INSET = 2;
   private final ConfigButtonTemplate fill;
   private static final int TEXT_PADDING = 5;

   private static int rhfcdhctdvxeykua(int var0) {
      return var0 ^ 580731128;
   }

   public ConfigProgressTemplate(ConfigInputTemplate var1, ConfigButtonTemplate var2, ConfigButtonTemplate.Palette var3) {
      this.track = var1;
      this.fill = var2;
      this.palette = var3;
   }

   public void draw(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, float var7, String var8, int var9) {
      int var16 = 1270561074 ^ 1714295309 ^ 1874143027 ^ var9;
      var16 = 950626168 ^ var16;
      if (var5 > 4) {
         var16 = 2120761293 ^ var16;
         if (var6 > 4) {
            var16 = 1221202985 ^ var16;
            this.track.draw(var1, var3, var4, var5, var6);
            var16 = 1246517819 ^ var16;
            float var14;
            if (Float.isFinite(var7)) {
               var16 = 1978630846 ^ var16;
               var14 = Math.max(0.0F, Math.min(1.0F, var7));
               var16 = 736338444 ^ var16;
            } else {
               var16 = 1064012186 ^ var16;
               var14 = 0.0F;
               var16 = 1634183464 ^ var16;
            }

            var16 = 1822531019 ^ var16;
            int var10 = Math.round((var5 - 4) * var14);
            var16 = 481119878 ^ var16;
            if (var10 > 0) {
               var16 = 725392747 ^ var16;
               this.fill.draw(var1, var3 + 2, var4 + 2, var10, var6 - 4, this.palette);
               var16 = 161602963 ^ var16;
            } else {
               var16 = rhfcdhctdvxeykua(var16);
            }

            String var11 = ConfigUi.fitText(var2, var8, var5 - 10);
            var16 = 2047114079 ^ var16;
            int var12 = var3 + (var5 - var2.width(var11)) / 2;
            var16 = 1159239622 ^ var16;
            int var13 = var4 + (var6 - 8) / 2;
            var16 = 1306396129 ^ var16;
            var1.text(var2, var11, var12 + 1, var13 + 1, -16777216, false);
            var16 = 1933579651 ^ var16;
            var1.text(var2, var11, var12, var13, this.palette.text(), false);
            var16 = 1603576398 ^ var16;
            return;
         }

         var16 = 1912365400 ^ var16;
      } else {
         var16 = 261381781 ^ var16;
      }
   }

}
