package com.soundify.ui.widget.dropdown;

import com.soundify.ui.widget.ConfigClippedWidget;
import com.soundify.ui.widget.ConfigUi;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.util.Random;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class ConfigDropdownButton extends ConfigClippedWidget {
   private final Runnable action;
   private final boolean open;
   private final BooleanSupplier hoverBlocked;

   private static int sykjjyonazwdxkae(int var0, int var1) {
      return var1 ^ var0;
   }

   public ConfigDropdownButton(int var1, int var2, int var3, int var4, String var5, boolean var6, int var7, int var8, BooleanSupplier var9, Runnable var10) {
      super(var1, var2, var3, var4, Component.literal(var5), var7, var8);
      this.open = var6;
      this.hoverBlocked = var9;
      this.action = var10;
   }

   @Override
   public void onClick(MouseButtonEvent var1, boolean var2) {
      if (this.active) {
         this.action.run();
      }
   }

   @Override
   protected void drawWidget(GuiGraphicsExtractor var1, int var2, int var3, float var4, int var5) {
      byte var6;
      int var22;
      label51: {
         var22 = 1995336583 ^ 731310482 ^ 1366113404 ^ var5;
         var22 = 868405222 ^ var22;
         if (!this.hoverBlocked.getAsBoolean()) {
            var22 = 1556129808 ^ var22;
            if (this.isMouseOver(var2, var3)) {
               var22 = 482456712 ^ var22;
               var6 = 1;
               var22 = sykjjyonazwdxkae(var22, 918629288);
               break label51;
            }

            var22 = 1153673068 ^ var22;
         } else {
            var22 = sykjjyonazwdxkae(var22, 402853756);
         }

         var6 = 0;
         var22 = 1858287692 ^ var22;
      }

      ConfigDropdownTemplate var7;
      Font var8;
      int var9;
      int var10;
      int var11;
      int var12;
      String var13;
      boolean var14;
      byte var15;
      label44: {
         var22 = 1314451934 ^ var22;
         var7 = ConfigUi.DROPDOWN_TEMPLATE;
         var8 = Minecraft.getInstance().font;
         var22 = 1737205450 ^ var22;
         var9 = this.getX();
         var10 = this.getY();
         var11 = this.getWidth();
         var12 = this.getHeight();
         var13 = this.getMessage().getString();
         var14 = this.active;
         if (!this.open) {
            var22 = 1436144765 ^ var22;
            if (var6 == 0) {
               var22 = 1079899197 ^ var22;
               var22 = 1404712284 ^ var22;
               if (!this.isFocused()) {
                  label32:
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var22)) {
                        case 143162357:
                           var22 ^= 1400655891;
                        case 323800532:
                           break label32;
                        case 553668986:
                           break;
                        case 949434674:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IOException());
                     }
                  }

                  var15 = 0;
                  var22 = 1982074306 ^ var22;
                  break label44;
               }

               var22 = 925653415 ^ var22;
            } else {
               label41:
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var22)) {
                     case 110856439:
                        var22 ^= 617322694;
                        break label41;
                     case 144044862:
                     default:
                        throw com.soundify.internal.Failures.propagate(new IOException());
                     case 230680184:
                        break;
                     case 1471991867:
                        break label41;
                  }
               }
            }
         } else {
            var22 = sykjjyonazwdxkae(var22, 1901219003);
         }

         var15 = 1;
         var22 = sykjjyonazwdxkae(var22, 309593206);
      }

      var7.drawButton(var1, var8, var9, var10, var11, var12, var13, var14, (var15 != 0));
      var22 = 1786564090 ^ var22;
   }

}
