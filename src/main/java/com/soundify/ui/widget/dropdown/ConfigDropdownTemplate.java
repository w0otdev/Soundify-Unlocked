package com.soundify.ui.widget.dropdown;

import com.soundify.ui.widget.ConfigUi;
import com.soundify.ui.widget.button.ConfigArrowTemplate;
import com.soundify.ui.widget.button.ConfigButtonTemplate;
import com.soundify.ui.widget.scroll.ConfigScrollbarRenderer;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class ConfigDropdownTemplate {
   private final ConfigButtonTemplate selectedButton;
   private final ConfigDropdownTemplate.Palette palette;
   private final ConfigButtonTemplate button;

   public ConfigDropdownTemplate(ConfigButtonTemplate var1, ConfigButtonTemplate var2, ConfigDropdownTemplate.Palette var3) {
      this.button = var1;
      this.selectedButton = var2;
      this.palette = var3;
   }

   private static int hckpaalpuefddmkm(int var0, int var1) {
      return var0 ^ var1;
   }

   public ConfigDropdownTemplate(ConfigButtonTemplate var1, ConfigDropdownTemplate.Palette var2) {
      this(var1, var1, var2);
   }

   static {
      ByteBuffer.wrap(qaukaxohhvirysm()).asCharBuffer().toString();

   }

   public int contentWidth(Font var1, DropdownModal var2, boolean var3) {
      int var4 = 0;
      var var5 = var2.choices().iterator();

      while (true) {
         boolean var6 = var5.hasNext();
         if (!var6) {
            byte var10;
            if (var3) {
               var10 = 8;
            } else {
               var10 = 0;
            }

            return var4 + 18 + var10;
         }

         Object var7 = var5.next();
         String var11 = ((DropdownModal.Choice)var7).label();
         int var9 = var1.width(var11);
         int var8 = Math.max(var4, var9);
         var4 = var8;
      }
   }

   private static byte[] qaukaxohhvirysm() {
      return new byte[0];
   }

   public void drawButton(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, String var7, boolean var8, boolean var9) {
      this.button.draw(var1, var3, var4, var5, var6, var8, var9);
      int var10 = this.button.textColor(var8, var9);
      int var11 = this.button.faceHeight(var6);
      ConfigArrowTemplate.outlineDown(var1, var3 + var5 - 10, var4 + var11 / 2 - 2, 4, var10);
      var1.text(var2, ConfigUi.fitText(var2, var7, Math.max(1, var5 - 24)), var3 + 6, var4 + (var11 - 8) / 2, var10, false);
   }

   public void drawMenu(
      GuiGraphicsExtractor var1, Font var2, DropdownModal var3, ConfigDropdownTemplate.Layout var4, boolean var5, String var6, int var7, int var8
   ) {
      int var12 = var4.x();
      int var14 = var4.y();
      int var16 = var4.x();
      int var19 = var4.width();
      int var20 = var4.y();
      int var25 = var4.height();
      ConfigDropdownTemplate.Palette var26 = this.palette;
      var1.fill(var12, var14, var16 + var19, var20 + var25, var26.outline());
      int var17 = var4.x();
      int var21 = var4.width();
      int var22 = var4.y();
      int var27 = var4.height();
      ConfigDropdownTemplate.Palette var28 = this.palette;
      int var29 = var28.background();
      var1.fill(var4.x() + 1, var4.y() + 1, var17 + var21 - 1, var22 + var27 - 1, var29);
      if (var3.choices().isEmpty()) {
         int var30 = this.palette.muted();
         var1.text(var2, var6, var4.x() + 8, var4.y() + 8, var30);
      } else {
         int var9 = var4.x() + 2;
         int var11;
         if (var4.maxScroll() > 0) {
            var11 = var4.scrollbarX() - 2;
         } else {
            var11 = var4.x() + var4.width() - 2;
         }

         int var10 = Math.max(1, var11 - var9);
         int var23 = var4.visibleRows();
         int var31 = var4.rowHeight();
         Runnable var32 = () -> {
            int var70 = 1507675844;
            var70 = 1509974321;
            int var21x = var4.visibleRows();
            byte var37;
            if (var4.pixelOffset() > 0) {
               var70 = 218597178;
               var37 = 1;
               var70 = 705854862;
            } else {
               var70 = 719543482;
               var37 = 0;
               var70 = 705854862;
            }

            int var13x = var21x + var37;
            var70 = 270476204;
            int var14x = 0;
            var70 = 1318404520;

            while (true) {
               if (var14x < var13x) {
                  var70 = 1917298465 ^ var70;
                  int var22x = var4.scroll();
                  int var23x = var22x + var14x;
                  var var38 = var3.choices();
                  int var39 = var38.size();
                  if (var23x < var39) {
                     int var15x;
                     int var16x;
                     boolean var17x;
                     Object var25x;
                     byte var31x;
                     label190: {
                        var70 = 90349609 ^ var70;
                        var var24x = var3.choices();
                        int var40 = var4.scroll();
                        int var41 = var40 + var14x;
                        var25x = var24x.get(var41);
                        var70 = 404242049 ^ var70;
                        int var26x = var4.y();
                        int var27x = var26x + 2;
                        int var51 = var4.rowHeight();
                        int var42 = var14x * var51;
                        int var28x = var27x + var42;
                        int var43 = var4.pixelOffset();
                        var15x = var28x - var43;
                        var70 = 1264345985 ^ var70;
                        int var29x = var4.rowHeight();
                        var16x = var29x - 2;
                        var70 = 1146837038 ^ var70;
                        String var44 = ((DropdownModal.Choice)var25x).value();
                        var17x = var3.isSelected(var44);
                        var70 = 651705742 ^ var70;
                        boolean var30x = ConfigUi.contains(var7, var8, var9, var15x, var10, var16x);
                        if (var30x) {
                           var70 = 1872264378 ^ var70;
                           var70 = 1218916857 ^ var70;
                           int var45 = var4.y();
                           int var46 = var45 + 2;
                           if (var8 >= var46) {
                              var70 = 1879961992 ^ var70;
                              var70 = 64281674 ^ var70;
                              int var47 = var4.y();
                              int var48 = var47 + 2;
                              int var52 = var4.visibleRows();
                              int var55 = var4.rowHeight();
                              int var53 = var52 * var55;
                              int var49 = var48 + var53;
                              if (var8 < var49) {
                                 var70 = 1775803943 ^ var70;
                                 var31x = 1;

                                 while (true) {
                                    switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                                       case 121527304:
                                          var70 ^= 757485021;
                                          break label190;
                                       case 1616398726:
                                          break;
                                       case 2037188174:
                                          break label190;
                                       case 2047584078:
                                       default:
                                          throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                                    }
                                 }
                              }

                              var70 = hckpaalpuefddmkm(var70, 1150315090);
                           } else {
                              var70 = 927549328 ^ var70;
                           }
                        } else {
                           var70 = hckpaalpuefddmkm(var70, 276171475);
                        }

                        var31x = 0;
                        var70 = 7256488 ^ var70;
                     }

                     var70 = 579528704 ^ var70;
                     ConfigButtonTemplate var35;
                     if (var17x) {
                        var70 = 1747401617 ^ var70;
                        var35 = this.selectedButton;

                        label174:
                        while (true) {
                           switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                              case 5785895:
                                 var70 ^= 934964884;
                                 break label174;
                              case 883249390:
                                 break;
                              case 1163170008:
                                 break label174;
                              case 1589560080:
                              default:
                                 throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                           }
                        }
                     } else {
                        var70 = 1165954836 ^ var70;
                        var35 = this.button;
                        var70 = 451041809 ^ var70;
                     }

                     var70 = 218295572 ^ var70;
                     String var50 = ((DropdownModal.Choice)var25x).value();
                     float var18x = var3.hoverProgress(var50, (var31x != 0), System.nanoTime());
                     var70 = 729213154 ^ var70;
                     ConfigButtonTemplate.Palette var19x = var35.palette(true, var17x, var18x);
                     var70 = 272069112 ^ var70;
                     if (var5) {
                        var70 = 877863400 ^ var70;
                        var35.draw(var1, var9, var15x, var10, var16x, var19x);
                        var70 = 1751348902 ^ var70;
                     } else {
                        label206: {
                           label165:
                           while (true) {
                              switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                                 case 21105570:
                                    var70 ^= 601522263;
                                    break label165;
                                 case 100516721:
                                 default:
                                    throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                                 case 621451989:
                                    break label165;
                                 case 2131597937:
                              }
                           }

                           if (!var17x) {
                              var70 = 1544627438 ^ var70;
                              if (var31x == 0) {
                                 while (true) {
                                    switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                                       case 118627189:
                                          var70 ^= 603714551;
                                          break label206;
                                       case 1430287373:
                                          break;
                                       case 1509535141:
                                          break label206;
                                       case 1887762230:
                                       default:
                                          throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                                    }
                                 }
                              }

                              var70 = 915895004 ^ var70;
                           } else {
                              var70 = 1787188786 ^ var70;
                           }

                           int var60 = var15x + var16x;
                           var70 = 592387990 ^ var70;
                           int var66;
                           if (var31x == 0) {
                              var70 = hckpaalpuefddmkm(var70, 110904551);
                              ConfigDropdownTemplate.Palette var64 = this.palette;
                              var66 = var64.selected();
                              var70 = 1677410427 ^ var70;
                           } else {
                              var70 = 1988073283 ^ var70;
                              ConfigDropdownTemplate.Palette var65 = this.palette;
                              var66 = var65.hovered();

                              label145:
                              while (true) {
                                 switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                                    case 163147907:
                                       var70 ^= 320377823;
                                       break label145;
                                    case 457578073:
                                    default:
                                       throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                                    case 966268154:
                                       break label145;
                                    case 1775741759:
                                 }
                              }
                           }

                           var1.fill(var9, var15x, var11, var60, var66);
                           var70 = 1397004833 ^ var70;
                        }
                     }

                     int var34x;
                     if (var5) {
                        var70 = 1659978434 ^ var70;
                        var34x = var19x.text();

                        label127:
                        while (true) {
                           switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                              case 85258018:
                                 var70 ^= 345896868;
                                 break label127;
                              case 109850660:
                              default:
                                 throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                              case 161217127:
                                 break label127;
                              case 609731549:
                           }
                        }
                     } else {
                        label133: {
                           var70 = hckpaalpuefddmkm(var70, 1820647087);
                           if (!var17x) {
                              var70 = 1361460364 ^ var70;
                              if (var31x == 0) {
                                 label120:
                                 while (true) {
                                    switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                                       case 36238721:
                                          var70 ^= 851440929;
                                       case 202640795:
                                          break label120;
                                       case 817981190:
                                          break;
                                       case 966442377:
                                       default:
                                          throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                                    }
                                 }

                                 ConfigDropdownTemplate.Palette var32x = this.palette;
                                 var34x = var32x.muted();
                                 var70 = 2037490276 ^ var70;
                                 break label133;
                              }

                              var70 = 343996848 ^ var70;
                           } else {
                              var70 = 1168557372 ^ var70;
                           }

                           ConfigDropdownTemplate.Palette var33x = this.palette;
                           var34x = var33x.text();
                           var70 = hckpaalpuefddmkm(var70, 1598992117);
                        }
                     }

                     var70 = 66680198 ^ var70;
                     int var36;
                     if (var5) {
                        var70 = 983769222 ^ var70;
                        var36 = var35.faceHeight(var16x);

                        label111:
                        while (true) {
                           switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                              case 209177415:
                                 var70 ^= 1947892657;
                                 break label111;
                              case 979348657:
                              default:
                                 throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                              case 1174913868:
                                 break label111;
                              case 1247875782:
                           }
                        }
                     } else {
                        label104:
                        while (true) {
                           switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                              case 227755232:
                                 var70 ^= 1500889171;
                                 break label104;
                              case 1007307698:
                              default:
                                 throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                              case 1599110445:
                                 break;
                              case 1797734652:
                                 break label104;
                           }
                        }

                        var36 = var16x;
                        var70 = 399285092 ^ var70;
                     }

                     var70 = 284256715 ^ var70;
                     String var20x = ((DropdownModal.Choice)var25x).label();
                     var70 = 1164480930 ^ var70;
                     int var61 = var10 - 12;
                     int var58 = Math.max(1, var61);
                     String var54 = ConfigUi.fitText(var2, var20x, var58);
                     var70 = 1668439222 ^ var70;
                     int var56 = var4.x();
                     int var57 = var56 + 8;
                     int var62 = var36 - 8;
                     int var63 = var62 / 2;
                     int var59 = var15x + var63;
                     byte var67;
                     if (!var5) {
                        var70 = 1945165171 ^ var70;
                        var67 = 1;

                        label88:
                        while (true) {
                           switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                              case 191227465:
                                 var70 ^= 486522983;
                              case 578378794:
                                 break label88;
                              case 746271796:
                              default:
                                 throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                              case 1709402099:
                           }
                        }
                     } else {
                        label96:
                        while (true) {
                           switch (ewghpsnuxtikprom.intfxjihstfbuyra(var70)) {
                              case 44017598:
                                 var70 ^= 906845073;
                                 break label96;
                              case 211760364:
                              default:
                                 throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                              case 1202438374:
                                 break;
                              case 1486951940:
                                 break label96;
                           }
                        }

                        var67 = 0;
                        var70 = 1493321349 ^ var70;
                     }

                     var1.text(var2, var54, var57, var59, var34x, (var67 != 0));
                     var70 = 1879806149 ^ var70;
                     var14x++;
                     var70 = 1398644815 ^ var70;
                     continue;
                  }

                  var70 = hckpaalpuefddmkm(var70, 2082390318);
               } else {
                  var70 = hckpaalpuefddmkm(var70, 240739855);
               }

               return;
            }
         };
         ConfigUi.scissor(var1, var9, var4.y() + 2, var10, var23 * var31, var32);
         int var13 = var4.scrollbarX();
         int var15 = var4.scrollbarY();
         int var18 = var4.scrollbarHeight();
         int var24 = var4.thumbHeight();
         int var33 = var4.maxScrollPixels();
         int var34 = var4.scrollPixels();
         ConfigScrollbarRenderer.draw(var1, var13, var15, var18, var24, var33, var34);
      }
   }

   public record Layout(int x, int y, int width, int rowHeight, int visibleRows, int itemCount, int scroll, int pixelOffset) {
      public int height() {
         return Math.max(this.rowHeight + 4, this.visibleRows * this.rowHeight + 4);
      }

      public int maxScroll() {
         return Math.max(0, this.itemCount - this.visibleRows);
      }

      public int maxScrollPixels() {
         return this.maxScroll() * this.rowHeight;
      }

      public int scrollbarX() {
         return this.x + this.width - 6 - 2;
      }

      public Layout(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         this(var1, var2, var3, var4, var5, var6, var7, 0);
      }

      static {

      }

      public int scrollPixels() {
         return this.scroll * this.rowHeight + this.pixelOffset;
      }

      public int scrollbarHeight() {
         return Math.max(0, this.height() - 6);
      }

      public int scrollbarY() {
         return this.y + 3;
      }

      public int thumbHeight() {
         int var1 = this.scrollbarHeight();
         return Math.min(var1, Math.max(12, var1 * this.visibleRows / Math.max(1, this.itemCount)));
      }

      public int choiceIndexAt(double var1, double var3) {
         if (!ConfigUi.contains(var1, var3, this.x, this.y, this.width, this.height())) {
            return -1;
         }

         if (this.maxScroll() > 0 && var1 >= this.scrollbarX() - 2) {
            return -1;
         }

         double var5 = var3 - this.y - 2.0;
         if (!(var5 < 0.0) && !(var5 >= this.visibleRows * this.rowHeight)) {
            double var7 = (var5 + this.scrollPixels()) / this.rowHeight;
            int var9;
            if ((int)var7 < this.itemCount) {
               var9 = (int)var7;
            } else {
               var9 = -1;
            }

            return var9;
         } else {
            return -1;
         }
      }
   }

   public record Palette(int background, int selected, int hovered, int text, int muted, int outline) {
      static {

      }
   }
}
