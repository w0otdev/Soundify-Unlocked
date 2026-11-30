package com.soundify.ui.config;

import com.soundify.ui.UiScale;
import com.soundify.ui.widget.ConfigUi;
import com.soundify.ui.widget.scroll.ConfigScrollbar;
import com.soundify.ui.widget.scroll.ConfigScrollbarRenderer;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

public final class ConfigGuideScreen extends Screen {
   private static final int CARD_PADDING = 12;
   private static final int CARD_GAP = 8;
   private static final int SCROLLBAR_GAP = 8;
   private int panelX;
   private int panelWidth;
   private int contentBottom;
   private static final int LINE_GAP = 2;
   private int contentHeight;
   private double animatedScroll;
   private int targetScroll;
   private int scroll;
   private final Screen parent;
   private static final int HEADER_HEIGHT = 34;
   private static final int SCROLLBAR_RIGHT_MARGIN = 3;
   private int contentTop;
   private final List<ConfigGuideScreen.GuideCard> cards;
   private long lastScrollFrameNanos;
   private static final int CARD_SIDE_MARGIN = 12;

   @Override
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.advanceScrollAnimation();
      ConfigUi.PANEL_TEMPLATE.backdrop(var1, this.width, this.height, 1711276032);
      ConfigUi.PANEL_TEMPLATE.drawContent(var1, this.panelX, 12, this.panelWidth, this.height - 24, 34);
      int var12 = this.panelWidth - 24;
      int var9 = this.panelX + 12;
      var1.text(this.font, ConfigUi.fitText(this.font, this.title.getString(), var12), var9, 24, -1, false);
      int var5 = this.panelX + 1;
      int var7 = this.contentTop;
      int var10 = this.panelWidth - 2;
      int var13 = this.viewportHeight();
      Runnable var15 = () -> {
         int var16x = 482127194;
         var16x = 1347702570;
         var var2x = this.cards.iterator();
         var16x = 1774359631;

         label37:
         while (true) {
            boolean var4x = var2x.hasNext();
            if (!var4x) {
               var16x = 1696820927 ^ var16x;
               return;
            }

            var16x = 943217276 ^ var16x;
            Object var5x = var2x.next();
            var16x = 10104372 ^ var16x;
            int var6x = this.contentTop;
            int var9x = ((ConfigGuideScreen.GuideCard)var5x).offset();
            int var7x = var6x + var9x;
            int var10x = this.scroll;
            int var3x = var7x - var10x;
            var16x = 1084762590 ^ var16x;
            int var11x = this.contentBottom;
            if (var3x < var11x) {
               var16x = 1705969930 ^ var16x;
               int var12x = ((ConfigGuideScreen.GuideCard)var5x).height();
               int var8x = var3x + var12x;
               int var13x = this.contentTop;
               if (var8x <= var13x) {
                  var16x = 1083937171 ^ var16x;

                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var16x)) {
                        case 111733136:
                           var16x ^= 1564394767;
                           continue label37;
                        case 136281136:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IOException());
                        case 400946636:
                           continue label37;
                        case 1340675824:
                     }
                  }
               } else {
                  var16x = 1796798133 ^ var16x;
                  this.drawCard(var1, (ConfigGuideScreen.GuideCard)var5x, var3x);
                  var16x = 1320544571 ^ var16x;
                  var16x = swsqrfsmgobjvbtc(var16x, 940067602);
               }
            } else {
               var16x = swsqrfsmgobjvbtc(var16x, 2013945238);
            }
         }
      };
      ConfigUi.scissor(var1, var5, var7, var10, var13, var15);
      int var6 = this.scrollbarX();
      int var8 = this.contentTop;
      int var11 = this.viewportHeight();
      int var16 = this.contentHeight;
      int var14 = ConfigScrollbar.thumbHeight(this.viewportHeight(), var16, 24);
      int var17 = this.scroll;
      ConfigScrollbarRenderer.draw(var1, var6, var8, var11, var14, this.maxScroll(), var17);
      ConfigUi.PANEL_TEMPLATE.divider(var1, this.panelX + 1, this.contentBottom, this.panelWidth - 2);
      super.extractRenderState(var1, var2, var3, var4);
   }

   private void drawCard(GuiGraphicsExtractor var1, ConfigGuideScreen.GuideCard var2, int var3) {
      int var21 = 779608526;
      var21 = 1169824235;
      int var4 = this.panelX + 12;
      var21 = 119673877;
      var21 = 1026456738;
      ConfigUi.card(var1, var4, var3, this.cardWidth(), var2.height(), false);
      var21 = 774166772;
      int var5 = var4 + 12;
      var21 = 2062818179;
      int var6 = var3 + 12;
      var21 = 1154957655;
      var var7 = var2.heading().iterator();
      var21 = 113726732;

      label51:
      while (true) {
         boolean var8 = var7.hasNext();
         if (!var8) {
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var21)) {
                  case 106617212:
                     var21 ^= 1562339261;
                  case 640778609:
                     int var18 = var6 + 4;
                     var21 = 867029283 ^ var21;
                     var var19 = var2.body().iterator();
                     var21 = 770631919 ^ var21;

                     label32:
                     while (true) {
                        boolean var9 = var19.hasNext();
                        if (!var9) {
                           var21 = 881462319 ^ var21;
                           return;
                        }

                        var21 = 272999166 ^ var21;
                        Object var10 = var19.next();
                        var21 = 1939819724 ^ var21;
                        Font var14 = this.font;
                        var1.text(var14, (FormattedCharSequence)var10, var5, var18, -3092014, false);
                        var21 = 436170662 ^ var21;
                        int var15 = this.lineHeight();
                        int var11 = var18 + var15;
                        var18 = var11;
                        var21 = 1985579304 ^ var21;

                        while (true) {
                           switch (ewghpsnuxtikprom.intfxjihstfbuyra(var21)) {
                              case 254795426:
                                 var21 ^= 209455292;
                                 continue label32;
                              case 574377398:
                              default:
                                 throw com.soundify.internal.Failures.propagate(new IOException());
                              case 1613484418:
                                 continue label32;
                              case 1662763111:
                           }
                        }
                     }
                  case 519707200:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
                  case 1642366238:
               }
            }
         }

         var21 = 1759111517 ^ var21;
         Object var12 = var7.next();
         var21 = 769764821 ^ var21;
         Font var16 = this.font;
         var1.text(var16, (FormattedCharSequence)var12, var5, var6, -1, false);
         var21 = 263378319 ^ var21;
         int var17 = this.lineHeight();
         int var13 = var6 + var17;
         var6 = var13;
         var21 = 1921969132 ^ var21;

         while (true) {
            switch (ewghpsnuxtikprom.intfxjihstfbuyra(var21)) {
               case 161092108:
                  var21 ^= 939817707;
                  continue label51;
               case 690573920:
                  break;
               case 816434828:
                  continue label51;
               case 1528822333:
               default:
                  throw com.soundify.internal.Failures.propagate(new IOException());
            }
         }
      }
   }

   private void advanceScrollAnimation() {
      long var1 = System.nanoTime();
      if (this.lastScrollFrameNanos == 0L) {
         this.lastScrollFrameNanos = var1;
      } else {
         double var3 = Math.min(0.05, (var1 - this.lastScrollFrameNanos) / 1.0E9);
         this.lastScrollFrameNanos = var1;
         int var7 = this.targetScroll;
         this.targetScroll = Math.max(0, Math.min(this.maxScroll(), var7));
         double var5 = this.targetScroll - this.animatedScroll;
         if (Math.abs(var5) < 0.1) {
            this.animatedScroll = this.targetScroll;
         } else {
            this.animatedScroll = this.animatedScroll + var5 * (1.0 - Math.exp(-16.0 * var3));
         }

         this.scroll = (int)Math.round(this.animatedScroll);
      }
   }

   private static int swsqrfsmgobjvbtc(int var0, int var1) {
      return var0 ^ var1;
   }

   private int viewportHeight() {
      return Math.max(1, this.contentBottom - this.contentTop);
   }

   private void setTargetScroll(int var1) {
      this.targetScroll = Math.max(0, Math.min(this.maxScroll(), var1));
   }

   private void scrollBy(int var1) {
      this.setTargetScroll(this.targetScroll + var1);
   }

   @Override
   protected void init() {
      if (!UiScale.refresh()) {
         this.panelWidth = Math.min(620, this.width - 24);
         this.panelX = (this.width - this.panelWidth) / 2;
         this.contentTop = 46;
         this.contentBottom = Math.max(this.contentTop + 1, this.height - 12 - 38);
         this.cards.clear();
         this.contentHeight = 8;
         this.addCard(
            0,
            "Quick start",
            "Choose a sound, import a file, assign it to the sound, then press Play to check it. The steps below walk you through that process."
         );
         this.addCard(
            1, "Find the sound to replace", "Choose a category in the left panel, then use Search to find the sound. Click the sound row you want to change."
         );
         this.addCard(
            2,
            "Import your audio file",
            "Open the Playback menu on that row and choose + Import. Choose a single file or a sound folder, then select .ogg, .mp3 or .wav audio. Unsupported formats are ignored."
         );
         this.addCard(
            3,
            "Assign the imported sound",
            "After importing, choose the file name in the same Playback menu. The sound row now uses your file. You can also choose a source already shown in Library."
         );
         this.addCard(
            4,
            "Preview and adjust",
            "Press Play on a Library card to listen. Use Edit to trim the selection or change preview speed. Adjust Volume and Pitch on the sound row until it feels right."
         );
         this.addCard(
            5,
            "Use drag and drop (optional)",
            "Drag a supported file or sound folder onto a sound row to replace it immediately. Drop it onto Library first if you want to reuse it on several rows."
         );
         this.addCard(
            6,
            "Restore the original sound",
            "Open the sound's Playback menu and choose Default. The original Soundify audio returns and your replacement is removed."
         );
         this.addCard(
            7,
            "Save your changes",
            "When you are happy with the result, close the config screen. Soundify keeps the selected files and settings for the next time you play."
         );
         this.targetScroll = Math.min(this.targetScroll, this.maxScroll());
         this.animatedScroll = Math.min(this.animatedScroll, this.maxScroll());
         this.scroll = (int)Math.round(this.animatedScroll);
         this.lastScrollFrameNanos = 0L;
         int var2 = this.panelX + 12;
         String var3 = ConfigI18n.ui("Back");
         Runnable var4 = this::onClose;
         this.addRenderableWidget(ConfigUi.button(var2, this.height - 12 - 28, 92, 20, var3, var4));
      }
   }

   private int cardWidth() {
      int var1 = this.panelX + 12;
      return Math.max(1, this.scrollbarX() - 8 - var1);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (ConfigUi.contains(var1, var3, this.panelX, this.contentTop, this.panelWidth, this.viewportHeight())) {
         this.scrollBy((int)Math.round(-var7 * 24.0));
         return true;
      } else {
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   private int maxScroll() {
      return Math.max(0, this.contentHeight - this.viewportHeight());
   }

   private int scrollbarX() {
      return this.panelX + this.panelWidth - 3 - 6;
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      switch (var1.key()) {
         case 74:
            this.setTargetScroll(0);
            break;
         case 75:
            this.scrollBy(-this.viewportHeight());
            break;
         case 77:
            this.setTargetScroll(this.maxScroll());
            break;
         case 78:
            this.scrollBy(this.viewportHeight());
            break;
         default:
            return super.keyPressed(var1);
      }

      return true;
   }

   private void addCard(int var1, String var2, String var3) {
      int var4 = Math.max(1, this.cardWidth() - 24);
      var var5 = this.font.split(Component.literal(var1 + ". " + ConfigI18n.ui(var2)), var4);
      var var6 = this.font.split(Component.literal(ConfigI18n.ui(var3)), var4);
      int var7 = 24 + (var5.size() + var6.size()) * this.lineHeight() + 6;
      var var8 = this.cards;
      ConfigGuideScreen.GuideCard var10 = new ConfigGuideScreen.GuideCard(this.contentHeight, var7, var5, var6);
      var8.add(var10);
      this.contentHeight += var7 + 8;
   }

   private int lineHeight() {
      return 11;
   }

   public ConfigGuideScreen(Screen var1) {
      super(Component.literal(ConfigI18n.ui("User guide")));
      ArrayList var2 = new ArrayList();
      this.cards = var2;
      this.parent = var1;
   }

   @Override
   public boolean isPauseScreen() {
      return false;
   }

   @Override
   public void onClose() {
      this.minecraft.gui.setScreen(this.parent);
   }

   private record GuideCard(int offset, int height, List<FormattedCharSequence> heading, List<FormattedCharSequence> body) {
      static {

      }
   }
}
