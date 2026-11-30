package com.soundify.ui.config;

import com.soundify.config.ConfigStore;
import com.soundify.config.ReverbSettings;
import com.soundify.config.SoundifyConfig;
import com.soundify.ui.UiScale;
import com.soundify.ui.widget.ConfigClippedWidget;
import com.soundify.ui.widget.ConfigUi;
import com.soundify.ui.widget.button.ConfigButton;
import com.soundify.ui.widget.scroll.ConfigScrollbar;
import com.soundify.ui.widget.scroll.ConfigScrollbarRenderer;
import com.soundify.ui.widget.slider.AbstractConfigSlider;
import com.soundify.ui.widget.slider.ConfigDecimalSlider;
import com.soundify.ui.widget.slider.ConfigPercentSlider;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class ReverbSettingsScreen extends Screen {
   private int x;
   private int profileButtonsX;
   private ConfigButton presetButton;
   private int bottom;
   private static final int CONTROL_Y = 12;
   private int scrollbarDragOffset;
   private int panelWidth;
   private static final int SIDE_PADDING = 22;
   private long lastScrollFrameNanos;
   private static final int ROW_HEIGHT = 44;
   private int top;
   private static final int CONTROL_GAP = 8;
   private static final int CONTROL_HEIGHT = 20;
   private static byte[] yueqfucsex = phpaewusakqazks();
   private static final int HEADER_HEIGHT = 34;
   private final List<AbstractWidget> rowControls;
   private int targetScroll;
   private int tab;
   private int scroll;
   private boolean draggingScrollbar;
   private double animatedScroll;
   private boolean underwater;
   private final Screen parent;
   private final List<ReverbSettingsScreen.Row> rows;

   private static byte[] wfqpfleancemnox() {
      return new byte[]{
         -33,
         -108,
         68,
         16,
         66,
         91,
         61,
         102,
         22,
         96,
         40,
         75,
         99,
         25,
         76,
         17,
         71,
         81,
         66,
         19,
         75,
         31,
         102,
         67,
         49,
         34,
         100,
         11,
         51,
         29,
         120,
         45,
         84,
         101,
         61,
         63,
         89,
         115,
         72,
         118,
         70,
         10,
         58,
         81,
         100,
         48,
         71,
         123,
         49,
         29,
         2,
         113,
         21,
         65,
         33,
         3,
         121,
         39,
         51,
         34,
         57,
         63,
         117,
         107,
         100,
         0,
         34,
         80,
         82,
         23,
         103,
         83,
         123,
         10,
         78,
         35,
         65,
         74,
         90,
         48,
         4,
         40,
         30,
         40,
         112,
         29,
         37,
         10,
         65,
         38,
         68,
         85,
         58,
         103,
         22,
         97,
         44,
         2,
         102,
         11,
         74,
         89,
         64,
         95,
         66,
         30,
         79,
         2,
         99,
         65,
         55,
         41,
         99,
         2,
         51,
         24,
         124,
         109,
         81,
         50,
         59,
         58,
         94,
         113,
         72,
         119,
         66,
         23,
         63,
         5,
         98,
         42,
         64,
         37,
         49,
         79,
         6,
         126,
         16,
         73,
         39,
         27,
         126,
         100
      };
   }

   @Override
   public void onClose() {
      ConfigStore.save();
      this.minecraft.gui.setScreen(this.parent);
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      if (this.draggingScrollbar && var1.button() == 1) {
         this.draggingScrollbar = false;
         return true;
      } else {
         return super.mouseReleased(var1);
      }
   }

   private static byte[] myyybxgqubjboze() {
      return new byte[]{-35, -102, 65, 16, 64, 81, 63, 108, 18, 120, 47, 68, 97, 26, 73, 71, 75, 82, 70, 30, 77, 13};
   }

   @Override
   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      if (this.draggingScrollbar && var1.button() == 1) {
         this.updateScrollbarDrag(var1.y());
         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   private static String parameterHelp(ReverbSettings.Parameter var0) {
      return switch (var0) {
         case GAIN -> "Volume of the reflected sound; the original sound stays unchanged.";
         case DECAY -> "Base tail length. Room size and materials adjust the final duration.";
         case BRIGHTNESS -> "Treble level of the reverb. Lower values sound darker.";
         case DENSITY -> "How densely packed the reflections sound.";
         case DIFFUSION -> "How smoothly reflections blend together.";
         case EARLY_GAIN -> "Level of the first reflections from nearby surfaces.";
         case EARLY_DELAY -> "Base delay before the first reflections arrive.";
         case LATE_GAIN -> "Level of the diffuse reverb tail.";
         case LATE_DELAY -> "Base delay before the reverb tail builds up.";
         case BASS -> "Low-frequency reverb level. Requires extended reverb support.";
         case HF_DECAY -> "Treble tail duration relative to the main tail.";
         case LF_DECAY -> "Bass tail duration relative to the main tail. Requires extended reverb support.";
         default -> {
            MatchException var1 = new MatchException(null, null);
            throw var1;
         }
      };
   }

   private int maxScroll() {
      return Math.max(0, this.rows.size() * 44 + 12 - (this.bottom - this.top));
   }

   private static byte[] uphjsxahkuvljbc() {
      return new byte[]{
         -33,
         -108,
         70,
         0,
         77,
         94,
         59,
         118,
         16,
         123,
         40,
         92,
         97,
         20,
         67,
         92,
         65,
         86,
         68,
         23,
         75,
         5,
         100,
         84,
         62,
         115,
         98,
         12,
         53,
         18,
         120,
         39,
         86,
         47,
         50,
         46,
         95,
         99,
         78,
         119,
         70,
         28,
         56,
         66
      };
   }

   private static byte[] lkxgntsmwbejniv() {
      return new byte[]{-40, -104, 64, 19, 65, 64, 61, 99, 21, 98, 45, 69, 96, 12};
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if (var1.button() == 1 && this.maxScroll() > 0) {
         int var8 = this.top;
         if (ConfigUi.contains(var1.x(), var1.y(), this.scrollbarX(), var8, 6, this.bottom - this.top)) {
            int var7 = this.scroll;
            int var3 = ConfigScrollbar.thumbY(this.top, this.bottom - this.top, this.thumbHeight(), this.maxScroll(), var7);
            this.draggingScrollbar = true;
            int var6;
            if (var1.y() >= var3 && var1.y() < var3 + this.thumbHeight()) {
               var6 = (int)Math.round(var1.y()) - var3;
            } else {
               var6 = this.thumbHeight() / 2;
            }

            this.scrollbarDragOffset = var6;
            this.updateScrollbarDrag(var1.y());
            return true;
         }
      }

      if (var1.button() == 1) {
         var var4 = this.rowControls.stream();
         Predicate<GuiEventListener> var5 = var1x -> {
            byte var2x;
            if (var1x instanceof AbstractConfigSlider && var1x.isMouseOver(var1.x(), var1.y())) {
               var2x = 1;
            } else {
               var2x = 0;
            }

            return (var2x != 0);
         };
         if (var4.anyMatch(var5)) {
            this.targetScroll = this.scroll;
            this.animatedScroll = this.scroll;
         }
      }

      return super.mouseClicked(var1, var2);
   }

   private static byte[] gawulreqszkbfmv() {
      return new byte[]{-33, -108, 68, 2, 66, 81, 61, 116, 22, 125, 40, 92, 99, 13, 76, 69, 71, 85, 66, 29, 75, 5};
   }

   private static byte[] odeqjophsamlzek() {
      return new byte[]{
         -33,
         -108,
         70,
         22,
         77,
         88,
         59,
         97,
         16,
         96,
         40,
         75,
         97,
         31,
         67,
         8,
         65,
         27,
         68,
         26,
         75,
         4,
         100,
         87,
         62,
         115,
         98,
         22,
         53,
         8,
         120,
         51,
         86,
         44,
         50,
         53,
         95,
         97,
         78,
         117,
         70,
         6,
         56,
         7,
         107,
         50,
         65,
         41,
         55,
         82,
         2,
         116,
         23,
         14,
         46,
         20,
         127,
         33,
         53,
         61,
         57,
         40,
         119,
         109,
         107,
         3,
         36,
         91,
         84,
         0,
         103,
         28,
         121,
         27,
         65,
         62,
         71,
         90,
         92,
         53,
         4,
         40,
         28,
         51,
         127,
         75,
         35,
         18,
         71,
         34,
         68,
         30,
         56,
         119,
         25,
         121,
         42,
         68,
         96,
         9,
         74,
         89,
         66,
         31,
         77,
         5,
         73,
         8,
         101,
         71,
         55,
         125,
         97,
         19,
         60,
         26,
         122,
         60,
         87,
         36,
         59,
         39,
         92,
         96,
         71,
         52
      };
   }

   private int scrollbarX() {
      return this.x + this.panelWidth - 1 - 6;
   }

   private static byte[] iglmllyohqifmzm() {
      return new byte[0];
   }

   private void action(String var1, String var2, Runnable var3) {
      String var6;
      if (var1.equals("Preset")) {
         var6 = "Choose a starting sound for the selected profile.";
      } else {
         var6 = "Shared: balances environment detail and processing cost.";
      }

      var var4 = this.rows;
      ReverbSettingsScreen.Row var7 = new ReverbSettingsScreen.Row(var1, var6, 0.0F, 0.0F, 0.0F, 0.0F, "", null, var2, var3);
      var4.add(var7);
   }

   @Override
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.advanceScrollAnimation();
      ConfigUi.PANEL_TEMPLATE.backdrop(var1, this.width, this.height, 1711276032);
      ConfigUi.PANEL_TEMPLATE.drawContent(var1, this.x, 12, this.panelWidth, this.height - 24, 34);
      int var6 = this.x + 12;
      var1.text(this.font, ConfigUi.fitText(this.font, this.title.getString(), Math.max(1, this.profileButtonsX - this.x - 20)), var6, 24, -1, false);
      int var8 = this.bottom - this.top;
      ConfigUi.scissor(var1, this.x + 1, this.top, this.cardWidth(), var8, () -> {
         int var2x = 0;

         while (true) {
            var var13 = this.rows;
            int var14 = var13.size();
            if (var2x >= var14) {
               return;
            }

            int var5x = this.top;
            int var15 = var2x * 44;
            int var6x = var5x + var15;
            int var16 = this.scroll;
            int var3x = var6x - var16;
            int var7x = var3x + 44;
            int var17 = this.top;
            if (var7x > var17) {
               int var18 = this.bottom;
               if (var3x < var18) {
                  var var8x = this.rows;
                  Object var9x = var8x.get(var2x);
                  int var19 = this.x;
                  int var20 = var19 + 1;
                  int var28 = this.cardWidth();
                  ConfigUi.card(var1, var20, var3x, var28, 44, false);
                  int var10 = this.controlX();
                  int var21 = this.x;
                  int var11 = var10 - var21;
                  int var12 = var11 - 22;
                  int var4x = var12 - 8;
                  Font var22 = this.font;
                  Font var24 = this.font;
                  String var29 = ((ReverbSettingsScreen.Row)var9x).label;
                  String var30 = ConfigI18n.ui(var29);
                  String var25 = ConfigUi.fitText(var24, var30, var4x);
                  int var31 = this.x;
                  int var32 = var31 + 22;
                  int var37 = var3x + 11;
                  var1.text(var22, var25, var32, var37, -1, false);
                  Font var23 = this.font;
                  Font var26 = this.font;
                  String var33 = ((ReverbSettingsScreen.Row)var9x).help;
                  String var34 = ConfigI18n.ui(var33);
                  String var27 = ConfigUi.fitText(var26, var34, var4x);
                  int var35 = this.x;
                  int var36 = var35 + 22;
                  int var38 = var3x + 23;
                  var1.text(var23, var27, var36, var38, -5197390, false);
               }
            }

            var2x++;
         }
      });
      int var5 = this.top;
      int var7 = this.bottom - this.top;
      int var9 = this.scroll;
      ConfigScrollbarRenderer.draw(var1, this.scrollbarX(), var5, var7, this.thumbHeight(), this.maxScroll(), var9);
      ConfigUi.PANEL_TEMPLATE.divider(var1, this.x + 1, this.bottom, this.panelWidth - 2);
      super.extractRenderState(var1, var2, var3, var4);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (ConfigUi.contains(var1, var3, this.x, this.top, this.panelWidth, this.bottom - this.top)) {
         this.scrollTo(this.targetScroll - (int)Math.round(var7 * 24.0));
         return true;
      } else {
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   private static byte[] palkbmyhuxcajfr() {
      return new byte[]{-39, -108, 78, 98, 76, 68};
   }

   private static byte[] yecpxbpxdbzxvoo() {
      return new byte[]{
         -33,
         -97,
         65,
         20,
         76,
         91,
         60,
         99,
         24,
         102,
         40,
         64,
         102,
         29,
         66,
         11,
         70,
         25,
         76,
         28,
         75,
         15,
         99,
         85,
         63,
         112,
         101,
         20,
         61,
         14,
         120,
         56,
         81,
         46,
         51,
         54,
         88,
         99,
         70,
         115,
         70,
         13,
         63,
         5,
         106,
         48,
         70,
         49,
         63,
         73,
         2,
         116,
         16,
         77,
         47,
         7,
         120,
         47,
         61,
         50,
         57,
         102,
         112,
         60,
         106,
         9,
         35,
         86,
         92,
         18,
         103,
         82,
         126,
         92,
         64,
         33,
         64,
         94,
         84,
         57,
         4,
         32,
         27,
         39,
         126,
         94,
         36,
         22,
         79,
         40,
         68,
         90,
         63,
         104,
         24,
         97,
         45,
         7,
         104,
         30,
         74,
         89,
         69,
         89,
         76,
         82,
         78,
         22,
         109,
         86,
         55,
         51,
         102,
         1,
         61,
         16,
         125,
         45,
         95,
         103,
         59,
         63,
         91,
         98,
         70,
         106,
         67,
         25,
         49,
         81,
         98,
         53,
         69,
         52,
         63,
         84,
         7,
         127,
         30,
         68,
         39,
         76
      };
   }

   private void advanceScrollAnimation() {
      long var1 = System.nanoTime();
      if (this.lastScrollFrameNanos == 0L) {
         this.lastScrollFrameNanos = var1;
      } else {
         double var3 = Math.min(0.05, (var1 - this.lastScrollFrameNanos) / 1.0E9);
         this.lastScrollFrameNanos = var1;
         double var5 = this.targetScroll - this.animatedScroll;
         double var9;
         if (Math.abs(var5) < 0.1) {
            var9 = this.targetScroll;
         } else {
            var9 = this.animatedScroll + var5 * (1.0 - Math.exp(-16.0 * var3));
         }

         this.animatedScroll = var9;
         long var7 = Math.round(this.animatedScroll);
         if (this.scroll != (int)var7) {
            this.scroll = (int)var7;
            this.updateRowPositions();
         }
      }
   }

   private static byte[] ccjuarmckwccmbi() {
      return new byte[]{
         -35,
         -102,
         65,
         17,
         64,
         92,
         63,
         107,
         18,
         102,
         47,
         68,
         97,
         29,
         73,
         19,
         75,
         86,
         70,
         16,
         77,
         23,
         97,
         64,
         49,
         46,
         98,
         12,
         50,
         31,
         121,
         32,
         84,
         99,
         51,
         57,
         95,
         113,
         72,
         115,
         66,
         0,
         63,
         89,
         96,
         54,
         68,
         120,
         54,
         29,
         1,
         126,
         30,
         67,
         37,
         0,
         123,
         35,
         49,
         37,
         63,
         62,
         116,
         105,
         101,
         17,
         39,
         86,
         87,
         0,
         111,
         91,
         122,
         26,
         78,
         53,
         65,
         76,
         90,
         60,
         6,
         35,
         26,
         46,
         119,
         29,
         34,
         3,
         79,
         40,
         70,
         70,
         63,
         102,
         20,
         102,
         46,
         15,
         98,
         12,
         77,
         71,
         66,
         79,
         71,
         31,
         67,
         14,
         103,
         70,
         49,
         48,
         100,
         22,
         51,
         92,
         122,
         106,
         80,
         47,
         58,
         55,
         94,
         108,
         70,
         120,
         68,
         20,
         63,
         82,
         102,
         100,
         69,
         62,
         53,
         94,
         5,
         96,
         23,
         73,
         36,
         20,
         117,
         42,
         55,
         106
      };
   }

   private static byte[] phpaewusakqazks() {
      return new byte[]{
         16,
         83,
         118,
         114,
         117,
         6,
         8,
         51,
         33,
         39,
         25,
         22,
         81,
         76,
         123,
         4,
         114,
         8,
         117,
         71,
         122,
         83,
         84,
         23,
         6,
         101,
         81,
         86,
         4,
         73,
         73,
         121,
         102,
         116,
         10,
         109,
         108,
         53,
         127,
         44,
         119,
         71,
         8
      };
   }

   private void slider(String var1, String var2, float var3, float var4, float var5, float var6, String var7, DoubleConsumer var8) {
      var var10 = this.rows;
      ReverbSettingsScreen.Row var9 = new ReverbSettingsScreen.Row(var1, var2, var3, var4, var5, var6, var7, var8, "", null);
      var10.add(var9);
   }

   private void updateScrollbarDrag(double var1) {
      this.scroll = ConfigScrollbar.scrollForThumbY(this.top, this.bottom - this.top, this.thumbHeight(), this.maxScroll(), var1 - this.scrollbarDragOffset);
      this.targetScroll = this.scroll;
      this.animatedScroll = this.scroll;
      this.updateRowPositions();
   }

   private static byte[] addomsuposhwmeh() {
      return new byte[0];
   }

   private static String qualityName(ReverbSettings.Quality var0) {
      return ConfigI18n.ui(switch (var0) {
         case LOW -> "Low";
         case BALANCED -> "Balanced";
         case HIGH -> "High";
         default -> {
            MatchException var1 = new MatchException(null, null);
            throw var1;
         }
      });
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      switch (var1.key()) {
         case 74:
            this.scrollTo(0);
            break;
         case 75:
            this.scrollTo(this.targetScroll - (this.bottom - this.top));
            break;
         case 77:
            this.scrollTo(this.maxScroll());
            break;
         case 78:
            this.scrollTo(this.targetScroll + (this.bottom - this.top));
            break;
         default:
            return super.keyPressed(var1);
      }

      return true;
   }

   private void buildRows() {
      int var57 = 490752765;
      var57 = 318103165;
      ReverbSettings var2 = this.settings();
      var57 = 751452263;
      ReverbSettings.Profile var3 = var2.profile(this.underwater);
      var57 = 668173419;
      if (this.tab == 0) {
         var57 = 709223730;
         this.action("Preset", presetName(var3.preset), () -> {
            ReverbSettings.Preset var4x;
            if (var3.preset == null) {
               var4x = ReverbSettings.Preset.SPATIAL;
            } else {
               var4x = var3.preset;
            }
            var3.apply(switch (var4x) {
               case NATURAL -> ReverbSettings.Preset.SPATIAL;
               case SPATIAL -> ReverbSettings.Preset.CINEMATIC;
               case CINEMATIC, CUSTOM -> ReverbSettings.Preset.NATURAL;
               default -> {
                  MatchException var2x = new MatchException(null, null);
                  throw var2x;
               }
            }, this.underwater);
            ConfigStore.save();
            this.init();
         });
         var57 = 838801739;
         this.action("Quality", qualityName(var2.quality()), () -> {
            ReverbSettings.Quality[] var2x = ReverbSettings.Quality.values();
            ReverbSettings.Quality var3x = var2x[(var2.quality().ordinal() + 1) % var2x.length];
            var2.quality = var3x;
            ConfigStore.save();
            this.init();
         });
         var57 = 448692944;
         var57 = 364935644;
         float var36;
         if (this.underwater) {
            var57 = 553287453;
            var36 = SoundifyConfig.get().underwaterBassReverbStrength();
            var57 = 777197349;
         } else {
            var57 = 845480966;
            var36 = SoundifyConfig.get().wideReverbStrength();
            var57 = 777197349;
         }

         var57 = 1363559096;
         this.slider("Strength", "Scales the amount of sound sent to reverb.", 0.0F, 200.0F, 1.0F, var36, "%", var1x -> {
            if (this.underwater) {
               SoundifyConfig.get().setUnderwaterBassReverbStrength((int)var1x);
            } else {
               SoundifyConfig.get().setWideReverbStrength((int)var1x);
            }
         });
         var57 = 877172321;
      } else {
         var57 = 877172321;
      }

      if (this.tab < 2) {
         var57 = 1856343523;
         ReverbSettings.Parameter[] var4 = ReverbSettings.Parameter.values();
         int var5 = 0;
         var57 = 949648111;

         while (var5 < var4.length) {
            var57 = 61325896 ^ var57;
            ReverbSettings.Parameter var8 = var4[var5];
            ReverbSettings.Parameter var6 = var8;
            var57 = 1141300476 ^ var57;
            int var9 = this.tab;
            byte var10;
            if (var9 != 0) {
               var57 = crycpfpbrpabvbtk(var57, 1551244297);
               var10 = 0;
               var57 = 444165583 ^ var57;
            } else {
               var57 = 126326824 ^ var57;
               var10 = 1;

               label81:
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var57)) {
                     case 166613410:
                        var57 ^= 1099491822;
                        break label81;
                     case 573638996:
                     default:
                        throw com.soundify.internal.Failures.propagate(new IOException());
                     case 1519892013:
                        break label81;
                     case 1798299484:
                  }
               }
            }

            ReverbSettings.Parameter var12 = var6;
            int var13 = var12.ordinal();
            byte var14;
            if (var13 >= 3) {
               var57 = 2016798482 ^ var57;
               var14 = 0;
               var57 = 1949344141 ^ var57;
            } else {
               var57 = 254420404 ^ var57;
               var14 = 1;

               label94:
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var57)) {
                     case 148523857:
                        var57 ^= 53437227;
                        break label94;
                     case 268756320:
                     default:
                        throw com.soundify.internal.Failures.propagate(new IOException());
                     case 1272435573:
                        break label94;
                     case 1873340973:
                  }
               }
            }

            if (var10 != var14) {
               var57 = 550316370 ^ var57;
               var57 = 785190592 ^ var57;
            } else {
               var57 = 1665115745 ^ var57;
               ReverbSettings.Parameter var15 = var6;
               String var16 = var15.label;
               ReverbSettings.Parameter var26 = var6;
               String var27 = parameterHelp(var26);
               ReverbSettings.Parameter var30 = var6;
               float var31 = var30.min;
               ReverbSettings.Parameter var32 = var6;
               float var33 = var32.max;
               ReverbSettings.Parameter var34 = var6;
               float var35 = var34.step;
               ReverbSettings.Parameter var43 = var6;
               boolean var46 = this.underwater;
               var57 = 1065565161 ^ var57;
               float var37 = var3.get(var43, var46);
               ReverbSettings.Parameter var44 = var6;
               String var45 = var44.unit;
               ReverbSettings.Parameter var1 = var6;
               DoubleConsumer var47 = var3x -> var3.set(var1, (float)var3x, this.underwater);
               var57 = 1149010875 ^ var57;
               this.slider(var16, var27, var31, var33, var35, var37, var45, var47);
               var57 = 381696417 ^ var57;
            }

            var5++;
            var57 = crycpfpbrpabvbtk(var57, 61542015);
         }

         var57 = crycpfpbrpabvbtk(var57, 989485555);
      } else {
         var57 = 39854876;
      }

      if (this.tab == 1) {
         var57 = 806558314 ^ var57;
         var57 = 2118211569 ^ var57;
         float var38 = var2.environmentInfluence();
         DoubleConsumer var48 = var1x -> var2.environmentInfluence = (float)var1x;
         var57 = 670277780 ^ var57;
         this.slider(
            smcezqpzla(uphjsxahkuvljbc(), var57), smcezqpzla(odeqjophsamlzek(), var57), 0.0F, 1.0F, 0.01F, var38, smcezqpzla(issfzunmthmhplz(), var57), var48
         );
         var57 = 1886220119 ^ var57;
         var57 = 1848241944 ^ var57;
         float var39 = var2.materialInfluence();
         DoubleConsumer var49 = var1x -> var2.materialInfluence = (float)var1x;
         var57 = 663104333 ^ var57;
         this.slider(
            smcezqpzla(ygcjlzmxabcbpfv(), var57), smcezqpzla(yecpxbpxdbzxvoo(), var57), 0.0F, 1.0F, 0.01F, var39, smcezqpzla(addomsuposhwmeh(), var57), var49
         );
         var57 = 1934206229 ^ var57;
         var57 = 560069600 ^ var57;
         float var40 = var2.transitionSeconds();
         DoubleConsumer var50 = var1x -> var2.transitionSeconds = (float)var1x;
         var57 = 785541260 ^ var57;
         this.slider(
            smcezqpzla(ubxzkpgipeyvkiz(), var57), smcezqpzla(uxzygtvgxjxrvew(), var57), 0.05F, 3.0F, 0.05F, var40, smcezqpzla(palkbmyhuxcajfr(), var57), var50
         );
         var57 = 1662956136 ^ var57;
      } else {
         var57 = 1334297116 ^ var57;
      }

      if (this.tab == 2) {
         var57 = 1259283545 ^ var57;
         ReverbSettings.MaterialGroup[] var53 = ReverbSettings.MaterialGroup.values();
         int var54 = 0;
         var57 = 2020670760 ^ var57;

         while (var54 < var53.length) {
            var57 = 774496259 ^ var57;
            ReverbSettings.MaterialGroup var11 = var53[var54];
            ReverbSettings.MaterialGroup var55 = var11;
            var57 = 1753750458 ^ var57;
            ReverbSettings.MaterialGroup var17 = var55;
            ReverbSettings.Material var7 = var2.material(var17);
            var57 = 769197105 ^ var57;
            ReverbSettings.MaterialGroup var18 = var55;
            String var19 = var18.label;
            String var20 = ConfigI18n.ui(var19);
            String var28 = ConfigI18n.ui(smcezqpzla(myyybxgqubjboze(), var57));
            String var21 = var20 + " / " + var28;
            float var41 = var7.reflection;
            DoubleConsumer var51 = var1x -> var7.reflection = (float)var1x;
            this.slider(var21, smcezqpzla(ccjuarmckwccmbi(), var57), 0.0F, 1.0F, 0.01F, var41, smcezqpzla(jottditvplzeiqq(), var57), var51);
            var57 = 2037714858 ^ var57;
            ReverbSettings.MaterialGroup var22 = var55;
            String var23 = var22.label;
            String var24 = ConfigI18n.ui(var23);
            String var29 = ConfigI18n.ui(smcezqpzla(gawulreqszkbfmv(), var57));
            String var25 = var24 + " / " + var29;
            float var42 = var7.absorption;
            DoubleConsumer var52 = var1x -> var7.absorption = (float)var1x;
            this.slider(var25, smcezqpzla(wfqpfleancemnox(), var57), 0.0F, 1.0F, 0.01F, var42, smcezqpzla(iglmllyohqifmzm(), var57), var52);
            var57 = 1294305012 ^ var57;
            var54++;
            var57 = 1596487382 ^ var57;
         }

         var57 = crycpfpbrpabvbtk(var57, 285172108);
      } else {
         while (true) {
            switch (ewghpsnuxtikprom.intfxjihstfbuyra(var57)) {
               case 116461079:
                  var57 = 595638525 ^ var57;
                  return;
               case 304388951:
               default:
                  throw com.soundify.internal.Failures.propagate(new IOException());
               case 1337067865:
                  return;
               case 1836586437:
            }
         }
      }
   }

   private static byte[] issfzunmthmhplz() {
      return new byte[0];
   }

   private static int crycpfpbrpabvbtk(int var0, int var1) {
      return var0 ^ var1;
   }

   private int cardWidth() {
      int var1 = this.x + 1;
      return this.scrollbarX() - 3 - var1;
   }

   private int controlX() {
      int var1 = this.controlWidth();
      return this.x + 1 + this.cardWidth() - 22 - var1;
   }

   @Override
   protected void init() {
      int var77 = 216463;
      var77 = 82882100;
      if (UiScale.refresh()) {
         var77 = 2055693867;
      } else {
         var77 = 597575439;
         this.clearWidgets();
         var77 = 1302148562;
         this.rowControls.clear();
         var77 = 2098781105;
         this.presetButton = null;
         var77 = 1896589588;
         this.draggingScrollbar = false;
         var77 = 1541615591;
         this.panelWidth = Math.min(680, this.width - 24);
         var77 = 701893657;
         this.x = (this.width - this.panelWidth) / 2;
         var77 = 409110695;
         this.top = 82;
         var77 = 1375749180;
         this.bottom = Math.max(this.top + 1, this.height - 50);
         var77 = 813852105;
         this.rows.clear();
         var77 = 1560907697;
         this.buildRows();
         var77 = 7301333;
         int var41 = this.scroll;
         this.scroll = Math.max(0, Math.min(this.maxScroll(), var41));
         var77 = 234587808;
         int var42 = this.targetScroll;
         this.targetScroll = Math.max(0, Math.min(this.maxScroll(), var42));
         var77 = 2129509883;
         this.animatedScroll = this.scroll;
         var77 = 1987136782;
         this.lastScrollFrameNanos = 0L;
         var77 = 420981366;
         Font var24 = this.font;
         var77 = 848990647;
         var77 = 1999817904;
         int var1 = Math.max(this.font.width(ConfigI18n.ui("Above water")), var24.width(ConfigI18n.ui("Underwater"))) + 18;
         var77 = 1742783697;
         this.profileButtonsX = this.x + this.panelWidth - 12 - var1 * 2 - 8;
         var77 = 1166003289;
         byte var46;
         if (!this.underwater) {
            var77 = 2079398615;
            var46 = 1;
            var77 = 750557111;
         } else {
            var77 = 117937906;
            var46 = 0;
            var77 = 750557111;
         }

         this.addSelectionButton(this.profileButtonsX, 19, var1, "Above water", (var46 != 0), () -> this.selectProfile(false));
         var77 = 1444862088;
         this.addSelectionButton(this.profileButtonsX + var1 + 8, 19, var1, "Underwater", this.underwater, () -> this.selectProfile(true));
         var77 = 1683263518;
         String[] var2 = new String[]{"Basic", "Advanced", "Materials"};
         var77 = 513936504;
         int var3 = (this.panelWidth - 32) / 3;
         var77 = 1752133523;
         int var4 = 0;
         var77 = 557746591;

         while (var4 < var2.length) {
            var77 = 1937073536;
            var77 = 2027219484;
            int var25 = this.x;
            int var26 = var25 + 12;
            int var43 = var3 + 4;
            int var38 = var4 * var43;
            int var27 = var26 + var38;
            String var44 = var2[var4];
            int var47 = this.tab;
            byte var48;
            if (var47 == var4) {
               var77 = 253670700;
               var48 = 1;
               var77 = 1247753049;
            } else {
               var77 = 1629277443;
               var48 = 0;
               var77 = 1247753049;
            }

            final int selectedTab = var4;
            Runnable var53 = () -> {
               if (this.tab != selectedTab) {
                  this.tab = selectedTab;
                  this.resetScroll();
                  this.init();
               }
            };
            this.addSelectionButton(var27, 54, var3, var44, (var48 != 0), var53);
            var77 = 1091426986;
            var4++;
            var77 = 557746591;
         }

         var77 = 745033103;
         int var73 = 0;
         var77 = 237575313;

         label88:
         while (true) {
            var var28 = this.rows;
            int var29 = var28.size();
            if (var73 < var29) {
               var77 = 910136578 ^ var77;
               var var11 = this.rows;
               Object var12 = var11.get(var73);
               var77 = 1744894350 ^ var77;
               int var13 = this.top;
               int var31 = var73 * 44;
               int var14 = var13 + var31;
               int var32 = this.scroll;
               int var15 = var14 - var32;
               int var5 = var15 + 12;
               var77 = 2126721081 ^ var77;
               int var6 = this.controlWidth();
               var77 = 1883446952 ^ var77;
               int var7 = this.controlX();
               var77 = 1740813000 ^ var77;
               Runnable var16 = ((ReverbSettingsScreen.Row)var12).action;
               ConfigClippedWidget var8;
               if (var16 != null) {
                  var77 = 185385852 ^ var77;
                  String var45 = ((ReverbSettingsScreen.Row)var12).valueLabel;
                  int var51 = this.top;
                  int var56 = this.bottom;
                  Runnable var59 = ((ReverbSettingsScreen.Row)var12).action;
                  var8 = ConfigUi.clippedButton(var7, var5, var6, 20, var45, var51, var56, var59);
                  var77 = 349916434 ^ var77;
                  String var17 = ((ReverbSettingsScreen.Row)var12).label;
                  boolean var18 = var17.equals(smcezqpzla(lkxgntsmwbejniv(), var77));
                  if (var18) {
                     var77 = 1593875198 ^ var77;
                     this.presetButton = (ConfigButton)var8;
                     var77 = 894004157 ^ var77;
                  } else {
                     var77 = crycpfpbrpabvbtk(var77, 1783230787);
                  }

                  var77 = 321811601 ^ var77;

                  label72:
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var77)) {
                        case 164355732:
                           var77 ^= 2096129999;
                           break label72;
                        case 781610409:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                        case 893447438:
                           break;
                        case 1528184610:
                           break label72;
                     }
                  }
               } else {
                  var77 = 1858613955 ^ var77;
                  DoubleConsumer var74 = var2x -> {
                     ((ReverbSettingsScreen.Row)var12).change.accept(var2x);
                     if (this.presetButton != null) {
                        this.presetButton.setMessage(Component.literal(presetName(this.settings().profile(this.underwater).preset)));
                     }

                     ConfigStore.saveDebounced();
                  };
                  var77 = 99035559 ^ var77;
                  String var37 = ((ReverbSettingsScreen.Row)var12).unit;
                  boolean var22 = smcezqpzla(jnarruoqmczbgkd(), var77).equals(var37);
                  AbstractConfigSlider var23;
                  if (var22) {
                     var77 = 2099046018 ^ var77;
                     String var58 = ((ReverbSettingsScreen.Row)var12).label;
                     float var61 = ((ReverbSettingsScreen.Row)var12).min;
                     float var63 = ((ReverbSettingsScreen.Row)var12).max;
                     float var65 = ((ReverbSettingsScreen.Row)var12).value;
                     int var67 = this.top;
                     int var69 = this.bottom;
                     IntConsumer var71 = var1x -> var74.accept(var1x);
                     var23 = new ConfigPercentSlider(var7, var5, var6, 20, var58, (int)var61, (int)var63, (int)var65, var67, var69, var71);
                     var77 = 1782181477 ^ var77;
                  } else {
                     var77 = crycpfpbrpabvbtk(var77, 1052613150);
                     String var57 = ((ReverbSettingsScreen.Row)var12).label;
                     float var60 = ((ReverbSettingsScreen.Row)var12).min;
                     float var62 = ((ReverbSettingsScreen.Row)var12).max;
                     float var64 = ((ReverbSettingsScreen.Row)var12).step;
                     float var66 = ((ReverbSettingsScreen.Row)var12).value;
                     int var68 = this.top;
                     int var70 = this.bottom;
                     String var72 = ((ReverbSettingsScreen.Row)var12).unit;
                     var23 = new ConfigDecimalSlider(var7, var5, var6, 20, var57, var60, var62, var64, var66, var68, var70, false, true, var72, var74);
                     var77 = 697864953 ^ var77;
                  }

                  var8 = var23;
                  var77 = 1716158448 ^ var77;
               }

               String var33 = ((ReverbSettingsScreen.Row)var12).help;
               String var34 = ConfigI18n.ui(var33);
               MutableComponent var35 = Component.literal(var34);
               Tooltip var36 = Tooltip.create(var35);
               var8.setTooltip(var36);
               var77 = 1154623742 ^ var77;
               var var19 = this.rowControls;
               var19.add(var8);
               var77 = 1272071536 ^ var77;
               this.addRenderableWidget(var8);
               var77 = 688887808 ^ var77;
               var73++;

               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var77)) {
                     case 80329542:
                        var77 ^= 187853096;
                        continue label88;
                     case 1097972130:
                     default:
                        throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                     case 1933545903:
                        continue label88;
                     case 2131823178:
                  }
               }
            }

            label82:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var77)) {
                  case 81749432:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                  case 191867249:
                     var77 ^= 1483895411;
                     break label82;
                  case 701225534:
                     break;
                  case 1737009875:
                     break label82;
               }
            }

            this.updateRowPositions();
            var77 = 310270939 ^ var77;
            int var30 = this.x + 12;
            int var39 = this.height - 40;
            var77 = 262370321 ^ var77;
            String var49 = ConfigI18n.ui(smcezqpzla(hsgkrdasijziikp(), var77));
            Runnable var54 = this::onClose;
            var77 = 2078102299 ^ var77;
            this.addRenderableWidget(ConfigUi.button(var30, var39, 90, 20, var49, var54));
            var77 = 861817923 ^ var77;
            int var40 = this.height - 40;
            var77 = 2078012906 ^ var77;
            String var52;
            if (this.tab == 2) {
               var77 = 1164196351 ^ var77;
               var52 = smcezqpzla(hxusbcnbsbbhfks(), var77);
               var77 = 1670308318 ^ var77;
            } else {
               var77 = crycpfpbrpabvbtk(var77, 850688354);
               var52 = smcezqpzla(vhezbgwwhirovwl(), var77);
               var77 = 341745987 ^ var77;
            }

            String var50 = ConfigI18n.ui(var52);
            Runnable var55 = () -> {
               if (this.tab == 2) {
                  this.settings().materials.clear();
               } else {
                  this.settings().profile(this.underwater).apply(ReverbSettings.Preset.SPATIAL, this.underwater);
               }

               ConfigStore.save();
               this.init();
            };
            var77 = 841426604 ^ var77;
            this.addRenderableWidget(ConfigUi.button(this.x + this.panelWidth - 150, var40, 138, 20, var50, var55));
            var77 = 299230499 ^ var77;
            return;
         }
      }
   }

   @Override
   public boolean isPauseScreen() {
      return false;
   }

   public ReverbSettingsScreen(Screen var1, boolean var2) {
      super(Component.literal(ConfigI18n.ui("Reverb settings")));
      ArrayList var3 = new ArrayList();
      this.rows = var3;
      ArrayList var4 = new ArrayList();
      this.rowControls = var4;
      this.parent = var1;
      this.underwater = var2;
   }

   private static byte[] ubxzkpgipeyvkiz() {
      return new byte[]{-39, -108, 78, 22, 76, 69, 63, 103, 19, 126, 33, 93, 97, 28, 74, 71, 71, 83, 66, 16, 66, 13, 109, 6, 49, 36, 99, 8, 60, 28, 121, 37};
   }

   private static byte[] jnarruoqmczbgkd() {
      return new byte[]{-33, -97, 78, 100};
   }

   private ReverbSettings settings() {
      return SoundifyConfig.get().reverb();
   }

   private void resetScroll() {
      this.targetScroll = 0;
      this.scroll = 0;
      this.animatedScroll = 0.0;
   }

   private static byte[] hsgkrdasijziikp() {
      return new byte[]{-33, -98, 64, 7, 69, 95, 49, 103, 17, 120};
   }

   private static byte[] vhezbgwwhirovwl() {
      return new byte[]{-33, -98, 66, 24, 64, 82, 60, 120, 17, 122, 40, 80, 101, 84, 78, 69, 70, 66, 69, 16, 75, 7, 96, 70, 51, 56, 101, 11};
   }

   private void addSelectionButton(int var1, int var2, int var3, String var4, boolean var5, Runnable var6) {
      ConfigButton var7 = ConfigUi.button(var1, var2, var3, 20, ConfigI18n.ui(var4), var6);
      var7.setTemplate(ConfigUi.SELECTED_BUTTON_TEMPLATE);
      var7.setSelected(var5);
      this.addRenderableWidget(var7);
   }

   private void updateRowPositions() {
      int var19 = 540648035;
      var19 = 1160609440;
      int var1 = 0;
      var19 = 1601340093;

      while (true) {
         var var10 = this.rowControls;
         int var11 = var10.size();
         if (var1 >= var11) {
            var19 = 378450105 ^ var19;
            return;
         }

         Object var4;
         byte var15;
         label36: {
            var19 = 311085880 ^ var19;
            var var3 = this.rowControls;
            var4 = var3.get(var1);
            var19 = 1983826415 ^ var19;
            int var5 = this.top;
            int var12 = var1 * 44;
            int var6 = var5 + var12;
            int var13 = this.scroll;
            int var7 = var6 - var13;
            int var2 = var7 + 12;
            var19 = 1880564305 ^ var19;
            ((AbstractWidget)var4).setY(var2);
            var19 = 594321080 ^ var19;
            int var14 = var2 + 20;
            int var16 = this.top;
            if (var14 > var16) {
               var19 = 2121492264 ^ var19;
               int var17 = this.bottom;
               if (var2 < var17) {
                  var19 = 834498481 ^ var19;
                  var15 = 1;
                  var19 = crycpfpbrpabvbtk(var19, 1532557841);
                  break label36;
               }

               label33:
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var19)) {
                     case 204457813:
                        var19 ^= 794105678;
                     case 631249826:
                        break label33;
                     case 667354525:
                     default:
                        throw new RuntimeException();
                     case 2045438818:
                  }
               }
            } else {
               var19 = crycpfpbrpabvbtk(var19, 1361473638);
            }

            var15 = 0;
            var19 = 1169195758 ^ var19;
         }

         ((AbstractWidget)var4).visible = (var15 != 0);
         var19 = 272198702 ^ var19;
         boolean var8 = ((AbstractWidget)var4).visible;
         if (!var8) {
            var19 = 2016907810 ^ var19;
            GuiEventListener var9 = this.getFocused();
            if (var9 == (AbstractWidget)var4) {
               var19 = 306716492 ^ var19;
               this.setFocused(null);
               var19 = 1257419830 ^ var19;
            } else {
               var19 = 1488628602 ^ var19;
            }
         } else {
            var19 = crycpfpbrpabvbtk(var19, 546126168);
         }

         var1++;
         var19 = crycpfpbrpabvbtk(var19, 334305728);
      }
   }

   private int thumbHeight() {
      return ConfigScrollbar.thumbHeight(this.bottom - this.top, this.rows.size() * 44 + 12, 24);
   }

   private void scrollTo(int var1) {
      this.targetScroll = Math.max(0, Math.min(this.maxScroll(), var1));
   }

   public static String smcezqpzla(byte[] var0, int var1) {
      byte[] var2 = Integer.toString(var1).getBytes();

      for (int var3 = 0; var3 < var0.length; var3++) {
         byte var5 = var0[var3];
         int var12 = var3 % var2.length;
         byte var9 = var2[var12];
         int var6 = var5 ^ var9;
         var0[var3] = (byte)var6;
         byte var7 = var0[var3];
         byte[] var10 = yueqfucsex;
         byte[] var14 = yueqfucsex;
         int var13 = var3 % var14.length;
         byte var11 = var10[var13];
         int var8 = var7 ^ var11;
         var0[var3] = (byte)var8;
      }

      return new String(var0, StandardCharsets.UTF_16);
   }

   private int controlWidth() {
      return Math.min(180, Math.max(96, (this.cardWidth() - 44) * 2 / 5));
   }

   private void selectProfile(boolean var1) {
      if (this.underwater != var1) {
         this.underwater = var1;
         this.resetScroll();
         this.init();
      }
   }

   private static byte[] jottditvplzeiqq() {
      return new byte[0];
   }

   private static byte[] hxusbcnbsbbhfks() {
      return new byte[]{-33, -100, 69, 21, 67, 80, 63, 115, 21, 123, 40, 82, 98, 89, 77, 90, 69, 90, 65, 10, 75, 6, 103, 80, 48, 63, 102, 4, 48, 28, 120, 58};
   }

   private static byte[] uxzygtvgxjxrvew() {
      return new byte[]{
         -39,
         -108,
         78,
         17,
         76,
         95,
         63,
         103,
         19,
         98,
         33,
         75,
         97,
         17,
         74,
         9,
         71,
         26,
         66,
         12,
         66,
         14,
         109,
         73,
         49,
         63,
         99,
         21,
         60,
         25,
         121,
         51,
         87,
         99,
         63,
         45,
         91,
         98,
         71,
         115,
         78,
         27,
         63,
         5,
         97,
         34,
         74,
         37,
         54,
         80,
         2,
         120,
         18,
         76,
         33,
         12,
         116,
         56,
         61,
         99,
         63,
         33,
         117,
         35,
         107,
         8,
         39,
         31,
         84,
         3,
         99,
         88,
         126,
         5,
         65,
         51,
         77,
         73,
         90,
         48,
         7,
         38,
         20,
         40,
         119,
         17,
         33,
         11,
         67,
         50,
         66,
         30,
         48,
         111,
         24,
         115,
         46,
         66,
         99,
         13,
         67,
         85,
         66,
         95,
         68,
         23,
         79,
         65,
         99,
         88,
         62,
         52,
         104,
         19,
         51,
         25,
         123,
         60,
         94,
         98
      };
   }

   private static byte[] ygcjlzmxabcbpfv() {
      return new byte[]{
         -33,
         -97,
         65,
         10,
         76,
         82,
         60,
         118,
         24,
         113,
         40,
         87,
         102,
         16,
         66,
         80,
         70,
         85,
         76,
         84,
         75,
         9,
         99,
         76,
         63,
         54,
         101,
         11,
         61,
         15,
         120,
         47,
         81,
         47,
         51,
         59,
         88,
         97
      };
   }

   private static String presetName(ReverbSettings.Preset var0) {
      if (var0 == null) {
         var0 = ReverbSettings.Preset.SPATIAL;
      }
      return ConfigI18n.ui(switch (var0) {
         case NATURAL -> "Natural";
         case SPATIAL -> "Spatial";
         case CINEMATIC -> "Cinematic";
         case CUSTOM -> "Custom";
         default -> {
            MatchException var1 = new MatchException(null, null);
            throw var1;
         }
      });
   }

   private record Row(
      String label, String help, float min, float max, float step, float value, String unit, DoubleConsumer change, String valueLabel, Runnable action
   ) {
      static {

      }
   }
}
