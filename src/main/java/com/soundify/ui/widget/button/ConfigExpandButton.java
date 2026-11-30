package com.soundify.ui.widget.button;

import com.soundify.ui.widget.ConfigClippedWidget;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class ConfigExpandButton extends ConfigClippedWidget {
   private static final int ARROW_HEIGHT = 4;
   private boolean cardHovered;
   private final Runnable action;
   private boolean expanded;

   @Override
   public void onClick(MouseButtonEvent var1, boolean var2) {
      if (this.active) {
         this.action.run();
      }
   }

   private static int reshlfmnabmaifne(int var0, int var1) {
      return var1 ^ var0;
   }

   @Override
   protected void drawWidget(GuiGraphicsExtractor var1, int var2, int var3, float var4, int var5) {
      byte var8;
      int var17;
      label36: {
         label35: {
            var17 = 2053638051 ^ 1653958539 ^ 409907813 ^ var5;
            var17 = 1839861414 ^ var17;
            if (this.active) {
               var17 = 1793298028 ^ var17;
               if (this.cardHovered) {
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var17)) {
                        case 129954410:
                           var17 ^= 864111590;
                           break label35;
                        case 421642981:
                        default:
                           throw new RuntimeException();
                        case 919935539:
                           break;
                        case 1433214627:
                           break label35;
                     }
                  }
               }

               var17 = 151175299 ^ var17;
               if (this.isHighlighted(var2, var3)) {
                  var17 = 981699429 ^ var17;
                  break label35;
               }

               var17 = reshlfmnabmaifne(var17, 957416462);
            } else {
               var17 = reshlfmnabmaifne(var17, 1525697249);
            }

            var8 = 0;
            var17 = 1242942896 ^ var17;
            break label36;
         }

         var8 = 1;
         var17 = 1233601243 ^ var17;
      }

      var17 = 125040698 ^ var17;
      float var7;
      if (var8 != 0) {
         var17 = 692875596 ^ var17;
         var7 = 1.0F;
         var17 = reshlfmnabmaifne(var17, 80006200);
      } else {
         var17 = 309539809 ^ var17;
         var7 = 0.0F;
         var17 = 1073450645 ^ var17;
      }

      int var6 = animatedTextColor(var7);
      var17 = 566885581 ^ var17;
      var17 = 265944960 ^ var17;
      int var9 = this.getY();
      boolean var10 = this.expanded;
      var17 = 2001249542 ^ var17;
      ConfigArrowTemplate.solid(var1, this.getX() + this.getWidth() / 2, var9 + (this.getHeight() - 4) / 2, 4, var10, var6);
      var17 = 1395621028 ^ var17;
   }

   public void configure(int var1, int var2, Component var3, boolean var4, boolean var5, int var6, int var7) {
      this.setX(var1);
      this.setY(var2);
      this.setMessage(var3);
      this.expanded = var4;
      this.active = var5;
      this.cardHovered = false;
      this.setClipBounds(var6, var7);
   }

   private static int animatedTextColor(float var0) {
      return 0xFF000000 | (int)(208 + 47 * var0) << 16 | (int)(209 + 46 * var0) << 8 | (int)(210 + 45 * var0);
   }

   public ConfigExpandButton(int var1, int var2, int var3, Component var4, boolean var5, int var6, int var7, Runnable var8) {
      super(var1, var2, var3, var3, var4, var6, var7);
      this.expanded = var5;
      this.setClipBounds(var6, var7);
      this.action = var8;
   }

   public void setCardHovered(boolean var1) {
      this.cardHovered = var1;
   }
}
