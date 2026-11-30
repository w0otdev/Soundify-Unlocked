package com.soundify.ui.widget;

import com.soundify.ui.widget.button.ConfigButton;
import com.soundify.ui.widget.button.ConfigButtonTemplate;
import com.soundify.ui.widget.button.ConfigNavigationTemplate;
import com.soundify.ui.widget.button.ConfigToggleTemplate;
import com.soundify.ui.widget.card.ConfigCardTemplate;
import com.soundify.ui.widget.card.ConfigGroupTemplate;
import com.soundify.ui.widget.dropdown.ConfigDropdownTemplate;
import com.soundify.ui.widget.input.ConfigInputTemplate;
import com.soundify.ui.widget.panel.ConfigPanelTemplate;
import com.soundify.ui.widget.panel.ConfigSectionHeaderTemplate;
import com.soundify.ui.widget.progress.ConfigProgressTemplate;
import com.soundify.ui.widget.slider.ConfigSliderTemplate;
import java.util.Locale;
import java.util.Random;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public final class ConfigUi {
   public static final int TEXT = -1;
   public static final ConfigButtonTemplate BUTTON_TEMPLATE;
   public static final ConfigInputTemplate INPUT_TEMPLATE;
   public static final int DROPDOWN_BUTTON_SELECTED = -11696464;
   public static final int EDIT_BADGE_TEXT = -1;
   public static final int NEW_BADGE_SHADOW = -7065088;
   public static final int NEW_BADGE_TOP_OUTLINE = -734801;
   public static final int SECTION_TEXT_PADDING = 12;
   public static final int INPUT_TEXT = -1;
   public static final int CARD_CHILD_TEXT_INDENT = 12;
   public static final int DROPDOWN_OUTLINE = -14671582;
   public static final ConfigNavigationTemplate NAVIGATION_TEMPLATE;
   public static final ConfigButtonTemplate SELECTED_BUTTON_TEMPLATE;
   public static final int CARD_ACTIVE = -11447725;
   public static final int NAV_DARK_EDGE = -14408411;
   public static final ConfigCardTemplate CARD_TEMPLATE;
   public static final int SLIDER_TRACK = 872415231;
   public static final int NAV_TEXT_PADDING = 26;
   public static final ConfigProgressTemplate PROGRESS_TEMPLATE;
   public static final int CARD = -12039862;
   public static final int INPUT_INNER_SHADOW = -14408667;
   public static final int CARD_CHILD_BACKGROUND = -13553101;
   public static final int EDIT_BADGE_SHADOW = -13543287;
   public static final int CARD_TEXT_PADDING = 21;
   public static final int EDIT_BADGE_TOP_OUTLINE = -3941898;
   public static final int SCROLLBAR_EDGE = -16777216;
   public static final int SCROLLBAR_THUMB = -1644826;
   public static final int SELECTED_TEXT = -1;
   public static final int BUTTON_EDGE = -14671582;
   public static final int DROPDOWN_SELECTED = -731029;
   public static final int DROP_FEEDBACK_EDGE_RGB = 3985275;
   public static final int MUTED = -3092014;
   public static final ConfigToggleTemplate TOGGLE_TEMPLATE;
   public static final int INPUT_HINT = -5131595;
   public static final int INPUT_EDGE = -10724002;
   public static final int PANEL_EDGE = -14671582;
   public static final int SECTION_SEPARATOR_BOTTOM = -12237241;
   public static final int BUTTON_HOVER = -10855588;
   public static final int DROPDOWN_BACKGROUND = -13553101;
   public static final int SLIDER_FILL = -1;
   public static final int CARD_BOTTOM_EDGE = -13421772;
   public static final int SLIDER_TRACK_SHADOW = -14671582;
   public static final int SECTION_SEPARATOR_TOP = -14868961;
   public static final int BUTTON_EDGE_HOVER = -3092014;
   public static final int EDIT_BADGE_BACKGROUND = -11365660;
   public static final int INPUT_BACKGROUND = -13553101;
   public static final int BUTTON = -12039862;
   public static final ConfigPanelTemplate PANEL_TEMPLATE;
   public static final ConfigSliderTemplate SLIDER_TEMPLATE;
   public static final int NEW_BADGE_BACKGROUND = -2204915;
   public static final int NEW_BADGE_TEXT = -1;
   public static final ConfigSectionHeaderTemplate SECTION_HEADER_TEMPLATE;
   public static final int ERROR_TEXT = -43691;
   public static final ConfigButtonTemplate CLOSE_BUTTON_TEMPLATE;
   public static final int EDIT_BADGE_SIDE_BOTTOM_OUTLINE = -6241296;
   public static final int SCROLLBAR_SHADOW = -6710887;
   public static final int PANEL = -13553101;
   public static final int BUTTON_DISABLED = -13553101;
   public static final int NAV_LIGHT_EDGE = -10855588;
   public static final int SCROLLBAR_HIGHLIGHT = -1;
   public static final int ERROR_DETAIL_TEXT = -30584;
   public static final int ACCENT = -1644309;
   public static final int SCROLLBAR_TRACK = -11184811;
   public static final int DROP_FEEDBACK_BACKGROUND_RGB = 1980970;
   public static final int NEW_BADGE_SIDE_BOTTOM_OUTLINE = -1202822;
   public static final int CARD_EDGE = -10724002;
   public static final int DESCRIPTION_TEXT = -5197390;
   public static final ConfigGroupTemplate GROUP_TEMPLATE;
   public static final ConfigDropdownTemplate DROPDOWN_TEMPLATE;

   static {

      ConfigButtonTemplate.Palette var1 = new ConfigButtonTemplate.Palette(-3092014, -1184016, -10987430, -15263976, -15263976);
      ConfigButtonTemplate.Palette var22 = new ConfigButtonTemplate.Palette(-1973533, -1, -10066071, -15263976, -15263976);
      ConfigButtonTemplate.Palette var26 = new ConfigButtonTemplate.Palette(-6908008, -4934218, -12039862, -14408411, -12237241);
      ConfigButtonTemplate var0 = new ConfigButtonTemplate(var1, var22, var26, 2);
      BUTTON_TEMPLATE = var0;
      ConfigButtonTemplate var2 = BUTTON_TEMPLATE;
      ConfigButtonTemplate.Palette var14 = new ConfigButtonTemplate.Palette(-11696464, -8870456, -13542534, -14671582, -1);
      ConfigButtonTemplate.Palette var16 = new ConfigButtonTemplate.Palette(-10183738, -6305819, -12421990, -14671582, -1);
      SELECTED_BUTTON_TEMPLATE = var2.withSelectedPalette(var14, var16);
      ConfigSliderTemplate.Style var17 = new ConfigSliderTemplate.Style(6, 5, 3, 3, 3, 4, 4, 2);
      ConfigSliderTemplate.Palette var23 = new ConfigSliderTemplate.Palette(872415231, -1, -14671582, -3092014, -1);
      ConfigSliderTemplate var3 = new ConfigSliderTemplate(var17, var23);
      SLIDER_TEMPLATE = var3;
      ConfigButtonTemplate var4 = BUTTON_TEMPLATE;
      ConfigButtonTemplate.Palette var15 = new ConfigButtonTemplate.Palette(-2536886, -30584, -7655890, -15263976, -1);
      CLOSE_BUTTON_TEMPLATE = var4.withHighlightedPalette(var15);
      ConfigNavigationTemplate var5 = new ConfigNavigationTemplate(-12039862, -10855588, -14408411);
      NAVIGATION_TEMPLATE = var5;
      ConfigToggleTemplate var6 = new ConfigToggleTemplate("soundify-reborn", "textures/gui/ui/");
      TOGGLE_TEMPLATE = var6;
      ConfigCardTemplate.Palette var18 = new ConfigCardTemplate.Palette(-12039862, -11447725, -10724002, -13421772, -1644309);
      ConfigCardTemplate var7 = new ConfigCardTemplate(var18, 3);
      CARD_TEMPLATE = var7;
      ConfigGroupTemplate.Palette var19 = new ConfigGroupTemplate.Palette(-3092014, -1184016, -15263976, -15263976, -15263976);
      ConfigGroupTemplate var8 = new ConfigGroupTemplate(var19, 12);
      GROUP_TEMPLATE = var8;
      ConfigPanelTemplate var9 = new ConfigPanelTemplate(-13553101, -14671582, -12039862, -10724002);
      PANEL_TEMPLATE = var9;
      ConfigSectionHeaderTemplate var10 = new ConfigSectionHeaderTemplate(-13553101, -3092014, 12, -14868961, -12237241);
      SECTION_HEADER_TEMPLATE = var10;
      ConfigInputTemplate var11 = new ConfigInputTemplate(-13553101, -10724002, -14408667);
      INPUT_TEMPLATE = var11;
      ConfigInputTemplate var20 = INPUT_TEMPLATE;
      ConfigButtonTemplate var24 = BUTTON_TEMPLATE;
      ConfigButtonTemplate.Palette var27 = new ConfigButtonTemplate.Palette(-2204915, -734801, -16777216, -16777216, -1);
      ConfigProgressTemplate var12 = new ConfigProgressTemplate(var20, var24, var27);
      PROGRESS_TEMPLATE = var12;
      ConfigButtonTemplate var21 = BUTTON_TEMPLATE;
      ConfigButtonTemplate var25 = SELECTED_BUTTON_TEMPLATE;
      ConfigDropdownTemplate.Palette var28 = new ConfigDropdownTemplate.Palette(-13553101, -731029, -10855588, -1, -3092014, -14671582);
      ConfigDropdownTemplate var13 = new ConfigDropdownTemplate(var21, var25, var28);
      DROPDOWN_TEMPLATE = var13;
   }

   public static ConfigButton button(int var0, int var1, int var2, int var3, String var4, Runnable var5) {
      return new ConfigButton(var0, var1, var2, var3, Component.literal(var4), var5);
   }

   public static void card(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, boolean var5) {
      CARD_TEMPLATE.draw(var0, var1, var2, var3, var4, var5);
   }

   private ConfigUi() {
   }

   public static String truncate(String var0, int var1) {
      if (var0 == null) {
         return "";
      } else {
         return var0.length() <= var1 ? var0 : var0.substring(0, Math.max(0, var1 - 3)) + "...";
      }
   }

   public static void scissor(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, Runnable var5) {
      var0.enableScissor(var1, var2, var1 + var3, var2 + var4);
      Runnable var10000 = var5;

      try {
         var10000.run();
      } catch (Throwable var7) {
         var0.disableScissor();
         throw var7;
      }

      var0.disableScissor();
   }

   public static String navigationLabel(String var0) {
      return var0.isEmpty() ? var0 : var0.substring(0, 1).toUpperCase(Locale.ROOT) + var0.substring(1).toLowerCase(Locale.ROOT);
   }

   public static ConfigButton iconButton(int var0, int var1, int var2, String var3, Runnable var4) {
      return new ConfigButton(var0, var1, var2, var2, Component.literal(var3), var4, true, false);
   }

   public static String fitText(Font var0, String var1, int var2) {
      if (var1 != null && var2 > 0) {
         if (var0.width(var1) <= var2) {
            return var1;
         }

         int var3 = var0.width("...");
         if (var3 >= var2) {
            return "";
         }

         int var4;
         for (var4 = var1.length(); var4 > 0; var4 += -1) {
            String var7 = var1.substring(0, var4);
            int var5 = var0.width(var7);
            int var6 = var5 + var3;
            if (var6 <= var2) {
               break;
            }
         }

         return var1.substring(0, var4) + "...";
      } else {
         return "";
      }
   }

   public static int cardTextColor(boolean var0) {
      return -1;
   }

   public static void cardSeparator(GuiGraphicsExtractor var0, int var1, int var2, int var3) {
      CARD_TEMPLATE.separator(var0, var1, var2, var3);
   }

   public static void panel(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      PANEL_TEMPLATE.draw(var0, var1, var2, var3, var4);
   }

   public static ConfigButton closeButton(int var0, int var1, int var2, Runnable var3) {
      ConfigButton var4 = iconButton(var0, var1, var2, "x", var3);
      var4.setTemplate(CLOSE_BUTTON_TEMPLATE);
      return var4;
   }

   public static void changedCard(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, boolean var5) {
      CARD_TEMPLATE.drawChanged(var0, var1, var2, var3, var4, var5, -2204915, -734801, -1202822, -7065088);
   }

   public static ConfigButton clippedNavButton(int var0, int var1, int var2, int var3, String var4, boolean var5, int var6, int var7, Runnable var8) {
      ConfigButton var9 = new ConfigButton(var0, var1, var2, var3, Component.literal(var4), var8, false, var5, var6, var7);
      var9.setNavigationStyle();
      return var9;
   }

   public static ConfigButton clippedButton(int var0, int var1, int var2, int var3, String var4, int var5, int var6, Runnable var7) {
      return new ConfigButton(var0, var1, var2, var3, Component.literal(var4), var7, true, false, var5, var6);
   }

   public static boolean contains(double var0, double var2, int var4, int var5, int var6, int var7) {
      byte var8;
      if (var0 >= var4 && var0 <= var4 + var6 && var2 >= var5 && var2 <= var5 + var7) {
         var8 = 1;
      } else {
         var8 = 0;
      }

      return (var8 != 0);
   }
}
