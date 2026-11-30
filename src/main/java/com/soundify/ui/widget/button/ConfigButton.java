package com.soundify.ui.widget.button;

import com.soundify.ui.widget.ConfigClippedWidget;
import com.soundify.ui.widget.ConfigUi;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class ConfigButton extends ConfigClippedWidget {
   private boolean navigation;
   private int iconTextureHeight;
   private int iconTextureWidth;
   private final Runnable action;
   private Identifier iconTexture;
   private final ConfigHoverAnimation hoverAnimation;
   private final boolean bordered;
   private ConfigButtonTemplate template = ConfigUi.BUTTON_TEMPLATE;
   private boolean selected;

   @Override
   public void onClick(MouseButtonEvent var1, boolean var2) {
      if (this.active) {
         this.action.run();
      }
   }

   public void setSelected(boolean var1) {
      this.selected = var1;
   }

   private static int darzujwpfpztanjs(int var0, int var1) {
      return var0 ^ var1;
   }

   public void setIconTexture(Identifier var1, int var2, int var3) {
      this.iconTexture = var1;
      this.iconTextureWidth = Math.max(1, var2);
      this.iconTextureHeight = Math.max(1, var3);
   }

   public ConfigButton(int var1, int var2, int var3, int var4, Component var5, Runnable var6, boolean var7, boolean var8, int var9, int var10) {
      super(var1, var2, var3, var4, var5, var9, var10);
      ConfigHoverAnimation var11 = new ConfigHoverAnimation();
      this.hoverAnimation = var11;
      this.action = var6;
      this.bordered = var7;
      this.selected = var8;
      this.setClipBounds(var9, var10);
   }

   private int textColor(boolean var1) {
      if (this.bordered) {
         return this.template.textColor(this.active, var1);
      }

      if (!this.active) {
         return -3092014;
      }

      if (this.selected) {
         return -1;
      }

      int var2;
      if (var1) {
         var2 = -1;
      } else {
         var2 = -3092014;
      }

      return var2;
   }

   public ConfigButton(int var1, int var2, int var3, int var4, Component var5, Runnable var6) {
      this(var1, var2, var3, var4, var5, var6, true, false);
   }

   public void setTemplate(ConfigButtonTemplate var1) {
      this.template = var1;
   }

   public void setNavigationStyle() {
      this.navigation = true;
   }

   @Override
   protected void drawWidget(GuiGraphicsExtractor var1, int var2, int var3, float var4, int var5) {
      int var6;
      int var7;
      int var8;
      int var9;
      boolean var10;
      byte var16;
      int var33;
      label113: {
         var33 = 2126169948 ^ 193637873 ^ 1903261727 ^ var5;
         var33 = 727909607 ^ var33;
         var6 = this.getX();
         var33 = 391990187 ^ var33;
         var7 = this.getY();
         var33 = 1558691315 ^ var33;
         var8 = this.getWidth();
         var33 = 1024472200 ^ var33;
         var9 = this.getHeight();
         var33 = 1111133227 ^ var33;
         var10 = this.isHighlighted(var2, var3);
         var33 = 1507140397 ^ var33;
         if (!this.selected) {
            var33 = 1728549801 ^ var33;
            if (!var10) {
               label107:
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var33)) {
                     case 87622049:
                     default:
                        throw com.soundify.internal.Failures.propagate(new IOException());
                     case 217042684:
                        var33 ^= 694649457;
                     case 222783437:
                        break label107;
                     case 800900073:
                  }
               }

               var16 = 0;
               var33 = 1147938548 ^ var33;
               break label113;
            }

            var33 = 1041318293 ^ var33;
         } else {
            var33 = darzujwpfpztanjs(var33, 1494667836);
         }

         var16 = 1;
         var33 = darzujwpfpztanjs(var33, 1394271504);
      }

      var33 = 1116228416 ^ var33;
      var33 = 151937083 ^ var33;
      ConfigButtonTemplate.Palette var11 = this.template.palette(this.active, this.selected, this.hoverAnimation.update(var10, System.nanoTime()));
      var33 = 11863320 ^ var33;
      if (this.bordered) {
         var33 = 271645067 ^ var33;
         this.template.draw(var1, var6, var7, var8, var9, var11);
         var33 = 778947527 ^ var33;
      } else {
         var33 = 472799939 ^ var33;
         if (this.navigation) {
            var33 = 714359101 ^ var33;
            if (this.active) {
               var33 = 1611794783 ^ var33;
               if (var16 != 0) {
                  var33 = 669688423 ^ var33;
                  ConfigUi.NAVIGATION_TEMPLATE.draw(var1, var6, var7, var8, var9, this.selected);
                  var33 = 1327465098 ^ var33;
               } else {
                  var33 = 1760895213 ^ var33;
               }
            } else {
               var33 = darzujwpfpztanjs(var33, 149367218);
            }
         } else {
            label98:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var33)) {
                  case 107050117:
                     break;
                  case 125631406:
                     var33 ^= 577988751;
                  case 388919565:
                     break label98;
                  case 602501713:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
               }
            }
         }
      }

      if (this.iconTexture != null) {
         var33 = 263739742 ^ var33;
         int var12 = Math.min(this.iconTextureWidth, Math.max(1, var8 - 4));
         var33 = 659156478 ^ var33;
         int var13 = Math.min(this.iconTextureHeight, Math.max(1, var9 - 4));
         var33 = 976979550 ^ var33;
         var1.blit(
            RenderPipelines.GUI_TEXTURED,
            this.iconTexture,
            var6 + (var8 - var12) / 2,
            var7 + (var9 - var13) / 2,
            0.0F,
            0.0F,
            var12,
            var13,
            this.iconTextureWidth,
            this.iconTextureHeight,
            this.iconTextureWidth,
            this.iconTextureHeight
         );
         var33 = 1621974562 ^ var33;
      } else {
         var33 = darzujwpfpztanjs(var33, 551842865);
         int var20;
         if (this.bordered) {
            var33 = 1755059286 ^ var33;
            var20 = var11.text();
            var33 = 1623037333 ^ var33;
         } else {
            label88:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var33)) {
                  case 208040602:
                     var33 ^= 550445564;
                     break label88;
                  case 506094526:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
                  case 737869267:
                     break;
                  case 1133761979:
                     break label88;
               }
            }

            var20 = this.textColor((var16 != 0));
            var33 = 686727231 ^ var33;
         }

         var33 = 507883605 ^ var33;
         Font var22 = Minecraft.getInstance().font;
         var33 = 1724981183 ^ var33;
         String var14 = this.getMessage().getString();
         var33 = 2047444129 ^ var33;
         if (this.navigation) {
            var33 = 182755712 ^ var33;
            var14 = ConfigUi.navigationLabel(var14);
            var33 = 1101237083 ^ var33;
         } else {
            label80:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var33)) {
                  case 130506398:
                     var33 ^= 1262955227;
                     break label80;
                  case 909511470:
                     break;
                  case 1183862006:
                     break label80;
                  case 2144145916:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
               }
            }
         }

         byte var19;
         if (this.navigation) {
            var33 = 840831729 ^ var33;
            var19 = 26;

            label71:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var33)) {
                  case 48539285:
                     var33 ^= 536777290;
                  case 861585683:
                     break label71;
                  case 1258121020:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
                  case 1832128006:
               }
            }
         } else {
            var33 = darzujwpfpztanjs(var33, 982113240);
            var19 = 4;
            var33 = 392780643 ^ var33;
         }

         var33 = 707963066 ^ var33;
         String var15 = ConfigUi.fitText(var22, var14, Math.max(1, var8 - var19 * 2));
         var33 = 1528780362 ^ var33;
         int var18;
         if (this.navigation) {
            var33 = 920807317 ^ var33;
            var18 = var6 + var19;
            var33 = 1822642768 ^ var33;
         } else {
            var33 = 17429289 ^ var33;
            var18 = var6 + (var8 - var22.width(var15)) / 2;
            var33 = 1531496172 ^ var33;
         }

         var33 = 579542946 ^ var33;
         int var17;
         if (this.bordered) {
            var33 = 2090587763 ^ var33;
            var17 = this.template.faceHeight(var9);
            var33 = 1844851293 ^ var33;
         } else {
            var33 = 120882458 ^ var33;
            var17 = var9;
            var33 = 374956340 ^ var33;
         }

         var33 = 1859372689 ^ var33;
         byte var21;
         if (!this.bordered) {
            var33 = 1656218626 ^ var33;
            var21 = 1;
            var33 = 130713393 ^ var33;
         } else {
            var33 = 940927504 ^ var33;
            var21 = 0;
            var33 = 1567099171 ^ var33;
         }

         var1.text(var22, var15, var18, var7 + (var17 - 8) / 2, var20, (var21 != 0));
         var33 = 208555694 ^ var33;
      }
   }

   public ConfigButton(int var1, int var2, int var3, int var4, Component var5, Runnable var6, boolean var7, boolean var8) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, Integer.MIN_VALUE, Integer.MAX_VALUE);
   }
}
