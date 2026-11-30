package com.soundify.ui.config;

import com.mojang.blaze3d.platform.InputConstants;
import com.soundify.client.SoundifyClient;
import com.soundify.config.ConfigStore;
import com.soundify.config.PitchSettings;
import com.soundify.config.ReplacementSettings;
import com.soundify.config.SoundifyConfig;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.catalog.CustomSounds;
import com.soundify.sound.replacement.CustomSoundReplacements;
import com.soundify.sound.replacement.ReplacementPackResources;
import com.soundify.sound.replacement.SoundFileScanner;
import com.soundify.ui.UiScale;
import com.soundify.ui.widget.ConfigUi;
import com.soundify.ui.widget.button.ConfigButton;
import com.soundify.ui.widget.button.ConfigButtonTemplate;
import com.soundify.ui.widget.button.ConfigToggleButton;
import com.soundify.ui.widget.card.ConfigBadge;
import com.soundify.ui.widget.card.ConfigCardTemplate;
import com.soundify.ui.widget.card.ConfigExpandableCard;
import com.soundify.ui.widget.card.ConfigGroupTemplate;
import com.soundify.ui.widget.dropdown.ConfigDropdownButton;
import com.soundify.ui.widget.dropdown.ConfigDropdownTemplate;
import com.soundify.ui.widget.dropdown.DropdownModal;
import com.soundify.ui.widget.input.ConfigTextField;
import com.soundify.ui.widget.panel.ConfigBrandHeader;
import com.soundify.ui.widget.panel.ConfigPanelTemplate;
import com.soundify.ui.widget.scroll.ConfigScrollbar;
import com.soundify.ui.widget.scroll.ConfigScrollbarRenderer;
import com.soundify.ui.widget.scroll.ConfigVirtualList;
import com.soundify.ui.widget.slider.ConfigDecimalSlider;
import com.soundify.ui.widget.slider.ConfigPercentSlider;
import com.soundify.ui.widget.slider.PitchRangeSlider;
import com.soundify.ui.widget.slider.VolumeSlider;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.function.UnaryOperator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;

final class ConfigScreen extends Screen {
   private static final int SETTINGS_BOTTOM_PADDING = 24;
   private static final String IMPORT_SOURCE_FOLDER = "__import_folder__";
   private static final int CATEGORY_CHANGE_Y = 10;
   private boolean pendingGuiScaleChange;
   private String categorySearchQuery;
   private int activeDropdownX;
   private static final int MAX_VOLUME = 100;
   private ConfigScreen.ScrollbarDrag scrollbarDrag;
   private static final int CONTENT_WIDTH = 900;
   private String dropFeedbackKind;
   private double animatedSidebarScroll;
   private static final int CATEGORY_SLIDER_Y = 9;
   private String cachedFilterQuery;
   private static final int ROW_HEIGHT = 38;
   private static final int DROPDOWN_ROW_HEIGHT = 22;
   private final Set<String> categoryFilterValues;
   private boolean librarySoundEntriesDirty;
   private static final int GAP = 12;
   private static final ConfigBadge NEW_SOUND_BADGE;
   private int cachedReplacementsHash;
   private int activeDropdownWidth;
   private final Map<String, ConfigToggleButton> settingsToggleButtons;
   private final ConfigSoundReload soundReload;
   private final Set<String> pinnedFilteredSoundIds;
   private List<Entry<String, String>> librarySoundEntries;
   private long dropFeedbackUntilNanos;
   private String activeDropdownSoundId;
   private final ConfigExpandableCard reverbSection;
   private static final int BOTTOM = 12;
   private EditBox categorySearchField;
   private static final Identifier LOGO_TEXTURE = Identifier.fromNamespaceAndPath("soundify-reborn", "textures/gui/logo_rounded.png");
   private int activeDropdownScroll;
   private static final String CUSTOM_SOUND_IMPORT_DROPDOWN = "__custom_sound_import__";
   private String dropFeedbackLabel;
   private static final int DROPDOWN_MAX_ROWS = 6;
   private final ConfigExpandableCard killstreakSection;
   private static final int SIDEBAR_NAV_VERTICAL_MARGIN = 1;
   private static final int HEADER_LANGUAGE_MIN_WIDTH = 24;
   private static final float MAX_PITCH = 2.0F;
   private static final String CATEGORY_FILTER_ALL = "";
   private static final int PROFILE_ROW_HEIGHT = 44;
   private static final int MIN_SIDEBAR_WIDTH = 80;
   private static final int GROUP_GAP = 0;
   private final ConfigCategorySearch categorySearches;
   private int scrollbarDragOffset;
   private static final int HEADER_LANGUAGE_HORIZONTAL_PADDING = 16;
   private static final int SIDEBAR_CATEGORY_STEP = 20;
   private final ConfigExpandableCard guiScaleSection;
   private static final int SETTINGS_ROW_STEP = 44;
   private static final String DROP_FEEDBACK_PANEL = "panel";
   private static final String IMPORT_REPLACEMENT = "__import__";
   private static final int CUSTOM_SOUND_CARD_HEIGHT = 74;
   private static final ConfigNavigationController NAVIGATION;
   private double animatedRightScroll;
   private long lastScrollFrameNanos;
   private static final int DROPDOWN_BUTTON_HEIGHT = 18;
   private static final String CATEGORY_FILTER_DROPDOWN = "__category_filter__";
   private int lastMouseX;
   private static final int SETTINGS_CONTROL_Y = 12;
   private static final String CUSTOM_SOUND_UPDATE_DROPDOWN_PREFIX = "__custom_sound_update__:";
   private static final int RIGHT_SCROLLBAR_SPACE = 9;
   private static final int LOGO_TEXTURE_SIZE = 300;
   private static final ConfigBadge EDIT_SOUND_BADGE;
   private static final ConfigBrandHeader BRAND_HEADER;
   private static final int SIDEBAR_LOGO_LABEL_GAP = 3;
   private static final int PITCH_SLIDER_WIDTH = 132;
   private static final String DROP_FEEDBACK_SOUND_ROW = "sound_row";
   private static final int SETTINGS_DROPDOWN_Y = 13;
   private static final String IMPORT_SOURCE_FILE = "__import_file__";
   private static final int DROPDOWN_WIDTH = 112;
   private static final int CHANGE_BADGE_GAP = 6;
   private int sidebarScroll;
   private boolean showingSettingsTab;
   private static final int SIDEBAR_SCROLLBAR_GAP = 3;
   private static final int PANEL_HEADER_HEIGHT = 34;
   private boolean awaitingOpenConfigKey;
   private int lastMouseY;
   private static final String CATEGORY_FILTER_CHANGED = "__changed__";
   private static final int MIN_VOLUME = 0;
   private static final int HEADER_CONTROL_Y = 19;
   private static final int CUSTOM_SOUND_BUTTON_COUNT = 5;
   private int activeDropdownButtonHeight;
   private static final int HEADER_LOGO_SIZE = 24;
   private static final String DROP_FEEDBACK_CUSTOM_SOUND = "custom_sound";
   private final Map<String, Boolean> librarySoundMissingByFolder;
   private static final int CATEGORY_WIDGET_OVERSCAN = 76;
   private boolean showingReplaceTab;
   private int rightScroll;
   private static final int TOP = 12;
   private static final int CARD_SIDE_PADDING = 10;
   private String dropFeedbackId;
   private static final int CUSTOM_SOUND_BUTTON_Y = 42;
   private int targetRightScroll;
   private static final int RIGHT_SCROLLBAR_GAP = 3;
   private final Set<String> pendingLibrarySoundChecks;
   private boolean showingProfilesTab;
   private static final int SIDEBAR_NAV_BUTTON_HEIGHT = 18;
   private static final String CATEGORY_FILTER_EDITED = "__edited__";
   private int cachedPinnedHash;
   private static final int CUSTOM_SOUND_ROW_HEIGHT = 74;
   private final ConfigExpandableCard underwaterSection;
   private int targetSidebarScroll;
   private ConfigSoundCatalog soundCatalog;
   private static final String CATEGORY_FILTER_UNCHANGED = "__unchanged__";
   private int targetDropdownScroll;
   private static final String REPLACEMENT_IMPORT_DROPDOWN_PREFIX = "__replacement_import__:";
   private boolean categorySearchDirty;
   private static final long DROP_FEEDBACK_NANOS = 1800000000L;
   private static final int GROUP_HEADER_HEIGHT = 28;
   private static final int CATEGORY_ATTRIBUTE_HEADER_HEIGHT = 20;
   private static final int SIDEBAR_GROUP_HEADER_HEIGHT = 24;
   private final Screen parent;
   private boolean focusCategorySearchAfterRebuild;
   private static final int SETTINGS_CARD_HEIGHT = 44;
   private int activeDropdownY;
   private final Map<ConfigSoundGroup, List<ConfigSoundEntry>> filteredEntryCache;
   private static final int SIDEBAR_HEADER_PADDING = 3;
   private static final int HEADER_CONTROL_GAP = 8;
   private String cachedFilterValue;
   private ConfigPercentSlider guiScaleSlider;
   private static final String CATEGORY_FILTER_NEW = "__new__";
   private static final int CONTROL_GAP = 10;
   private boolean activeDropdownMultiSelect;
   private double animatedDropdownScroll;
   private int selectedCategoryIndex;
   private static final int CUSTOM_SOUND_BUTTON_HEIGHT = 18;
   private static final int CUSTOM_SOUND_BUTTON_GAP = 6;
   private static final int SLIDER_WIDTH = 112;
   private final List<ConfigScreen.SidebarButton> sidebarButtons;
   private static final int SIDEBAR_GROUP_GAP = 6;
   private DropdownModal activeDropdown;
   private boolean navigationRestored;
   private static final int SIDEBAR_LIST_TOP = 46;
   private static final int HEADER_CONTROL_HEIGHT = 18;
   private static final float MIN_PITCH = 0.0F;

   private void drawReplaceTab(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      int var5 = this.contentStartY();
      this.drawReplacePanelDropFeedback(var1, var2, var5 - this.rightScroll, var4);
      ConfigUi.scissor(var1, var2 + 1, this.scrollTop(), var4 - 2, this.scrollBottom() - this.scrollTop(), () -> {
         int var50 = 714866412;
         var50 = 1043701330;
         int var5x = var5 + 34;
         var50 = 1041300023;
         var var6 = this.librarySoundEntries;
         var50 = 547057856;
         if (this.librarySoundEntries.isEmpty()) {
            var50 = 644903826;
            var1.text(this.font, ConfigI18n.ui("No custom sounds added."), var2 + 16, var5x + 12, -3092014);
            var50 = 707153472;
         } else {
            var50 = 1125280119;
            int var29 = this.rightScroll;
            var50 = 1076637955;
            int var37 = this.scrollTop();
            int var42 = var6.size();
            var50 = 103529487;
            int var7 = ConfigVirtualList.firstVisibleIndex(var5x, 74, var29, var37, var42);
            var50 = 45349893;
            int var30 = this.rightScroll;
            var50 = 1757886313;
            int var38 = this.scrollBottom();
            int var43 = var6.size();
            var50 = 1061831665;
            int var8 = ConfigVirtualList.visibleEndIndex(var5x, 74, var30, var38, var43);
            var50 = 947105847;
            var50 = 1171356676;

            label88:
            while (var7 < var8) {
               var50 = 414094021 ^ var50;
               Object var16 = var6.get(var7);
               var50 = 1126502260 ^ var50;
               int var23 = var7 * 74;
               int var9 = var5x + var23;
               var50 = 783604461 ^ var50;
               int var24 = this.rightScroll;
               int var10 = var9 - var24;
               var50 = 1205980647 ^ var50;
               boolean var17 = this.isVisible(var10, 74);
               if (!var17) {
                  var50 = 1440926373 ^ var50;

                  label83:
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var50)) {
                        case 61572767:
                           var50 ^= 137554440;
                        case 228634835:
                           break label83;
                        case 767631689:
                           break;
                        case 1347613668:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                     }
                  }
               } else {
                  boolean var11;
                  boolean var12;
                  int var13;
                  Object var18;
                  byte var22;
                  label76: {
                     var50 = lonowmtvhwedorua(var50, 1821759205);
                     Object var31 = ((Entry)var16).getKey();
                     var11 = this.isDropFeedback(dslmadnmnt(dknlnorbrqeokse(), ubfkmpemoqrorsp(), var50), (String)var31);
                     var50 = 1920072845 ^ var50;
                     var12 = this.isLibraryCardHovered(var2, var4, var10);
                     var50 = 587627183 ^ var50;
                     int var32 = var2 + 1;
                     int var44 = var4 - 2;
                     this.drawConfigCard(var1, var32, var10, var44, 74, false, var11);
                     var50 = 441756779 ^ var50;
                     int var25 = var4 - 44;
                     var13 = Math.max(1, var25);
                     var50 = 1700899599 ^ var50;
                     var18 = ((Entry)var16).getValue();
                     var50 = 1956459178 ^ var50;
                     if (!var11) {
                        var50 = 603586305 ^ var50;
                        boolean var19 = this.isMissingLibrarySound((String)var18);
                        if (var19) {
                           var50 = 503398460 ^ var50;
                           var22 = 1;
                           var50 = 1775123040 ^ var50;
                           break label76;
                        }

                        var50 = 1401744294 ^ var50;
                     } else {
                        var50 = lonowmtvhwedorua(var50, 1886721191);
                     }

                     var22 = 0;
                     var50 = 608408058 ^ var50;
                  }

                  var50 = 1822987979 ^ var50;
                  String var20;
                  if (var11) {
                     var50 = 690093570 ^ var50;
                     var20 = this.dropFeedbackLabel;
                     var50 = lonowmtvhwedorua(var50, 720614172);
                  } else {
                     var50 = 1438235292 ^ var50;
                     var20 = this.customSoundHeading((String)var18);
                     var50 = 1449916290 ^ var50;
                  }

                  String var14 = var20;
                  var50 = 2067984637 ^ var50;
                  if (var22 != 0) {
                     var50 = 1252870078 ^ var50;
                     String var26 = ConfigI18n.ui(dslmadnmnt(imkhjubizvltqfx(), ubfkmpemoqrorsp(), var50));
                     String var21 = var20 + " (" + var26 + ")";
                     var14 = var21;
                     var50 = 554930246 ^ var50;
                  } else {
                     label67:
                     while (true) {
                        switch (ewghpsnuxtikprom.intfxjihstfbuyra(var50)) {
                           case 20351149:
                              var50 ^= 1807669240;
                              break label67;
                           case 1395029302:
                              break;
                           case 1575960652:
                              break label67;
                           case 1699886868:
                           default:
                              throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                        }
                     }
                  }

                  int var15 = var10 + 8;
                  var50 = 240456078 ^ var50;
                  Font var27 = this.font;
                  Font var33 = this.font;
                  var50 = 1980468038 ^ var50;
                  String var34 = ConfigUi.fitText(var33, var14, var13);
                  int var39 = var2 + 22;
                  var50 = 576617811 ^ var50;
                  int var46 = this.libraryHeadingColor(var12, var11, (var22 != 0));
                  var50 = 1376807515 ^ var50;
                  var1.text(var27, var34, var39, var15, var46);
                  var50 = 2080234798 ^ var50;
                  Font var28 = this.font;
                  Font var35 = this.font;
                  var50 = 263624772 ^ var50;
                  String var41;
                  if (var11) {
                     var50 = 1212489738 ^ var50;
                     var41 = ConfigI18n.ui(dslmadnmnt(caekxrgswkzjizb(), ubfkmpemoqrorsp(), var50));
                     var50 = 289789473 ^ var50;
                  } else {
                     var50 = 496204399 ^ var50;
                     var41 = (String)var18;
                     var50 = 1150520388 ^ var50;
                  }

                  var50 = 2030466586 ^ var50;
                  String var36 = ConfigUi.fitText(var35, var41, var13);
                  int var40 = var2 + 22;
                  int var45 = var15 + 15;
                  var50 = 202738160 ^ var50;
                  int var47;
                  if (var22 != 0) {
                     var50 = 1529157685 ^ var50;
                     var47 = -30584;
                     var50 = 420114939 ^ var50;
                  } else {
                     var50 = 630897095 ^ var50;
                     var47 = -3092014;
                     var50 = 1739968521 ^ var50;
                  }

                  var1.text(var28, var36, var40, var45, var47);
                  var50 = 1380816012 ^ var50;
               }

               var7++;

               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var50)) {
                     case 51479581:
                        var50 ^= 1863232022;
                     case 190026001:
                        continue label88;
                     case 598005222:
                        break;
                     case 2127506496:
                     default:
                        throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                  }
               }
            }

            var50 = lonowmtvhwedorua(var50, 1947915131);
         }
      });
      this.drawScrollbar(var1);
   }

   private boolean usesFramedDropdownRows() {
      byte var1;
      if (this.activeDropdown == null
         || this.activeDropdownSoundId.startsWith("__")
            && !"__category_filter__".equals(this.activeDropdownSoundId)
            && !"__custom_sound_import__".equals(this.activeDropdownSoundId)
            && !this.activeDropdownSoundId.startsWith("__custom_sound_update__:")
            && !this.activeDropdownSoundId.startsWith("__replacement_import__:")) {
         var1 = 0;
      } else {
         var1 = 1;
      }

      return (var1 != 0);
   }

   private int dropdownMinX() {
      return this.rightX() + 8;
   }

   private int scrollBottom() {
      return this.panelBottom() - 1;
   }

   private boolean hideCategoryTabTitle(int var1) {
      int var2 = Math.max(1, var1 * 20 / 100 - 24);
      if (this.font.width(this.currentTabTitle()) > var2) {
         return true;
      }

      int var5 = this.categoryFilterWidth(var1);
      Font var3 = this.font;
      byte var4;
      if (this.headerGuideButtonX(0, var1) - 8 - var1 * 20 / 100 - var5 - 4 < var3.width(ConfigI18n.ui("Search sounds...")) + 10) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      return (var4 != 0);
   }

   private static byte[] eeaihmxzukjetqp() {
      return new byte[]{-5, -118, 114, 1, 100, 80, 107, 68, 82, 104, 114, 23, 78, 13};
   }

   private int rightScrollbarHeight() {
      return Math.max(0, this.scrollBottom() - this.scrollTop());
   }

   @Override
   public void tick() {
      super.tick();
      if (this.pendingGuiScaleChange && !this.isDragging()) {
         this.pendingGuiScaleChange = false;
         byte var3;
         if (this.guiScaleSlider != null && this.guiScaleSlider.isFocused()) {
            var3 = 1;
         } else {
            var3 = 0;
         }

         this.applyGuiScale();
         if (var3 != 0 && this.showingSettingsTab && this.guiScaleSection.isExpanded()) {
            int var1 = this.contentStartY() + 220 + 12;
            int var2 = this.rightScroll;
            if (var1 - this.rightScroll < this.scrollTop()) {
               var2 = var1 - this.scrollTop();
            } else if (var1 - var2 + 20 > this.scrollBottom()) {
               var2 = var1 + 20 - this.scrollBottom();
            }

            int var5 = Math.max(0, Math.min(this.maxRightScroll(), var2));
            if (var5 != this.rightScroll) {
               this.targetRightScroll = var5;
               this.rightScroll = var5;
               this.animatedRightScroll = var5;
               this.rebuildWidgets();
            }
         }

         if (var3 != 0 && this.guiScaleSlider != null) {
            this.setFocused(this.guiScaleSlider);
         }
      }

      if (this.categorySearchDirty) {
         this.categorySearchDirty = false;
         this.closeDropdown();
         this.resetScroll();
         byte var4;
         if (this.categorySearchField != null && this.categorySearchField.isFocused()) {
            var4 = 1;
         } else {
            var4 = 0;
         }

         this.focusCategorySearchAfterRebuild = (var4 != 0);
         this.rebuildWidgets();
      }
   }

   private void setDropdownScroll(int var1) {
      int var2 = Math.max(0, Math.min(this.maxDropdownScroll(), var1));
      this.activeDropdownScroll = var2;
      this.targetDropdownScroll = var2;
      this.animatedDropdownScroll = var2;
   }

   private String previewSoundId() {
      return !this.resourcesUnlocked() ? "" : CustomSounds.registeredIds().stream().findFirst().orElse("");
   }

   private void drawSettingsLabel(GuiGraphicsExtractor var1, int var2, int var3, int var4, String var5) {
      int var6 = Math.max(1, this.soundRowLayout(var2, var4).dropdownX() - var2 - 22 - 10);
      int var7 = var3 + Math.max(4, 11);
      var1.text(this.font, ConfigUi.fitText(this.font, ConfigI18n.ui(var5), var6), var2 + 22, var7, -1);
      var1.text(this.font, ConfigUi.fitText(this.font, ConfigI18n.description(var5), var6), var2 + 22, var7 + 12, -5197390);
   }

   private void addVisibleSettingsButton(ConfigScreen.SoundRowLayout var1, int var2, String var3, Runnable var4) {
      this.addVisibleButton(var1.dropdownX(), var2 + 13, var1.dropdownWidth(), 18, var3, var4);
   }

   private void addVisibleSwingSoundCooldownSlider(int var1, int var2, int var3, int var4) {
      if (this.isVisible(var2, var4)) {
         int var8 = this.scrollBottom();
         IntConsumer var5 = var0 -> {
            SoundifyConfig.get().setSwingSoundCooldownMs(var0);
            ConfigStore.saveDebounced();
         };
         ConfigPercentSlider var7 = new ConfigPercentSlider(
            var1, var2, var3, var4, "Swing Sound Cooldown", 100, 500, SoundifyConfig.get().swingSoundCooldownMs(), this.scrollTop(), var8, " ms", var5
         );
         this.addRenderableWidget(var7);
      }
   }

   private boolean dropdownOpensUp() {
      if (this.activeDropdown == null) {
         return false;
      }

      int var1 = Math.min(6, this.activeDropdown.choices().size());
      int var2 = this.dropdownRowsBelow();
      byte var3;
      if (var2 < var1 && this.dropdownRowsAbove() > var2) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      return (var3 != 0);
   }

   private void drawCurrentTabTitle(GuiGraphicsExtractor var1, int var2, int var3) {
      if (!this.showingCategoryTab() || !this.hideCategoryTabTitle(var3)) {
         int var4;
         if (this.showingCategoryTab()) {
            var4 = Math.max(1, var3 * 20 / 100 - 24);
         } else {
            var4 = Math.max(1, this.headerGuideButtonX(var2, var3) - var2 - 22);
         }

         var1.text(this.font, ConfigUi.fitText(this.font, this.currentTabTitle(), var4), var2 + 12, 24, -1);
      }
   }

   private int settingsContentHeight() {
      return this.settingsLayout().contentHeight();
   }

   private int customSoundButtonWidth(int var1) {
      return Math.max(1, Math.min(70, Math.max(0, var1 - 28 - 24) / 5));
   }

   private int categorySearchWidth(int var1) {
      return Math.max(1, this.categoryHeaderControlWidth(var1) - this.categoryFilterWidth(var1) - 4);
   }

   private ConfigScreen.SettingsLayout settingsLayout() {
      byte var8;
      if (this.guiScaleSection.isExpanded()) {
         var8 = 6;
      } else {
         var8 = 5;
      }

      int var1 = 44 * var8;
      int var9 = var1 + 44;
      int var2 = -1;
      int var3 = -1;
      int var4 = -1;
      if (this.underwaterSection.isExpanded()) {
         var3 = var9 + 44;
         var4 = var9 + 88;
         int var10 = var9 + 176;
         var2 = var9;
         var9 = var10;
      }

      int var5 = -1;
      if (this.reverbSection.isExpanded()) {
         var5 = var9 + 44;
      }

      int var6;
      if (var5 >= 0) {
         var6 = var5 + 44;
      } else {
         var6 = var9;
      }

      return new ConfigScreen.SettingsLayout(var1, var2, var3, var4, var9, var5, var6 + 44 + 24);
   }

   private int categorySearchX(int var1, int var2) {
      return var1 + this.categoryHeaderLeftInset(var2);
   }

   private int animatedDropFeedbackColor(int var1, int var2, int var3) {
      double var4 = Math.min(1.0, Math.max(0L, this.dropFeedbackUntilNanos - System.nanoTime()) / 1.8E9);
      return Math.max(0, Math.min(255, (int)Math.round(var2 + (var3 - var2) * var4 * (0.75 + (0.5 + 0.5 * Math.sin((1.0 - var4) * Math.PI * 4.0)) * 0.25))))
            << 24
         | var1;
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      if (this.scrollbarDrag != ConfigScreen.ScrollbarDrag.NONE && var1.button() == 1) {
         this.scrollbarDrag = ConfigScreen.ScrollbarDrag.NONE;
         return true;
      } else {
         return super.mouseReleased(var1);
      }
   }

   private boolean beginDropdownScrollbarDrag(double var1, double var3) {
      int var5 = this.maxDropdownScroll();
      if (var5 > 0) {
         int var11 = this.dropdownScrollbarX();
         int var13 = this.dropdownScrollbarY();
         int var14 = this.dropdownScrollbarHeight();
         if (ConfigUi.contains(var1, var3, var11, var13, 6, var14)) {
            this.scrollbarDrag = ConfigScreen.ScrollbarDrag.DROPDOWN;
            int var6 = this.dropdownScrollbarThumbHeight();
            int var8 = this.dropdownScrollbarY();
            int var9 = this.dropdownScrollbarHeight();
            int var12 = this.activeDropdownScroll;
            int var7 = ConfigScrollbar.thumbY(var8, var9, var6, var5, var12);
            int var10;
            if (ConfigUi.contains(var1, var3, this.dropdownScrollbarX(), var7, 6, var6)) {
               var10 = (int)Math.round(var3) - var7;
            } else {
               var10 = var6 / 2;
            }

            this.scrollbarDragOffset = var10;
            this.updateScrollbarDrag(var3);
            return true;
         }
      }

      return false;
   }

   private void ensureFilteredEntryCacheFresh() {
      String var1 = this.normalizedSearchQuery();
      String var2 = Integer.toString(this.categoryFilterValues.hashCode());
      int var3 = this.pinnedFilteredSoundIds.hashCode();
      int var4 = ConfigStore.settings().replacementHash();
      if (!var1.equals(this.cachedFilterQuery) || !var2.equals(this.cachedFilterValue) || var3 != this.cachedPinnedHash || var4 != this.cachedReplacementsHash) {
         this.filteredEntryCache.clear();
         this.cachedFilterQuery = var1;
         this.cachedFilterValue = var2;
         this.cachedPinnedHash = var3;
         this.cachedReplacementsHash = var4;
      }
   }

   private int dropdownScrollbarHeight() {
      return this.dropdownLayout().scrollbarHeight();
   }

   private int rightX() {
      return this.contentX() + this.sidebarWidth() + 12;
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if (var1.button() == 1 && this.beginScrollbarDrag(var1.x(), var1.y())) {
         return true;
      }

      byte var4;
      if (this.activeDropdown != null && this.isInsideDropdown(var1.x(), var1.y())) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      if (var4 != 0 && this.selectDropdownChoice(var1.x(), var1.y())) {
         return true;
      }

      if (this.activeDropdown != null && var4 == 0) {
         int var5 = this.activeDropdownX;
         int var6 = this.activeDropdownY;
         int var7 = this.activeDropdownWidth;
         int var8 = this.activeDropdownButtonHeight;
         if (!ConfigUi.contains(var1.x(), var1.y(), var5, var6, var7, var8)) {
            this.closeDropdown();
            this.rebuildWidgets();
         }
      }

      if (var4 == 0 && this.previewCardAt(var1.x(), var1.y())) {
         return true;
      }

      if (super.mouseClicked(var1, var2)) {
         return true;
      }

      byte var3;
      if (var1.button() == 1 && var4 == 0 && this.handleExpandableCardClick(var1.x(), var1.y())) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      return (var3 != 0);
   }

   private int dropdownWidth() {
      return this.activeDropdown == null
         ? 0
         : Math.max(1, Math.min(Math.max(this.activeDropdownWidth, this.dropdownContentWidth()), Math.max(1, this.dropdownMaxX() - this.dropdownMinX())));
   }

   private void updateSidebarButtonPositions() {
      int var11 = 1390019551;
      var11 = 1653045947;
      var var1 = this.sidebarButtons.iterator();
      var11 = 1156561610;

      label23:
      while (true) {
         boolean var2 = var1.hasNext();
         if (!var2) {
            var11 = lonowmtvhwedorua(var11, 847680906);
            return;
         }

         var11 = 1075234390 ^ var11;
         Object var3 = var1.next();
         var11 = 1819863168 ^ var11;
         ConfigButton var4 = ((ConfigScreen.SidebarButton)var3).button();
         int var5 = this.sidebarTop();
         int var8 = ((ConfigScreen.SidebarButton)var3).contentY();
         int var6 = var5 + var8;
         int var9 = this.sidebarScroll;
         int var7 = var6 - var9;
         var4.setY(var7);
         var11 = 1012110387 ^ var11;

         while (true) {
            switch (ewghpsnuxtikprom.intfxjihstfbuyra(var11)) {
               case 72791177:
                  var11 ^= 272480997;
                  continue label23;
               case 503134853:
                  break;
               case 934851575:
                  continue label23;
               case 1557149186:
               default:
                  throw new RuntimeException();
            }
         }
      }
   }

   public static String dslmadnmnt(byte[] var0, byte[] var1, int var2) {
      byte[] var3 = Integer.toString(var2).getBytes();

      for (int var4 = 0; var4 < var0.length; var4++) {
         byte var6 = var0[var4];
         int var12 = var4 % var3.length;
         byte var10 = var3[var12];
         int var7 = var6 ^ var10;
         var0[var4] = (byte)var7;
         byte var8 = var0[var4];
         int var13 = var4 % var1.length;
         byte var11 = var1[var13];
         int var9 = var8 ^ var11;
         var0[var4] = (byte)var9;
      }

      return new String(var0, StandardCharsets.UTF_16);
   }

   private boolean isVisible(int var1, int var2) {
      byte var3;
      if (var1 + var2 > this.scrollTop() && var1 < this.scrollBottom()) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      return (var3 != 0);
   }

   private int killCategorySettingsHeight(ConfigSoundCategory var1) {
      return !this.isKillCategory(var1) ? 0 : 44 * (1 + this.killstreakSection.visibleChildCount());
   }

   private int headerGuideButtonX(int var1, int var2) {
      int var3 = this.headerGuideButtonWidth(var2);
      return this.headerLanguageButtonX(var1, var2) - 8 - var3;
   }

   private int sidebarTop() {
      return 46;
   }

   private void addVisibleReverbStrengthSlider(int var1, int var2, int var3, int var4) {
      if (this.isVisible(var2, var4)) {
         int var7 = this.scrollBottom();
         ConfigPercentSlider var6 = new ConfigPercentSlider(
            var1, var2, var3, var4, "Reverb Level", 0, 200, SoundifyConfig.get().wideReverbStrength(), this.scrollTop(), var7, var0 -> {
               SoundifyConfig.get().setWideReverbStrength(var0);
               ConfigStore.saveDebounced();
            }
         );
         this.addRenderableWidget(var6);
      }
   }

   private void addVisibleKillstreakTimeoutSlider(int var1, int var2, int var3, int var4) {
      if (this.isVisible(var2, var4)) {
         int var8 = this.scrollBottom();
         IntConsumer var5 = var0 -> {
            SoundifyConfig.get().setKillstreakTimeoutSeconds(var0);
            ConfigStore.saveDebounced();
         };
         ConfigPercentSlider var7 = new ConfigPercentSlider(
            var1, var2, var3, var4, "Killstreak Timeout", 10, 120, SoundifyConfig.get().killstreakTimeoutSeconds(), this.scrollTop(), var8, " s", var5
         );
         this.addRenderableWidget(var7);
      }
   }

   private int filteredEntryCount(ConfigSoundCategory var1) {
      var var2 = var1.groups().stream();
      ToIntFunction<ConfigSoundGroup> var3 = var1x -> this.filteredEntries(var1x).size();
      return var2.mapToInt(var3).sum();
   }

   private int sidebarViewportHeight() {
      return Math.max(0, Minecraft.getInstance().getWindow().getGuiScaledHeight() - 12 - 1 - 46);
   }

   private boolean resourcesUnlocked() {
      byte var1;
      if (this.configVisible() && ReplacementPackResources.resourceGateOpen()) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      return (var1 != 0);
   }

   private void drawSidebarGroupHeader(GuiGraphicsExtractor var1, int var2, int var3, String var4) {
      if (var3 < this.sidebarBottom() && var3 + 24 > this.sidebarTop()) {
         ConfigUi.SECTION_HEADER_TEMPLATE.drawLabel(var1, this.font, var2 + 1, var3, this.sidebarWidth() - 2, 24, ConfigUi.navigationLabel(var4), false);
      }
   }

   private boolean isDropdownHovered(double var1, double var3) {
      byte var5;
      if (this.activeDropdown != null && this.isInsideDropdown(var1, var3)) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      return (var5 != 0);
   }

   private void buildSettingsTabWidgets(int var1, int var2) {
      int var3 = this.contentStartY() - this.rightScroll;
      ConfigScreen.SettingsLayout var4 = this.settingsLayout();
      ConfigScreen.SoundRowLayout var5 = this.soundRowLayout(var1, var2);
      String var29;
      if (this.awaitingOpenConfigKey) {
         var29 = ConfigI18n.ui("Press a key...");
      } else {
         var29 = SoundifyClient.openConfigKeyLabel().getString();
      }

      this.addVisibleSettingsButton(var5, var3, var29, () -> {
         this.awaitingOpenConfigKey = true;
         this.rebuildWidgets();
      });
      boolean var30 = SoundifyConfig.get().showJoinSuggestion();
      Runnable var35 = () -> {
         SoundifyConfig var1x = SoundifyConfig.get();
         byte var2x;
         if (!var1x.showJoinSuggestion()) {
            var2x = 1;
         } else {
            var2x = 0;
         }

         var1x.setShowJoinSuggestion((var2x != 0));
         ConfigStore.save();
         this.rebuildWidgets();
      };
      this.addVisibleSettingsToggle(var5, var3 + 44, "Show Suggestion", var30, var35);
      boolean var31 = SoundifyConfig.get().craftingSoundsEnabled();
      Runnable var36 = () -> {
         SoundifyConfig var1x = SoundifyConfig.get();
         byte var2x;
         if (!var1x.craftingSoundsEnabled()) {
            var2x = 1;
         } else {
            var2x = 0;
         }

         var1x.setCraftingSoundsEnabled((var2x != 0));
         ConfigStore.save();
         this.rebuildWidgets();
      };
      this.addVisibleSettingsToggle(var5, var3 + 88, "Crafting Sounds", var31, var36);
      this.addVisibleSwingSoundCooldownSlider(var5.dropdownX(), var3 + 132 + 12, var5.dropdownWidth(), 20);
      ConfigExpandableCard var15 = this.guiScaleSection;
      boolean var32 = SoundifyConfig.get().followVanillaGuiScale();
      Runnable var37 = () -> {
         SoundifyConfig var1x = SoundifyConfig.get();
         byte var2x;
         if (!var1x.followVanillaGuiScale()) {
            var2x = 1;
         } else {
            var2x = 0;
         }

         var1x.setFollowVanillaGuiScale((var2x != 0));
         this.applyGuiScale();
      };
      this.addVisibleExpandableSettingsButton(var5, var3 + 176, var15, var32, var37);
      if (this.guiScaleSection.isExpanded()) {
         int var6 = var3 + 220 + 12;
         if (this.isVisible(var6, 20)) {
            int var16 = var5.dropdownX();
            int var38 = var5.dropdownWidth();
            int var45 = this.scrollTop();
            int var46 = this.scrollBottom();
            IntConsumer var47 = var1x -> {
               SoundifyConfig.get().setGuiScale(var1x);
               ConfigStore.saveDebounced();
               this.pendingGuiScaleChange = true;
            };
            ConfigPercentSlider var8 = new ConfigPercentSlider(
               var16, var6, var38, 20, "Soundify GUI Scale", 1, 4, SoundifyConfig.get().guiScale(), var45, var46, "x", true, var47
            );
            this.guiScaleSlider = var8;
            this.addRenderableWidget(this.guiScaleSlider);
         }
      }

      int var17 = var4.underwaterRow();
      ConfigExpandableCard var18 = this.underwaterSection;
      boolean var33 = SoundifyConfig.get().underwaterAudioEnabled();
      Runnable var39 = () -> {
         SoundifyConfig var1x = SoundifyConfig.get();
         byte var2x;
         if (!var1x.underwaterAudioEnabled()) {
            var2x = 1;
         } else {
            var2x = 0;
         }

         var1x.setUnderwaterAudioEnabled((var2x != 0));
         ConfigStore.save();
         this.rebuildWidgets();
      };
      this.addVisibleExpandableSettingsButton(var5, var3 + var17, var18, var33, var39);
      if (var4.underwaterLowpassRow() >= 0) {
         int var9 = var5.dropdownX();
         int var19 = var4.underwaterLowpassRow();
         this.addVisibleUnderwaterLowpassSlider(var9, var3 + var19 + 12, var5.dropdownWidth(), 20);
         int var10 = var5.dropdownX();
         int var20 = var4.underwaterBassReverbRow();
         this.addVisibleUnderwaterBassReverbSlider(var10, var3 + var20 + 12, var5.dropdownWidth(), 20);
         int var11 = var5.dropdownX();
         int var21 = var4.underwaterPitchRow();
         this.addVisibleUnderwaterPitchSlider(var11, var3 + var21 + 12, var5.dropdownWidth(), 20);
         int var12 = var5.dropdownX();
         int var22 = var4.underwaterPitchRow();
         int var23 = var5.dropdownWidth();
         String var40 = ConfigI18n.ui("Customize");
         Runnable var43 = () -> {
            Gui var2x = this.minecraft.gui;
            ReverbSettingsScreen var1x = new ReverbSettingsScreen(this, true);
            var2x.setScreen(var1x);
         };
         this.addVisibleButton(var12, var3 + var22 + 44 + 12, var23, 20, var40, var43);
      }

      int var24 = var4.wideReverbRow();
      ConfigExpandableCard var25 = this.reverbSection;
      boolean var34 = SoundifyConfig.get().wideReverbEnabled();
      Runnable var41 = () -> {
         SoundifyConfig var1x = SoundifyConfig.get();
         byte var2x;
         if (!var1x.wideReverbEnabled()) {
            var2x = 1;
         } else {
            var2x = 0;
         }

         var1x.setWideReverbEnabled((var2x != 0));
         ConfigStore.save();
         this.rebuildWidgets();
      };
      this.addVisibleExpandableSettingsButton(var5, var3 + var24, var25, var34, var41);
      if (var4.reverbStrengthRow() >= 0) {
         int var13 = var5.dropdownX();
         int var26 = var4.reverbStrengthRow();
         this.addVisibleReverbStrengthSlider(var13, var3 + var26 + 12, var5.dropdownWidth(), 20);
         int var14 = var5.dropdownX();
         int var27 = var4.reverbStrengthRow();
         int var28 = var5.dropdownWidth();
         String var42 = ConfigI18n.ui("Customize");
         Runnable var44 = () -> {
            Gui var2x = this.minecraft.gui;
            ReverbSettingsScreen var1x = new ReverbSettingsScreen(this, false);
            var2x.setScreen(var1x);
         };
         this.addVisibleButton(var14, var3 + var27 + 44 + 12, var28, 20, var42, var44);
      }
   }

   private void buildSidebar() {
      int var34 = 170897842;
      var34 = 2121052753;
      this.sidebarButtons.clear();
      var34 = 709037201;
      int var1 = this.contentX();
      var34 = 2012904116;
      int var2 = this.sidebarTop();
      var34 = 940203805;
      int var3 = this.sidebarBottom();
      var34 = 472696224;
      int var4 = var2 - this.sidebarScroll + 24;
      var34 = 1012550433;
      int var5 = this.sidebarWidth() - 2;
      var34 = 1536244018;
      if (this.resourcesUnlocked()) {
         var34 = 1739788846;
         int var6 = 0;
         var34 = 1539860145;

         while (true) {
            ConfigSoundCatalog var17 = this.soundCatalog;
            var var18 = var17.categories();
            int var19 = var18.size();
            if (var6 >= var19) {
               var34 = 341110732 ^ var34;
               break;
            }

            Object var10;
            byte var16;
            label58: {
               var34 = 283294564 ^ var34;
               ConfigSoundCatalog var8 = this.soundCatalog;
               var var9 = var8.categories();
               var10 = var9.get(var6);
               var34 = 136909660 ^ var34;
               var34 = 1487859313 ^ var34;
               boolean var11 = this.showingReplaceTab;
               if (!var11) {
                  var34 = 865626683 ^ var34;
                  boolean var12 = this.showingProfilesTab;
                  if (!var12) {
                     var34 = 509974526 ^ var34;
                     boolean var13 = this.showingSettingsTab;
                     if (!var13) {
                        var34 = 1661002386 ^ var34;
                        int var14 = this.selectedCategoryIndex;
                        if (var14 == var6) {
                           var34 = 1769748843 ^ var34;
                           var16 = 1;
                           var34 = 1267521519 ^ var34;
                           break label58;
                        }

                        var34 = lonowmtvhwedorua(var34, 778994541);
                     } else {
                        var34 = lonowmtvhwedorua(var34, 1299079679);
                     }
                  } else {
                     label55:
                     while (true) {
                        switch (ewghpsnuxtikprom.intfxjihstfbuyra(var34)) {
                           case 233269484:
                              var34 ^= 1393292801;
                           case 1231702687:
                              break label55;
                           case 1795165331:
                              break;
                           case 2143472674:
                           default:
                              throw new RuntimeException();
                        }
                     }
                  }
               } else {
                  var34 = 1620286522 ^ var34;
               }

               var16 = 0;
               var34 = 211709417 ^ var34;
            }

            var34 = 2008654138 ^ var34;
            int var15 = var1 + 1;
            var34 = 266069479 ^ var34;
            String var21 = ((ConfigSoundCategory)var10).name();
            final int categoryIndex = var6;
            Runnable var28 = () -> {
               this.rememberCurrentCategoryScroll();
               this.showingReplaceTab = false;
               this.showingProfilesTab = false;
               this.showingSettingsTab = false;
               this.selectedCategoryIndex = categoryIndex;
               this.categorySearchQuery = this.categorySearches.queryFor(((ConfigSoundCategory)var10).id());
               this.pinnedFilteredSoundIds.clear();
               this.restoreSelectedCategoryScroll();
               this.closeDropdown();
               this.rebuildWidgets();
               this.rememberNavigation();
            };
            var34 = 980736224 ^ var34;
            ConfigButton var7 = ConfigUi.clippedNavButton(var15, var4, var5, 18, var21, (var16 != 0), var2, var3, var28);
            var34 = 1101824501 ^ var34;
            this.addSidebarButton(var7);
            var34 = 1426841362 ^ var34;
            var4 += 20;
            var34 = 1466293094 ^ var34;
            var6++;
            var34 = 767340070 ^ var34;
         }
      } else {
         var34 = 1335658877;
      }

      int var32 = var2 - this.sidebarScroll + this.sidebarSoundsGroupHeight() + 24;
      var34 = 1718774412 ^ var34;
      if (this.resourcesUnlocked()) {
         var34 = 1444169536 ^ var34;
         var34 = 1762930955 ^ var34;
         String var22 = ConfigI18n.ui(dslmadnmnt(gksgqjleqbhzdbo(), ubfkmpemoqrorsp(), var34));
         boolean var25 = this.showingReplaceTab;
         Runnable var29 = () -> {
            this.rememberCurrentCategoryScroll();
            this.showingReplaceTab = true;
            this.showingProfilesTab = false;
            this.showingSettingsTab = false;
            this.librarySoundEntriesDirty = true;
            this.pinnedFilteredSoundIds.clear();
            this.resetScroll();
            this.closeDropdown();
            this.rebuildWidgets();
            this.rememberNavigation();
         };
         var34 = 272754754 ^ var34;
         this.addSidebarButton(ConfigUi.clippedNavButton(var1 + 1, var32, var5, 18, var22, var25, var2, var3, var29));
         var34 = 1365404240 ^ var34;
         var34 = 1938371019 ^ var34;
         String var23 = ConfigI18n.ui(dslmadnmnt(qzhcbksugvuiwvc(), ubfkmpemoqrorsp(), var34));
         boolean var26 = this.showingProfilesTab;
         Runnable var30 = () -> {
            this.rememberCurrentCategoryScroll();
            this.showingReplaceTab = false;
            this.showingProfilesTab = true;
            this.showingSettingsTab = false;
            this.pinnedFilteredSoundIds.clear();
            this.resetScroll();
            this.closeDropdown();
            this.rebuildWidgets();
            this.rememberNavigation();
         };
         var34 = 862122538 ^ var34;
         this.addSidebarButton(ConfigUi.clippedNavButton(var1 + 1, var32 + 20, var5, 18, var23, var26, var2, var3, var30));
         var34 = 706048711 ^ var34;
      } else {
         label41:
         while (true) {
            switch (ewghpsnuxtikprom.intfxjihstfbuyra(var34)) {
               case 20901964:
                  var34 ^= 350045567;
                  break label41;
               case 57815560:
               default:
                  throw new RuntimeException();
               case 576389481:
                  break label41;
               case 1848683204:
            }
         }
      }

      byte var20;
      if (this.resourcesUnlocked()) {
         var34 = 854252986 ^ var34;
         var20 = 40;
         var34 = lonowmtvhwedorua(var34, 1146952494);
      } else {
         var34 = 1640001179 ^ var34;
         var20 = 0;
         var34 = 393717775 ^ var34;
      }

      var34 = 706895191 ^ var34;
      var34 = 326190824 ^ var34;
      String var24 = ConfigI18n.ui(dslmadnmnt(dptwgrxufsaafyl(), ubfkmpemoqrorsp(), var34));
      boolean var27 = this.showingSettingsTab;
      Runnable var31 = () -> {
         this.rememberCurrentCategoryScroll();
         this.showingReplaceTab = false;
         this.showingProfilesTab = false;
         this.showingSettingsTab = true;
         this.pinnedFilteredSoundIds.clear();
         this.resetScroll();
         this.closeDropdown();
         this.rebuildWidgets();
         this.rememberNavigation();
      };
      var34 = 1920835568 ^ var34;
      this.addSidebarButton(ConfigUi.clippedNavButton(var1 + 1, var32 + var20, var5, 18, var24, var27, var2, var3, var31));
      var34 = 1354102135 ^ var34;
   }

   private void drawDropdown(GuiGraphicsExtractor var1, int var2, int var3) {
      if (this.activeDropdown != null) {
         ConfigDropdownTemplate var4 = ConfigUi.DROPDOWN_TEMPLATE;
         Font var5 = this.font;
         DropdownModal var6 = this.activeDropdown;
         ConfigDropdownTemplate.Layout var7 = this.dropdownLayout();
         boolean var8 = this.usesFramedDropdownRows();
         String var9 = ConfigI18n.ui("No items");
         var4.drawMenu(var1, var5, var6, var7, var8, var9, var2, var3);
      }
   }

   private void drawSidebarScrollbar(GuiGraphicsExtractor var1) {
      int var2 = this.sidebarScrollbarX();
      int var3 = this.sidebarScrollbarY();
      int var4 = this.sidebarScrollbarHeight();
      int var5 = this.sidebarScrollbarThumbHeight();
      int var6 = this.maxSidebarScroll();
      int var7 = this.sidebarScroll;
      ConfigScrollbarRenderer.draw(var1, var2, var3, var4, var5, var6, var7);
   }

   private void setRightScroll(int var1) {
      int var2 = Math.max(0, Math.min(this.maxRightScroll(), var1));
      if (this.rightScroll != var2 || this.targetRightScroll != var2 || this.animatedRightScroll != var2) {
         this.rightScroll = var2;
         this.targetRightScroll = var2;
         this.animatedRightScroll = var2;
         this.rebuildWidgets();
      }
   }

   private void advanceScrollAnimations() {
      long var1 = System.nanoTime();
      if (this.lastScrollFrameNanos == 0L) {
         this.lastScrollFrameNanos = var1;
         this.animatedRightScroll = this.rightScroll;
         this.animatedSidebarScroll = this.sidebarScroll;
         this.animatedDropdownScroll = this.activeDropdownScroll;
      } else {
         double var3 = Math.min(0.05, (var1 - this.lastScrollFrameNanos) / 1.0E9);
         this.lastScrollFrameNanos = var1;
         double var5 = 1.0 - Math.exp(-16.0 * var3);
         this.animatedRightScroll = this.animateScroll(this.animatedRightScroll, this.targetRightScroll, var5);
         this.animatedSidebarScroll = this.animateScroll(this.animatedSidebarScroll, this.targetSidebarScroll, var5);
         int var7 = this.maxDropdownScroll();
         this.targetDropdownScroll = Math.max(0, Math.min(var7, this.targetDropdownScroll));
         this.animatedDropdownScroll = Math.max(0.0, Math.min(var7, this.animateScroll(this.animatedDropdownScroll, this.targetDropdownScroll, var5)));
         this.activeDropdownScroll = (int)Math.round(this.animatedDropdownScroll);
         long var8 = Math.round(this.animatedRightScroll);
         long var10 = Math.round(this.animatedSidebarScroll);
         byte var12;
         if ((int)var8 != this.rightScroll) {
            var12 = 1;
         } else {
            var12 = 0;
         }

         byte var13;
         if ((int)var10 != this.sidebarScroll) {
            var13 = 1;
         } else {
            var13 = 0;
         }

         if (var12 != 0 || var13 != 0) {
            this.rightScroll = (int)var8;
            this.sidebarScroll = (int)var10;
            if (var12 != 0) {
               this.rebuildWidgets();
            } else {
               this.updateSidebarButtonPositions();
            }
         }
      }
   }

   @Override
   public void onFilesDrop(List<Path> var1) {
      if (!this.resourcesUnlocked()) {
         CustomSoundReplacementActions.toast("Soundify", "Resources are not ready yet");
      } else if (var1 != null && !var1.isEmpty()) {
         this.closeDropdown();
         if (this.showingReplaceTab) {
            this.handleReplaceTabFilesDrop(var1);
         } else if (!this.showingProfilesTab && !this.showingSettingsTab) {
            ConfigSoundEntry var2 = this.categoryDropEntryAt(this.lastMouseX, this.lastMouseY);
            if (var2 == null) {
               CustomSoundReplacementActions.toast("Soundify", "Drop audio on a sound row to replace it");
            } else {
               CustomSoundReplacementActions.useDroppedSoundSource(var1, var2x -> {
                  this.showDropFeedback("sound_row", var2.id(), var2x);
                  CustomSoundReplacementActions.importCustomSoundReplacement(var2.id(), var2x, () -> this.rebuildWidgets());
               });
            }
         } else {
            CustomSoundReplacementActions.toast("Soundify", "Open Library or a sound category before dropping audio");
         }
      } else {
         CustomSoundReplacementActions.toast("Soundify", "Drop a sound folder or file first");
      }
   }

   private static byte[] iokbghnwbhaffon() {
      return new byte[]{-1, -124, 115, 29, 99, 92, 108, 64, 85, 120};
   }

   private int dropdownVisibleRows() {
      if (this.activeDropdown == null) {
         return 0;
      }

      int var1 = Math.min(6, this.activeDropdown.choices().size());
      int var3;
      if (this.dropdownOpensUp()) {
         var3 = this.dropdownRowsAbove();
      } else {
         var3 = this.dropdownRowsBelow();
      }

      int var2 = var3;
      if (var3 <= 0) {
         var2 = Math.max(this.dropdownRowsAbove(), this.dropdownRowsBelow());
      }

      return Math.max(1, Math.min(var1, Math.max(1, var2)));
   }

   private void drawSidebarLogo(GuiGraphicsExtractor var1, int var2) {
      BRAND_HEADER.draw(var1, this.font, var2, 12, this.sidebarWidth(), 34);
   }

   private int dropdownY() {
      return this.dropdownOpensUp() ? this.activeDropdownY - this.dropdownHeight() - 2 : this.activeDropdownY + this.activeDropdownButtonHeight + 2;
   }

   private int rowsForDropdownHeight(int var1) {
      return Math.max(0, (var1 - 4) / 22);
   }

   private int rightScrollbarX() {
      return this.rightX() + this.rightWidth() + 3;
   }

   private void buildCategorySearchField(int var1, int var2) {
      byte var5;
      if (!this.focusCategorySearchAfterRebuild && (this.categorySearchField == null || !this.categorySearchField.isFocused())) {
         var5 = 0;
      } else {
         var5 = 1;
      }

      ConfigTextField var3 = new ConfigTextField(
         this.font, this.categorySearchX(var1, var2), 19, this.categorySearchWidth(var2), 18, Component.literal(ConfigI18n.ui("Search"))
      );
      this.categorySearchField = var3;
      this.categorySearchField.setMaxLength(64);
      this.categorySearchField.setValue(this.categorySearchQuery);
      this.categorySearchField.setCanLoseFocus(true);
      this.categorySearchField.setHint(Component.literal(ConfigI18n.ui("Search sounds...")));
      this.categorySearchField.setResponder(var1x -> {
         if (var1x == null) {
            var1x = "";
         }

         if (!var1x.equals(this.categorySearchQuery)) {
            this.categorySearchQuery = var1x;
            ConfigSoundCategory var2x = this.selectedCategory();
            if (var2x != null) {
               this.categorySearches.setQuery(var2x.id(), var1x);
            }

            this.pinnedFilteredSoundIds.clear();
            this.categorySearchDirty = true;
         }
      });
      if (var5 != 0) {
         this.categorySearchField.setCursorPosition(this.categorySearchQuery.length());
      }

      this.addRenderableWidget(this.categorySearchField);
      if (var5 != 0) {
         this.setInitialFocus(this.categorySearchField);
      }

      this.focusCategorySearchAfterRebuild = false;
   }

   private static byte[] ubfkmpemoqrorsp() {
      return new byte[]{52, 67, 70, 122, 80, 8, 91, 20, 103};
   }

   private void addVisibleReplacementDropdownButton(int var1, int var2, int var3, int var4, ConfigSoundEntry var5) {
      if (this.isCategoryControlVisible(var2, var4)) {
         int var8 = this.scrollBottom();
         BooleanSupplier var9 = () -> {
            byte var1x;
            if (this.activeDropdown != null && this.isInsideDropdown(this.lastMouseX, this.lastMouseY)) {
               var1x = 1;
            } else {
               var1x = 0;
            }

            return (var1x != 0);
         };
         Runnable var10 = () -> this.toggleReplacementDropdown(var5, var1, var2, var3);
         ConfigDropdownButton var7 = new ConfigDropdownButton(
            var1, var2, var3, var4, this.replacementButtonLabel(var5.id()), var5.id().equals(this.activeDropdownSoundId), this.scrollTop(), var8, var9, var10
         );
         this.addRenderableWidget(var7);
      }
   }

   private int categoryWidgetTop() {
      return this.categoryListStartY() - 76;
   }

   private static byte[] aqmvtiotdqhhvid() {
      return new byte[]{-5, -113, 115, 29, 102, 97, 109, 85, 95, 106, 114, 22, 79, 0, 62, 12, 34, 61, 12, 20, 119, 44, 101, 84, 109, 125, 81, 95};
   }

   private void setPitch(ConfigSoundEntry var1, float var2, float var3) {
      PitchSettings.set(var1.id(), Math.max(0.0F, Math.min(2.0F, var2)), Math.max(0.0F, Math.min(2.0F, var3)));
   }

   private void addVisibleUnderwaterLowpassSlider(int var1, int var2, int var3, int var4) {
      if (this.isVisible(var2, var4)) {
         int var7 = this.scrollBottom();
         ConfigPercentSlider var6 = new ConfigPercentSlider(
            var1, var2, var3, var4, "Underwater Lowpass", 0, 200, SoundifyConfig.get().underwaterLowpassStrength(), this.scrollTop(), var7, var0 -> {
               SoundifyConfig.get().setUnderwaterLowpassStrength(var0);
               ConfigStore.saveDebounced();
            }
         );
         this.addRenderableWidget(var6);
      }
   }

   private String currentTabTitle() {
      if (!this.resourcesUnlocked()) {
         return ConfigI18n.ui("Settings");
      }

      if (this.showingReplaceTab) {
         return ConfigI18n.ui("Library");
      }

      if (this.showingProfilesTab) {
         return ConfigI18n.ui("Profiles");
      }

      if (this.showingSettingsTab) {
         return ConfigI18n.ui("Settings");
      }

      ConfigSoundCategory var1 = this.selectedCategory();
      String var2;
      if (var1 == null) {
         var2 = ConfigI18n.ui("Sounds");
      } else {
         var2 = var1.name();
      }

      return var2;
   }

   private int dropdownHeight() {
      return Math.max(26, this.dropdownVisibleRows() * 22 + 4);
   }

   private void drawConfigCard(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7) {
      if (var7) {
         ConfigCardTemplate var8 = ConfigUi.CARD_TEMPLATE;
         int var9 = this.dropFeedbackBackgroundColor();
         int var10 = this.dropFeedbackEdgeColor();
         var8.feedback(var1, var2, var3, var4, var5, var9, var10, true);
      } else {
         ConfigUi.CARD_TEMPLATE.draw(var1, var2, var3, var4, var5, var6);
      }
   }

   private int headerGuideButtonWidth(int var1) {
      int var2;
      if (var1 < 440) {
         var2 = 18;
      } else {
         var2 = this.font.width(ConfigI18n.ui("User guide")) + 12;
      }

      return var2;
   }

   private int sidebarBottom() {
      return Math.max(this.sidebarTop(), this.panelBottom() - 1);
   }

   private int rightWidth() {
      return this.contentWidth() - this.sidebarWidth() - 12;
   }

   private int contentX() {
      return (this.width - this.contentWidth() - 9) / 2;
   }

   private int panelBottom() {
      return this.height - 12;
   }

   private Integer categoryScroll(String var1) {
      ConfigNavigationState var2 = NAVIGATION.snapshot();
      Integer var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.categoryScrolls().get(var1);
      }

      return var3;
   }

   private int rightScrollbarThumbHeight() {
      return ConfigScrollbar.thumbHeight(this.rightScrollbarHeight(), this.rightContentHeight(), 24);
   }

   private void addVisibleVolumeSlider(int var1, int var2, int var3, int var4, ConfigSoundEntry var5) {
      if (this.isCategoryControlVisible(var2, var4)) {
         int var8 = this.scrollTop();
         VolumeSlider var7 = new VolumeSlider(
            var1, var2, var3, var4, SoundifyConfig.get().getVolume(var5.id()), var8, this.scrollBottom(), var2x -> this.setVolume(var5, var2x)
         );
         this.addRenderableWidget(var7);
      }
   }

   @Override
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (this.configVisible()) {
         this.lastMouseX = var2;
         this.lastMouseY = var3;
         this.advanceScrollAnimations();
         ConfigUi.PANEL_TEMPLATE.backdrop(var1, this.width, this.height, 1711276032);
         int var5 = this.contentX();
         int var6 = this.sidebarWidth();
         int var7 = var5 + var6 + 12;
         int var8 = this.rightWidth();
         this.drawPanels(var1, var5, var6, var7, var8, this.panelBottom());
         this.drawSidebarText(var1, var5);
         this.drawCurrentTabTitle(var1, var7, var8);
         if (this.showingReplaceTab) {
            this.drawReplaceTab(var1, var7, 12, var8);
         } else if (this.showingProfilesTab) {
            this.drawProfilesTab(var1, var7, var8);
         } else if (this.showingSettingsTab) {
            this.drawSettingsTab(var1, var7, var8);
         } else {
            this.drawCategoryTab(var1, var7, 12, var8, var2, var3);
         }

         super.extractRenderState(var1, var2, var3, var4);
         if (this.activeDropdown != null) {
            this.drawDropdown(var1, var2, var3);
         }
      }
   }

   private void addVisibleSettingsToggle(ConfigScreen.SoundRowLayout var1, int var2, String var3, boolean var4, Runnable var5) {
      int var6 = var2 + 14;
      if (this.isVisible(var6, 16)) {
         Object var7 = this.settingsToggleButtons.computeIfAbsent(var3, var0 -> new ConfigToggleButton());
         String var10;
         if (var4) {
            var10 = "On";
         } else {
            var10 = "Off";
         }

         String var11 = ConfigI18n.ui(var10);
         MutableComponent var9 = Component.literal(ConfigI18n.ui(var3) + ": " + var11);
         int var12 = this.scrollTop();
         int var13 = this.scrollBottom();
         ((ConfigToggleButton)var7).configure(var1.dropdownX() + var1.dropdownWidth() - 30, var6, var4, var9, var12, var13, var5);
         this.addRenderableWidget((ConfigToggleButton)var7);
      }
   }

   private int categoryAttributeHeaderTopY() {
      return this.contentStartY() - 2;
   }

   private void drawSidebarText(GuiGraphicsExtractor var1, int var2) {
      this.drawSidebarLogo(var1, var2);
      ConfigPanelTemplate var3 = ConfigUi.PANEL_TEMPLATE;
      int var5 = this.sidebarWidth();
      var3.divider(var1, var2 + 1, this.sidebarTop() - 2, var5 - 2);
      int var4 = this.sidebarTop();
      int var6 = this.sidebarBottom();
      int var7 = this.sidebarTop();
      Runnable var8 = () -> {
         int var3x = this.sidebarTop() - this.sidebarScroll;
         if (this.resourcesUnlocked()) {
            this.drawSidebarGroupHeader(var1, var2, var3x, ConfigI18n.ui("Sounds"));
         }

         this.drawSidebarGroupHeader(var1, var2, var3x + this.sidebarSoundsGroupHeight(), ConfigI18n.ui("Others"));
      };
      ConfigUi.scissor(var1, var2 + 1, var4, this.sidebarWidth() - 2, var6 - var7, var8);
      this.drawSidebarScrollbar(var1);
   }

   private int dropFeedbackEdgeColor() {
      return this.animatedDropFeedbackColor(3985275, 176, 255);
   }

   private static boolean checkLibrarySoundMissing(String source) {
      try {
         return !SoundFileScanner.hasFiles(Path.of(source));
      } catch (InvalidPathException error) {
         return true;
      }
   }

   private boolean showingCategoryTab() {
      byte var1;
      if (this.resourcesUnlocked() && !this.showingReplaceTab && !this.showingProfilesTab && !this.showingSettingsTab) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      return (var1 != 0);
   }

   static {

      ConfigBrandHeader var0 = new ConfigBrandHeader(LOGO_TEXTURE, 300, 24, 3, 3, "Soundify", "v1.4", -1);
      BRAND_HEADER = var0;
      ConfigBadge.Style var4 = new ConfigBadge.Style(-2204915, 4, 2, 1, 2, 0.25F);
      ConfigBadge.Palette var6 = new ConfigBadge.Palette(-734801, -1202822, -7065088);
      ConfigBadge var1 = new ConfigBadge(var4, -1, var6);
      NEW_SOUND_BADGE = var1;
      ConfigBadge.Style var5 = new ConfigBadge.Style(-11365660, 4, 2, 1, 2, 0.25F);
      ConfigBadge.Palette var7 = new ConfigBadge.Palette(-3941898, -6241296, -13543287);
      ConfigBadge var2 = new ConfigBadge(var5, -1, var7);
      EDIT_SOUND_BADGE = var2;
      ConfigNavigationController var3 = new ConfigNavigationController();
      NAVIGATION = var3;
   }

   private String normalizedSearchQuery() {
      String var1;
      if (this.categorySearchQuery == null) {
         var1 = "";
      } else {
         var1 = this.categorySearchQuery.toLowerCase(Locale.ROOT).trim();
      }

      return var1;
   }

   private int dropdownRowsAbove() {
      return this.rowsForDropdownHeight(this.activeDropdownY - this.scrollTop() - 2);
   }

   private int sidebarContentHeight() {
      byte var1;
      if (this.resourcesUnlocked()) {
         var1 = 3;
      } else {
         var1 = 1;
      }

      return this.sidebarSoundsGroupHeight() + 24 + var1 * 20;
   }

   private boolean isMissingLibrarySound(String var1) {
      if (var1 != null && !var1.isBlank()) {
         Object var2 = this.librarySoundMissingByFolder.get(var1);
         if ((Boolean)var2 != null) {
            return (Boolean)var2;
         }

         if (this.pendingLibrarySoundChecks.add(var1)) {
            CompletableFuture var3 = CompletableFuture.supplyAsync(() -> checkLibrarySoundMissing(var1));
            Consumer<Boolean> var5 = var2x -> Minecraft.getInstance().execute(() -> {
               this.librarySoundMissingByFolder.put(var1, var2x);
               this.pendingLibrarySoundChecks.remove(var1);
            });
            var3.thenAccept(var5);
         }

         return false;
      } else {
         return true;
      }
   }

   private boolean previewCategorySoundCard(double var1, double var3) {
      int var37 = 1517519436;
      var37 = 1590290103;
      int var5 = this.rightX();
      var37 = 1945045715;
      int var6 = this.rightWidth();
      var37 = 268385617;
      ConfigScreen.SoundRowLayout var7 = this.soundRowLayout(var5, var6);
      var37 = 1666059674;
      ConfigSoundCategory var8 = this.selectedCategory();
      var37 = 1347410355;
      if (var8 == null) {
         var37 = 1415930788;
         return false;
      }

      var37 = 1276503119;
      int var9 = this.categoryGroupsStartY(var8) - this.rightScroll;
      var37 = 268457802;
      var var10 = var8.groups().iterator();
      var37 = 2114795573;

      label127:
      while (true) {
         boolean var19 = var10.hasNext();
         int var13;
         if (var19) {
            var37 = 459997236 ^ var37;
            Object var20 = var10.next();
            var37 = 237123441 ^ var37;
            var var11 = this.filteredEntries((ConfigSoundGroup)var20);
            var37 = 702261094 ^ var37;
            boolean var21 = var11.isEmpty();
            if (var21) {
               var37 = 1431804671 ^ var37;

               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var37)) {
                     case 229462130:
                     default:
                        throw new RuntimeException();
                     case 236189035:
                        var37 ^= 1774521052;
                        continue label127;
                     case 930714144:
                        break;
                     case 2090269599:
                        continue label127;
                  }
               }
            } else {
               var37 = lonowmtvhwedorua(var37, 58101682);
               int var12 = var9 + 28;
               var37 = 1114985682 ^ var37;
               int var25 = var11.size();
               int var26 = var25 * 38;
               int var22 = 28 + var26;
               var13 = var22 + 0;
               var37 = 1156566027 ^ var37;
               if (!(var3 < var12)) {
                  var37 = 608610585 ^ var37;
                  int var28 = var11.size();
                  int var29 = var28 * 38;
                  int var27 = var12 + var29;
                  if (!(var3 >= var27)) {
                     var37 = lonowmtvhwedorua(var37, 1313173961);
                     int var14 = (int)(var3 - var12) / 38;
                     var37 = 533354373 ^ var37;
                     Object var23 = var11.get(var14);
                     var37 = 30785327 ^ var37;
                     int var15 = var12 + var14 * 38;
                     var37 = 1867666500 ^ var37;
                     boolean var16 = ConfigUi.contains(var1, var3, var5 + 1, var15, var6 - 2, 38);
                     var37 = 2042939280 ^ var37;
                     var37 = 1308425857 ^ var37;
                     int var30 = var7.sliderX();
                     int var33 = var7.sliderWidth();
                     var37 = 1229163845 ^ var37;
                     boolean var17 = ConfigUi.contains(var1, var3, var30, var15 + 9, var33, 20);
                     var37 = 1420469022 ^ var37;
                     var37 = 1132668326 ^ var37;
                     int var31 = var7.pitchSliderX();
                     int var34 = var7.pitchSliderWidth();
                     var37 = 1247230936 ^ var37;
                     boolean var18 = ConfigUi.contains(var1, var3, var31, var15 + 9, var34, 20);
                     var37 = 508317114 ^ var37;
                     var37 = 880142822 ^ var37;
                     int var32 = var7.dropdownX();
                     int var35 = var7.dropdownWidth();
                     var37 = 129126641 ^ var37;
                     var37 = 1409208500 ^ var37;
                     if (var16) {
                        var37 = 1529870143 ^ var37;
                        if (!var17) {
                           var37 = 1102562323 ^ var37;
                           if (var18) {
                              var37 = 1580756625 ^ var37;
                              return false;
                           }

                           var37 = 1405341708 ^ var37;
                           if (!ConfigUi.contains(var1, var3, var32, var15 + 10, var35, 18)) {
                              var37 = 1396775840 ^ var37;
                              if (((ConfigSoundEntry)var23).previewOnly()) {
                                 var37 = 1598390558 ^ var37;
                                 CustomSoundReplacementActions.previewOrphanAsset(((ConfigSoundEntry)var23).sourcePath());
                                 var37 = 1324356054 ^ var37;
                              } else {
                                 var37 = lonowmtvhwedorua(var37, 510170122);
                                 var37 = 1436736234 ^ var37;
                                 var37 = 748902877 ^ var37;
                                 var37 = 1506788286 ^ var37;
                                 var37 = 1563221827 ^ var37;
                                 CustomSoundReplacementActions.previewSelectedSound(
                                    ((ConfigSoundEntry)var23).id(),
                                    SoundifyConfig.get().getVolumeMultiplier(((ConfigSoundEntry)var23).id()),
                                    SoundifyConfig.get().samplePitch(((ConfigSoundEntry)var23).id())
                                 );
                                 var37 = 1916771080 ^ var37;
                              }

                              return true;
                           }

                           while (true) {
                              switch (ewghpsnuxtikprom.intfxjihstfbuyra(var37)) {
                                 case 24805969:
                                    var37 = 234602141 ^ var37;
                                    return false;
                                 case 588169253:
                                 default:
                                    throw new RuntimeException();
                                 case 1015213130:
                                    break;
                                 case 1380483060:
                                    return false;
                              }
                           }
                        } else {
                           while (true) {
                              switch (ewghpsnuxtikprom.intfxjihstfbuyra(var37)) {
                                 case 221101038:
                                    var37 = 529508994 ^ var37;
                                    return false;
                                 case 464578673:
                                    break;
                                 case 967004152:
                                    return false;
                                 case 1941670203:
                                 default:
                                    throw new RuntimeException();
                              }
                           }
                        }
                     } else {
                        while (true) {
                           switch (ewghpsnuxtikprom.intfxjihstfbuyra(var37)) {
                              case 36246858:
                                 var37 = 1151360445 ^ var37;
                                 return false;
                              case 365672409:
                                 return false;
                              case 1690555465:
                              default:
                                 throw new RuntimeException();
                              case 2129093593:
                           }
                        }
                     }
                  }

                  var37 = 2055896354 ^ var37;
               } else {
                  label105:
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var37)) {
                        case 175113329:
                           var37 ^= 1590481979;
                        case 389502865:
                           break label105;
                        case 652455164:
                        default:
                           throw new RuntimeException();
                        case 1605737817:
                     }
                  }
               }
            }
         } else {
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var37)) {
                  case 70902507:
                     var37 = 2145674052 ^ var37;
                     return false;
                  case 1055751644:
                     break;
                  case 1636546061:
                  default:
                     throw new RuntimeException();
                  case 1643317570:
                     return false;
               }
            }
         }

         int var24 = var9 + var13;
         var9 = var24;
         var37 = 1221126450 ^ var37;
         var37 = 796572225 ^ var37;
      }
   }

   private void rebuildLibraryWidgets() {
      this.librarySoundEntriesDirty = true;
      this.librarySoundMissingByFolder.clear();
      this.pendingLibrarySoundChecks.clear();
      this.rebuildWidgets();
   }

   private int categoryFilterX(int var1, int var2) {
      return this.categorySearchX(var1, var2) + this.categorySearchWidth(var2) + 4;
   }

   private void rememberNavigation() {
      int var21 = 1169691005;
      var21 = 1676527103;
      HashMap var1 = new HashMap();
      var21 = 1616839812;
      HashMap var2 = new HashMap();
      var21 = 1711574029;
      var var3 = this.soundCatalog.categories().iterator();
      var21 = 1988834556;

      label52:
      while (true) {
         boolean var6 = var3.hasNext();
         if (var6) {
            var21 = 1918120739 ^ var21;
            Object var9 = var3.next();
            var21 = 394865795 ^ var21;
            ConfigCategorySearch var10 = this.categorySearches;
            String var15 = ((ConfigSoundCategory)var9).id();
            String var4 = var10.queryFor(var15);
            var21 = 1052451291 ^ var21;
            boolean var11 = var4.isEmpty();
            if (!var11) {
               var21 = 1442104842 ^ var21;
               String var16 = ((ConfigSoundCategory)var9).id();
               var1.put(var16, var4);
               var21 = 1010168715 ^ var21;
            } else {
               var21 = 1774269825 ^ var21;
            }

            String var17 = ((ConfigSoundCategory)var9).id();
            Integer var5 = this.categoryScroll(var17);
            var21 = 1306773143 ^ var21;
            if (var5 != null) {
               var21 = 1554636112 ^ var21;
               String var18 = ((ConfigSoundCategory)var9).id();
               var2.put(var18, var5);
               var21 = 641059063 ^ var21;
            } else {
               var21 = lonowmtvhwedorua(var21, 2057049511);
            }

            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var21)) {
                  case 259189499:
                     var21 ^= 98097354;
                     continue label52;
                  case 533701027:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
                  case 1012988829:
                     continue label52;
                  case 1152561075:
               }
            }
         }

         label46:
         while (true) {
            switch (ewghpsnuxtikprom.intfxjihstfbuyra(var21)) {
               case 38495643:
                  break;
               case 95272995:
                  var21 ^= 218425013;
                  break label46;
               case 275585889:
               default:
                  throw com.soundify.internal.Failures.propagate(new IOException());
               case 421334750:
                  break label46;
            }
         }

         if (this.showingCategoryTab()) {
            var21 = 1772624983 ^ var21;
            ConfigSoundCategory var19 = this.selectedCategory();
            var21 = 161603762 ^ var21;
            if (var19 != null) {
               var21 = 1687991151 ^ var21;
               var2.put(var19.id(), this.rightScroll);
               var21 = 41265030 ^ var21;
            } else {
               var21 = 1726551273 ^ var21;
            }
         } else {
            var21 = lonowmtvhwedorua(var21, 115402764);
         }

         ConfigNavigationController var8 = NAVIGATION;
         var21 = 1149634940 ^ var21;
         ConfigNavigationState var14 = new ConfigNavigationState(
            this.showingReplaceTab,
            this.showingProfilesTab,
            this.showingSettingsTab,
            this.selectedCategoryIndex,
            this.rightScroll,
            this.sidebarScroll,
            this.categorySearchQuery,
            Map.copyOf(var1),
            Map.copyOf(var2),
            Set.copyOf(this.categoryFilterValues)
         );
         var21 = 1838790209 ^ var21;
         var8.capture(var14);
         var21 = 1364285128 ^ var21;
         return;
      }
   }

   private static ConfigBadge badgeFor(ConfigSoundEntry.ChangeKind var0) {
      return switch (var0) {
         case NEW -> NEW_SOUND_BADGE;
         case EDIT -> EDIT_SOUND_BADGE;
         case NONE -> null;
         default -> {
            MatchException var2 = new MatchException(null, null);
            throw var2;
         }
      };
   }

   private boolean isOutsideRange(int var1, int var2, int var3, int var4) {
      byte var5;
      if (var1 + var2 > var3 && var1 < var4) {
         var5 = 0;
      } else {
         var5 = 1;
      }

      return (var5 != 0);
   }

   private int headerLanguageButtonX(int var1, int var2) {
      return var1 + var2 - 26 - 8 - this.headerLanguageButtonWidth();
   }

   private static byte[] gksgqjleqbhzdbo() {
      return new byte[]{-7, -124, 114, 1, 99, 85, 109, 67, 87, 117, 123, 19, 77, 17, 60, 20};
   }

   private boolean isInsideDropdown(double var1, double var3) {
      if (this.activeDropdown != null) {
         int var6 = this.dropdownX();
         int var7 = this.dropdownY();
         int var8 = this.dropdownWidth();
         int var9 = this.dropdownHeight();
         if (ConfigUi.contains(var1, var3, var6, var7, var8, var9)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      if (this.scrollbarDrag != ConfigScreen.ScrollbarDrag.NONE && var1.button() == 1) {
         this.updateScrollbarDrag(var1.y());
         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   private int maxRightScroll() {
      return Math.max(0, this.rightContentHeight() - this.scrollViewportHeight());
   }

   private int categoryGroupsStartY(ConfigSoundCategory var1) {
      return this.categoryListStartY() + this.killCategorySettingsHeight(var1);
   }

   @Override
   public boolean charTyped(CharacterEvent var1) {
      return this.categorySearchField != null && this.categorySearchField.isFocused() ? this.categorySearchField.charTyped(var1) : super.charTyped(var1);
   }

   private ConfigButton addVisibleButton(int var1, int var2, int var3, int var4, String var5, int var6, int var7, Runnable var8) {
      if (var7 <= var6) {
         return null;
      } else if (var2 + var4 > var6 && var2 < var7) {
         ConfigButton var9 = ConfigUi.clippedButton(var1, var2, var3, var4, var5, var6, var7, var8);
         this.addRenderableWidget(var9);
         return var9;
      } else {
         return null;
      }
   }

   private void toggleCustomSoundUpdateDropdown(String var1, String var2, int var3, int var4, int var5) {
      Path var6 = this.customSoundFolder(var2);
      this.toggleImportSourceDropdown(
         "__custom_sound_update__:" + var1,
         var3,
         var4,
         var5,
         () -> CustomSoundReplacementActions.chooseFolder(
            var6, var2xx -> CustomSoundReplacementActions.updateCustomSound(var1, var2xx, this::rebuildLibraryWidgets)
         ),
         () -> CustomSoundReplacementActions.chooseSoundFile(
            var6, var2xx -> CustomSoundReplacementActions.updateCustomSound(var1, var2xx, this::rebuildLibraryWidgets)
         )
      );
   }

   private int customSoundButtonX(int var1, int var2, int var3) {
      int var4 = this.customSoundButtonWidth(var2);
      return var1 + Math.max(0, (var2 - (5 * var4 + 24)) / 2) + var3 * (var4 + 6);
   }

   private int dropFeedbackBackgroundColor() {
      return this.animatedDropFeedbackColor(1980970, 112, 240);
   }

   private void drawKillCategorySettings(GuiGraphicsExtractor var1, int var2, int var3, ConfigSoundCategory var4) {
      if (this.isKillCategory(var4)) {
         int var5 = this.categoryListStartY() - this.rightScroll;
         this.drawSettingsSection(var1, var2, var5, var3, this.killstreakSection);
      }
   }

   private void restoreSelectedCategoryScroll() {
      ConfigSoundCategory var1 = this.selectedCategory();
      int var2;
      if (var1 == null) {
         var2 = 0;
      } else {
         var2 = Optional.ofNullable(this.categoryScroll(var1.id())).orElse(0);
      }

      int var3 = Math.max(0, var2);
      this.targetRightScroll = var3;
      this.rightScroll = var3;
      this.animatedRightScroll = this.rightScroll;
   }

   private static String categoryFilterAllLabel() {
      String var0;
      if (ConfigI18n.vietnamese()) {
         var0 = "Tất cả";
      } else {
         var0 = "All";
      }

      return var0;
   }

   private boolean isInsideRightPanel(double var1, double var3) {
      return ConfigUi.contains(var1, var3, this.rightX(), 12, this.rightWidth() + 9, this.panelBottom() - 12);
   }

   private static String categoryFilterUnchangedLabel() {
      String var0;
      if (ConfigI18n.vietnamese()) {
         var0 = "Chưa thay đổi";
      } else {
         var0 = "Unchanged";
      }

      return var0;
   }

   private void buildRightPanelWidgets() {
      int var1 = this.rightX();
      int var2 = this.rightWidth();
      if (!this.resourcesUnlocked()) {
         this.buildSettingsTabWidgets(var1, var2);
      } else {
         if (this.showingReplaceTab) {
            this.buildReplaceTabWidgets(var1, var2);
         } else if (this.showingProfilesTab) {
            this.buildProfilesTabWidgets(var1, var2);
         } else if (this.showingSettingsTab) {
            this.buildSettingsTabWidgets(var1, var2);
         } else {
            this.buildCategoryTabWidgets(var1, var2);
         }
      }
   }

   private int dropdownMaxX() {
      return this.rightX() + this.rightWidth() - 8;
   }

   private int sidebarSoundsGroupHeight() {
      int var1;
      if (this.resourcesUnlocked()) {
         var1 = 24 + this.soundCatalog.categories().size() * 20 + 6;
      } else {
         var1 = 0;
      }

      return var1;
   }

   private void setVolume(ConfigSoundEntry var1, int var2) {
      SoundifyConfig.get().setVolume(var1.id(), Math.max(0, Math.min(100, var2)));
      ConfigStore.saveDebounced();
   }

   private List<ConfigSoundEntry> computeFilteredEntries(ConfigSoundGroup var1) {
      String var2 = this.normalizedSearchQuery();
      var var3 = var1.entries().stream();
      Predicate<ConfigSoundEntry> var5 = this::matchesCategoryFilter;
      var var4 = var3.filter(var5);
      Predicate<ConfigSoundEntry> var6 = var2x -> {
         byte var3x;
         if (!var2.isBlank() && !this.matchesSearch(var2x, var2)) {
            var3x = 0;
         } else {
            var3x = 1;
         }

         return (var3x != 0);
      };
      return var4.filter(var6).toList();
   }

   private int dropdownContentWidth() {
      ConfigDropdownTemplate var1 = ConfigUi.DROPDOWN_TEMPLATE;
      Font var2 = this.font;
      DropdownModal var3 = this.activeDropdown;
      byte var4;
      if (this.maxDropdownScroll() > 0) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      return var1.contentWidth(var2, var3, (var4 != 0));
   }

   private static byte[] dptwgrxufsaafyl() {
      return new byte[]{-5, -123, 116, 31, 103, 95, 111, 85, 86, 119, 114, 22, 72, 8, 63, 14, 32, 33};
   }

   private int sidebarScrollbarThumbHeight() {
      return ConfigScrollbar.thumbHeight(this.sidebarScrollbarHeight(), this.sidebarContentHeight(), 18);
   }

   @Override
   public void removed() {
      this.rememberNavigation();
      super.removed();
   }

   private String replacementButtonLabel(String var1) {
      var var2 = ReplacementSettings.soundIds(var1);
      if (var2.size() > 1) {
         return ConfigI18n.ui("Random") + " (" + var2.size() + ")";
      }

      String var3 = SoundifyConfig.get().getReplacementCustomSoundId(var1);
      if (var3.isBlank()) {
         return ConfigI18n.ui("Default");
      }

      String var4 = SoundifyConfig.get().getCustomSoundFolder(var3);
      return var4.isBlank() ? var3 : this.customSoundHeading(var4);
   }

   private int firstVisibleRowIndex(int var1, int var2) {
      return Math.max(0, Math.floorDiv(var2 - var1, 38));
   }

   private boolean handleCategorySearchKey(KeyEvent var1) {
      if (this.categorySearchField == null || !this.categorySearchField.isFocused()) {
         return false;
      } else if (var1.isSelectAll()) {
         this.categorySearchField.setCursorPosition(0);
         this.categorySearchField.setHighlightPos(this.categorySearchField.getValue().length());
         return true;
      } else {
         return this.categorySearchField.keyPressed(var1);
      }
   }

   private void drawReplacePanelDropFeedback(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      if (this.isDropFeedback("panel", "")) {
         int var5 = var2 + 116;
         int var6 = Math.max(1, var4 - 156);
         ConfigCardTemplate var7 = ConfigUi.CARD_TEMPLATE;
         int var8 = this.dropFeedbackBackgroundColor();
         int var9 = this.dropFeedbackEdgeColor();
         var7.feedback(var1, var5, var3, var6, 20, var8, var9, false);
         var1.text(this.font, ConfigUi.fitText(this.font, this.dropFeedbackLabel, var6 - 12), var5 + 8, var3 + 6, -1);
      }
   }

   private static byte[] imkhjubizvltqfx() {
      return new byte[]{-5, -114, 113, 4, 99, 88, 110, 95, 84, 112, 114, 29, 77, 13, 59, 5};
   }

   @Override
   public boolean isPauseScreen() {
      return false;
   }

   @Override
   protected void init() {
      if (!UiScale.refresh()) {
         super.init();
         this.guiScaleSlider = null;
         this.restoreNavigation();
         if (!this.configVisible()) {
            this.closeDropdown();
            this.resetScroll();
         } else {
            this.clampState();
            if (!this.resourcesUnlocked()) {
               this.showingReplaceTab = false;
               this.showingProfilesTab = false;
               this.showingSettingsTab = true;
               this.closeDropdown();
               this.resetScroll();
            }

            this.buildSidebar();
            this.buildRightPanelWidgets();
            int var1 = this.rightX();
            int var2 = this.rightWidth();
            int var3 = this.headerLanguageButtonWidth();
            int var4 = this.headerLanguageButtonX(var1, var2);
            int var6 = this.headerGuideButtonX(var1, var2);
            int var10 = this.headerGuideButtonWidth(var2);
            String var11;
            if (var2 < 440) {
               var11 = "?";
            } else {
               var11 = ConfigI18n.ui("User guide");
            }

            ConfigButton var5 = ConfigUi.button(var6, 19, var10, 18, var11, () -> {
               this.rememberNavigation();
               this.closeDropdown();
               CustomSoundReplacementActions.stopActivePreview();
               Gui var2x = this.minecraft.gui;
               ConfigGuideScreen var1x = new ConfigGuideScreen(this);
               var2x.setScreen(var1x);
            });
            var5.setTooltip(Tooltip.create(Component.literal(ConfigI18n.ui("User guide"))));
            this.addRenderableWidget(var5);
            String var12 = ConfigI18n.languageLabel();
            Runnable var13 = this::cycleLanguage;
            this.addRenderableWidget(ConfigUi.button(var4, 19, var3, 18, var12, var13));
            this.addRenderableWidget(ConfigUi.closeButton(var1 + var2 - 26, 19, 18, this::onClose));
         }
      }
   }

   private List<ConfigSoundEntry> filteredEntries(ConfigSoundGroup var1) {
      this.ensureFilteredEntryCacheFresh();
      return this.filteredEntryCache.computeIfAbsent(var1, this::computeFilteredEntries);
   }

   private ConfigDropdownTemplate.Layout dropdownLayout() {
      int var2 = this.dropdownX();
      int var3 = this.dropdownY();
      int var4 = this.dropdownWidth();
      int var5 = this.activeDropdownScroll / 22;
      return new ConfigDropdownTemplate.Layout(
         var2, var3, var4, 22, this.dropdownVisibleRows(), this.activeDropdown.choices().size(), var5, this.activeDropdownScroll % 22
      );
   }

   private void handleReplaceTabFilesDrop(List<Path> var1) {
      if (!this.isInsideRightPanel(this.lastMouseX, this.lastMouseY)) {
         CustomSoundReplacementActions.toast("Soundify", "Drop audio inside the Library panel");
      } else {
         String var2 = this.customSoundDropIdAt(this.lastMouseX, this.lastMouseY);
         if (var2 == null) {
            CustomSoundReplacementActions.useDroppedSoundSource(var1, var1x -> {
               this.showDropFeedback("panel", "", var1x);
               CustomSoundReplacementActions.addCustomSound(var1x, this::rebuildLibraryWidgets);
            });
         } else {
            CustomSoundReplacementActions.useDroppedSoundSource(var1, var2x -> {
               this.showDropFeedback("custom_sound", var2, var2x);
               CustomSoundReplacementActions.updateCustomSound(var2, var2x, this::rebuildLibraryWidgets);
            });
         }
      }
   }

   private static byte[] spvnavgfqqdcxak() {
      return new byte[]{-5, -113, 126, 19, 100, 100, 105, 77, 83, 103, 114, 2, 66, 57, 60, 55};
   }

   private int dropdownScrollbarThumbHeight() {
      int var1;
      if (this.activeDropdown == null) {
         var1 = 0;
      } else {
         var1 = this.dropdownLayout().thumbHeight();
      }

      return var1;
   }

   private void applyGuiScale() {
      this.closeDropdown();
      ConfigStore.save();
      this.minecraft.resizeGui();
   }

   private void toggleCategoryFilterDropdown(int var1, int var2) {
      if ("__category_filter__".equals(this.activeDropdownSoundId)) {
         this.closeDropdown();
         this.rebuildWidgets();
      } else {
         ArrayList var3 = new ArrayList();
         DropdownModal.Choice var12 = new DropdownModal.Choice("__new__", categoryFilterNewLabel());
         var3.add(var12);
         DropdownModal.Choice var13 = new DropdownModal.Choice("__edited__", ConfigI18n.ui("Edited"));
         var3.add(var13);
         DropdownModal.Choice var14 = new DropdownModal.Choice("__changed__", categoryFilterChangedLabel());
         var3.add(var14);
         DropdownModal.Choice var15 = new DropdownModal.Choice("__unchanged__", categoryFilterUnchangedLabel());
         var3.add(var15);
         var var4 = ConfigStore.settings().customSoundFolders().entrySet().iterator();

         while (true) {
            boolean var9 = var4.hasNext();
            if (!var9) {
               DropdownModal var16 = new DropdownModal(this.categoryFilterValues, var3, var1x -> {
                  this.activeDropdown.toggleSelection(var1x.value());
                  this.categoryFilterValues.clear();
                  this.categoryFilterValues.addAll(this.activeDropdown.selectedValues());
                  this.pinnedFilteredSoundIds.clear();
                  this.resetScroll();
                  this.rebuildWidgets();
               });
               this.activeDropdown = var16;
               this.activeDropdownSoundId = "__category_filter__";
               this.activeDropdownMultiSelect = true;
               this.activeDropdownX = this.categoryFilterX(var1, var2);
               this.activeDropdownY = categoryFilterButtonY();
               this.activeDropdownWidth = this.categoryFilterWidth(var2);
               this.activeDropdownButtonHeight = 18;
               this.setDropdownScroll(0);
               this.rebuildWidgets();
               return;
            }

            Object var10 = var4.next();
            Object var18 = ((Entry)var10).getKey();
            Object var20 = ((Entry)var10).getValue();
            String var19 = this.customSoundHeading((String)var20);
            DropdownModal.Choice var17 = new DropdownModal.Choice((String)var18, var19);
            var3.add(var17);
         }
      }
   }

   private String customSoundDropIdAt(double var1, double var3) {
      int var5 = this.rightX();
      int var6 = this.rightWidth();
      int var7 = this.contentStartY() + 34;
      var var8 = this.librarySoundEntries;
      int var9 = 0;

      while (true) {
         int var13 = var8.size();
         if (var9 >= var13) {
            return null;
         }

         int var14 = var9 * 74;
         int var11 = var7 + var14;
         int var15 = this.rightScroll;
         int var10 = var11 - var15;
         int var16 = var5 + 1;
         int var17 = var6 - 2;
         boolean var12 = ConfigUi.contains(var1, var3, var16, var10, var17, 74);
         if (var12) {
            return (String)((Entry)var8.get(var9)).getKey();
         }

         var9++;
      }
   }

   private void toggleImportSourceDropdown(String var1, int var2, int var3, int var4, Runnable var5, Runnable var6) {
      if (var1.equals(this.activeDropdownSoundId)) {
         this.closeDropdown();
         this.rebuildWidgets();
      } else {
         DropdownModal.Choice var7 = new DropdownModal.Choice("__import_folder__", ConfigI18n.ui("Sound folder"));
         DropdownModal.Choice var8 = new DropdownModal.Choice("__import_file__", ConfigI18n.ui("Single sound file"));
         DropdownModal var9 = new DropdownModal("", List.of(var7, var8), var2x -> {
            if ("__import_file__".equals(var2x.value())) {
               var6.run();
            } else {
               var5.run();
            }
         });
         this.activeDropdown = var9;
         this.activeDropdownSoundId = var1;
         this.activeDropdownMultiSelect = false;
         this.activeDropdownX = var2;
         this.activeDropdownY = var3;
         this.activeDropdownWidth = var4;
         this.activeDropdownButtonHeight = 18;
         this.setDropdownScroll(0);
         this.rebuildWidgets();
      }
   }

   private void addVisibleUnderwaterBassReverbSlider(int var1, int var2, int var3, int var4) {
      if (this.isVisible(var2, var4)) {
         int var7 = this.scrollBottom();
         ConfigPercentSlider var6 = new ConfigPercentSlider(
            var1, var2, var3, var4, "Underwater Bass Reverb", 0, 200, SoundifyConfig.get().underwaterBassReverbStrength(), this.scrollTop(), var7, var0 -> {
               SoundifyConfig.get().setUnderwaterBassReverbStrength(var0);
               ConfigStore.saveDebounced();
            }
         );
         this.addRenderableWidget(var6);
      }
   }

   private int categoryFilterWidth(int var1) {
      return Math.min(112, Math.max(48, Math.max(1, this.headerGuideButtonX(0, var1) - 8 - var1 * 20 / 100) / 3));
   }

   private ConfigSoundCategory selectedCategory() {
      if (!this.resourcesUnlocked()) {
         return null;
      }

      if (this.soundCatalog.categories().isEmpty()) {
         return null;
      }

      this.selectedCategoryIndex = Math.max(0, Math.min(this.selectedCategoryIndex, this.soundCatalog.categories().size() - 1));
      int var1 = this.selectedCategoryIndex;
      return this.soundCatalog.categories().get(var1);
   }

   private void addVisibleUnderwaterPitchSlider(int var1, int var2, int var3, int var4) {
      if (this.isVisible(var2, var4)) {
         int var7 = this.scrollBottom();
         ConfigDecimalSlider var6 = new ConfigDecimalSlider(
            var1, var2, var3, var4, "Underwater Pitch", 0.1F, 1.0F, 0.1F, SoundifyConfig.get().underwaterPitchReduction(), this.scrollTop(), var7, var0 -> {
               SoundifyConfig.get().setUnderwaterPitchReduction((float)var0);
               ConfigStore.saveDebounced();
            }
         );
         this.addRenderableWidget(var6);
      }
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.activeDropdown != null) {
         if (this.isInsideDropdown(var1, var3)) {
            int var10 = this.targetDropdownScroll;
            this.targetDropdownScroll = Math.max(0, Math.min(this.maxDropdownScroll(), var10 - (int)Math.round(var7 * 22.0)));
         }

         return true;
      } else if (this.isInsideSidebar(var1, var3)) {
         int var9 = this.targetSidebarScroll;
         long var11 = Math.round(var7 * 24.0);
         this.targetSidebarScroll = Math.max(0, Math.min(this.maxSidebarScroll(), var9 - (int)var11));
         return true;
      } else if (this.isInsideRightPanel(var1, var3)) {
         this.targetRightScroll = Math.max(0, Math.min(this.maxRightScroll(), this.targetRightScroll - (int)Math.round(var7 * 32.0)));
         return true;
      } else {
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   private void addVisibleExpandableSettingsButton(ConfigScreen.SoundRowLayout var1, int var2, ConfigExpandableCard var3, boolean var4, Runnable var5) {
      int var7 = var2 + 13;
      int var10 = var1.dropdownX();
      int var11 = var1.dropdownWidth();
      int var12 = this.scrollTop();
      int var13 = this.scrollBottom();
      UnaryOperator<String> var6 = ConfigI18n::ui;
      Runnable var14 = () -> {
         this.closeDropdown();
         this.rebuildWidgets();
      };
      var3.configureControls(var10, var7, var11, var12, var13, var4, var6, var5, var14);
      if (this.isVisible(var7, 18)) {
         this.addRenderableWidget(var3.valueButton());
         this.addRenderableWidget(var3.expandButton());
      }
   }

   private boolean isDropFeedback(String var1, String var2) {
      if (System.nanoTime() < this.dropFeedbackUntilNanos && this.dropFeedbackKind.equals(var1)) {
         if (var2 == null) {
            var2 = "";
         }

         if (this.dropFeedbackId.equals(var2)) {
            return true;
         }
      }

      return false;
   }

   private void closeDropdown() {
      this.activeDropdown = null;
      this.activeDropdownSoundId = "";
      this.activeDropdownMultiSelect = false;
      this.activeDropdownButtonHeight = 0;
      this.setDropdownScroll(0);
   }

   private static byte[] mbfrtocuyywjwqv() {
      return new byte[]{-5, -119, 114, 22, 101, 100, 99, 70, 81, 110, 114, 18, 78, 13, 61, 15, 44, 51, 2, 21, 119, 16, 100, 100};
   }

   private static byte[] mjtvdfnveefogxz() {
      return new byte[]{-5, -118, 126, 30, 100, 81, 104, 67, 85, 123};
   }

   private void setSidebarScroll(int var1) {
      int var2 = Math.max(0, Math.min(this.maxSidebarScroll(), var1));
      if (this.sidebarScroll != var2 || this.targetSidebarScroll != var2 || this.animatedSidebarScroll != var2) {
         this.sidebarScroll = var2;
         this.targetSidebarScroll = var2;
         this.animatedSidebarScroll = var2;
         this.updateSidebarButtonPositions();
      }
   }

   private void drawSettingsSection(GuiGraphicsExtractor var1, int var2, int var3, int var4, ConfigExpandableCard var5) {
      int var10 = var5.height(44, 44);
      int var11 = this.scrollTop();
      int var12 = this.scrollBottom();
      var5.setBounds(var2 + 1, var3, var4 - 2, var10, var11, var12);
      if (this.isVisible(var3, var5.height(44, 44))) {
         int var8 = Math.max(1, this.soundRowLayout(var2, var4).dropdownX() - var2 - 22 - 10);
         Font var9 = this.font;
         UnaryOperator<String> var6 = ConfigI18n::ui;
         UnaryOperator<String> var7 = ConfigI18n::description;
         int var13 = this.lastMouseX;
         int var14 = this.lastMouseY;
         double var16 = this.lastMouseX;
         double var18 = this.lastMouseY;
         byte var15;
         if (!this.isDropdownHovered(var16, var18)) {
            var15 = 1;
         } else {
            var15 = 0;
         }

         var5.draw(var1, var9, var2 + 1, var3, var4 - 2, var8, 44, 44, var6, var7, var13, var14, (var15 != 0));
      }
   }

   private void refreshLibrarySoundEntries() {
      this.librarySoundEntries = List.copyOf(ConfigStore.settings().customSoundFolders().entrySet());
      var var1 = this.librarySoundEntries.stream();
      Function<Entry<String, String>, String> var5 = Entry::getValue;
      Collector var6 = Collectors.toSet();
      Object var2 = var1.map(var5).collect(var6);
      this.librarySoundMissingByFolder.keySet().retainAll((Set)var2);
      this.pendingLibrarySoundChecks.retainAll((Set)var2);
   }

   private void cycleLanguage() {
      String var1;
      if ("en_us".equals(SoundifyConfig.get().getUiLanguage())) {
         var1 = "vi_vn";
      } else {
         var1 = "en_us";
      }

      SoundifyConfig.get().setUiLanguage(var1);
      ConfigStore.save();
      ConfigSoundOptions.reloadCategories();
      this.soundCatalog = ConfigSoundOptions.catalog();
      this.categorySearchQuery = this.selectedCategorySearchQuery();
      this.filteredEntryCache.clear();
      this.closeDropdown();
      this.rebuildWidgets();
   }

   private static String categoryFilterNewLabel() {
      String var0;
      if (ConfigI18n.vietnamese()) {
         var0 = ConfigI18n.ui("New sounds");
      } else {
         var0 = "NEW";
      }

      return var0;
   }

   private String categoryFilterLabel() {
      if (this.categoryFilterValues.size() != 1) {
         String var2;
         if (this.hasActiveCategoryFilter()) {
            var2 = categoryFilterButtonLabel() + " (" + this.categoryFilterValues.size() + ")";
         } else {
            var2 = categoryFilterButtonLabel();
         }

         return var2;
      } else {
         Object var3 = this.categoryFilterValues.iterator().next();
         if ("__edited__".equals((String)var3)) {
            return ConfigI18n.ui("EDIT");
         }

         if ("__new__".equals((String)var3)) {
            return categoryFilterNewLabel();
         }

         if ("__changed__".equals((String)var3)) {
            return categoryFilterChangedLabel();
         }

         if ("__unchanged__".equals((String)var3)) {
            return categoryFilterUnchangedLabel();
         }

         String var1 = SoundifyConfig.get().getCustomSoundFolder((String)var3);
         return !var1.isBlank() ? this.customSoundHeading(var1) : categoryFilterButtonLabel();
      }
   }

   private static byte[] omnayivskevxwmw() {
      return new byte[]{-5, -116, 119, 6, 100, 75, 107, 67, 81, 107};
   }

   private void buildCategoryTabWidgets(int var1, int var2) {
      int var46 = 148244683;
      var46 = 1712381197;
      ConfigSoundCategory var3 = this.selectedCategory();
      var46 = 1786681940;
      if (var3 == null) {
         var46 = 1875771219;
      } else {
         var46 = 1899909305;
         this.buildCategorySearchField(var1, var2);
         var46 = 343010696;
         this.buildCategoryFilterButton(var1, var2);
         var46 = 255736369;
         this.buildKillCategorySettingsWidgets(var3, var1, var2);
         var46 = 803010198;
         ConfigScreen.SoundRowLayout var4 = this.soundRowLayout(var1, var2);
         var46 = 1222272060;
         int var5 = this.categoryWidgetTop();
         var46 = 2122889678;
         int var6 = this.categoryWidgetBottom();
         var46 = 1155859471;
         int var7 = this.categoryGroupsStartY(var3) - this.rightScroll;
         var46 = 1128996246;
         var var8 = var3.groups().iterator();
         var46 = 668766436;

         label81:
         while (true) {
            boolean var17 = var8.hasNext();
            if (!var17) {
               var46 = 1249189596 ^ var46;
               return;
            }

            var46 = 109650184 ^ var46;
            Object var18 = var8.next();
            var46 = 1700271624 ^ var46;
            var var9 = this.filteredEntries((ConfigSoundGroup)var18);
            var46 = 34114259 ^ var46;
            boolean var19 = var9.isEmpty();
            if (!var19) {
               var46 = lonowmtvhwedorua(var46, 1910845876);
               var46 = 1913833080 ^ var46;
               int var10 = var7 + 28;
               var46 = 723778962 ^ var46;
               int var27 = var9.size();
               int var28 = var27 * 38;
               int var20 = 28 + var28;
               int var11 = var20 + 0;
               var46 = 852735839 ^ var46;
               boolean var21 = this.isOutsideRange(var7, var11, var5, var6);
               if (var21) {
                  var46 = 2121150409 ^ var46;
                  int var26 = var7 + var11;
                  var7 = var26;
                  var46 = 34127629 ^ var46;

                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var46)) {
                        case 224768490:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IOException());
                        case 247587248:
                           var46 ^= 129536022;
                           continue label81;
                        case 837707018:
                           break;
                        case 2111715805:
                           continue label81;
                     }
                  }
               } else {
                  var46 = lonowmtvhwedorua(var46, 235401198);
                  int var12 = this.firstVisibleRowIndex(var10, var5);
                  var46 = 1344277283 ^ var46;
                  int var36 = var9.size();
                  int var13 = this.visibleRowEndIndex(var10, var6, var36);
                  var46 = 348748339 ^ var46;
                  var46 = 1174517667 ^ var46;

                  while (var12 < var13) {
                     var46 = 1734136071 ^ var46;
                     Object var22 = var9.get(var12);
                     var46 = 1508492492 ^ var46;
                     int var29 = var12 * 38;
                     int var14 = var10 + var29;
                     var46 = 478856695 ^ var46;
                     boolean var23 = ((ConfigSoundEntry)var22).previewOnly();
                     if (var23) {
                        var46 = 1051053240 ^ var46;
                        var46 = 990608053 ^ var46;
                        int var32 = var4.dropdownX();
                        int var35 = var14 + 10;
                        var46 = 120646850 ^ var46;
                        int var40 = var4.dropdownWidth();
                        var46 = 338332514 ^ var46;
                        String var41 = ConfigI18n.ui(dslmadnmnt(mjtvdfnveefogxz(), ubfkmpemoqrorsp(), var46));
                        var46 = 2077516093 ^ var46;
                        int var42 = this.categoryWidgetTop();
                        int var43 = this.categoryWidgetBottom();
                        Runnable var44 = () -> CustomSoundReplacementActions.previewOrphanAsset(((ConfigSoundEntry)var22).sourcePath());
                        var46 = 992765563 ^ var46;
                        this.addVisibleButton(var32, var35, var40, 18, var41, var42, var43, var44);
                        var46 = 572442537 ^ var46;

                        label65:
                        while (true) {
                           switch (ewghpsnuxtikprom.intfxjihstfbuyra(var46)) {
                              case 102266387:
                                 var46 ^= 1005659687;
                              case 815910581:
                                 break label65;
                              case 1302450635:
                                 break;
                              case 1444485212:
                              default:
                                 throw com.soundify.internal.Failures.propagate(new IOException());
                           }
                        }
                     } else {
                        label75:
                        while (true) {
                           switch (ewghpsnuxtikprom.intfxjihstfbuyra(var46)) {
                              case 242736842:
                                 var46 ^= 1741278054;
                              case 949838186:
                                 break label75;
                              case 1286488506:
                                 break;
                              case 1990105401:
                              default:
                                 throw com.soundify.internal.Failures.propagate(new IOException());
                           }
                        }

                        var46 = 170674815 ^ var46;
                        int var30 = var4.sliderX();
                        int var33 = var14 + 9;
                        int var37 = var4.sliderWidth();
                        var46 = 312654735 ^ var46;
                        this.addVisibleVolumeSlider(var30, var33, var37, 20, (ConfigSoundEntry)var22);
                        var46 = 983173335 ^ var46;
                        var46 = 860711927 ^ var46;
                        int var31 = var4.pitchSliderX();
                        int var34 = var14 + 9;
                        int var38 = var4.pitchSliderWidth();
                        var46 = 1051417731 ^ var46;
                        this.addVisiblePitchSlider(var31, var34, var38, 20, (ConfigSoundEntry)var22);
                        var46 = 1980013079 ^ var46;
                        int var15 = var4.dropdownX();
                        var46 = 1364560126 ^ var46;
                        int var16 = var14 + 10;
                        var46 = 1449446030 ^ var46;
                        int var39 = var4.dropdownWidth();
                        this.addVisibleReplacementDropdownButton(var15, var16, var39, 18, (ConfigSoundEntry)var22);
                        var46 = 1991109175 ^ var46;
                     }

                     var12++;
                     var46 = lonowmtvhwedorua(var46, 1838999385);
                  }

                  label55:
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var46)) {
                        case 69642169:
                           break;
                        case 214747090:
                           var46 ^= 52633152;
                        case 656465587:
                           break label55;
                        case 1103237462:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IOException());
                     }
                  }

                  int var25 = var7 + var11;
                  var7 = var25;
                  var46 = 1801047155 ^ var46;
                  var46 = lonowmtvhwedorua(var46, 525073340);
               }
            } else {
               var46 = 1444062491 ^ var46;
               var46 = lonowmtvhwedorua(var46, 936057032);
            }
         }
      }
   }

   private int categoryListStartY() {
      return this.categoryAttributeHeaderTopY() + 20;
   }

   private void resetScroll() {
      this.rightScroll = 0;
      this.targetRightScroll = 0;
      this.animatedRightScroll = 0.0;
   }

   private int contentStartY() {
      return 48;
   }

   private void toggleCustomSoundImportDropdown(int var1, int var2, int var3) {
      this.toggleImportSourceDropdown("__custom_sound_import__", var1, var2, var3, () -> {
         String var1x = this.previewSoundId();
         Consumer<Path> var2x = var1xx -> CustomSoundReplacementActions.addCustomSound(var1xx, this::rebuildLibraryWidgets);
         CustomSoundReplacementActions.chooseFolder(var1x, var2x);
      }, () -> {
         String var1x = this.previewSoundId();
         Consumer<Path> var2x = var1xx -> CustomSoundReplacementActions.addCustomSound(var1xx, this::rebuildLibraryWidgets);
         CustomSoundReplacementActions.chooseSoundFile(var1x, var2x);
      });
   }

   private static byte[] dknlnorbrqeokse() {
      return new byte[]{-2, -118, 117, 41, 104, 72, 109, 82, 95, 116, 117, 26, 74, 5, 61, 50, 33, 44, 0, 26, 117, 63, 104, 83, 109, 69};
   }

   private int rightContentHeight() {
      if (!this.resourcesUnlocked()) {
         return this.settingsContentHeight();
      }

      if (this.showingReplaceTab) {
         return 34 + Math.max(1, ConfigStore.settings().customSoundFolders().size()) * 74 + 20;
      }

      if (this.showingProfilesTab) {
         return 34 + Math.max(1, ConfigProfileActions.list().size()) * 44 + 20;
      }

      if (this.showingSettingsTab) {
         return this.settingsContentHeight();
      }

      ConfigSoundCategory var16 = this.selectedCategory();
      if (var16 == null) {
         return 80;
      }

      int var1 = 0;
      int var2 = 0;
      var var3 = var16.groups().iterator();

      while (true) {
         boolean var5 = var3.hasNext();
         if (!var5) {
            int var17 = this.killCategorySettingsHeight(var16);
            int var10;
            if (var2 == 0) {
               var10 = var17 + 80;
            } else {
               var10 = var17 + var1 + 20;
            }

            return var10;
         }

         Object var6 = var3.next();
         var var4 = this.filteredEntries((ConfigSoundGroup)var6);
         boolean var7 = var4.isEmpty();
         if (!var7) {
            int var14 = var4.size();
            int var15 = var14 * 38;
            int var11 = 28 + var15;
            int var12 = var11 + 0;
            int var8 = var1 + var12;
            var1 = var8;
            int var13 = var4.size();
            int var9 = var2 + var13;
            var2 = var9;
         }
      }
   }

   private void drawProfilesTab(GuiGraphicsExtractor var1, int var2, int var3) {
      int var4 = this.contentStartY() - this.rightScroll;
      ConfigUi.scissor(var1, var2 + 1, this.scrollTop(), var3 - 2, this.scrollBottom() - this.scrollTop(), () -> {
         int var27 = 1116375950;
         var27 = 1372060464;
         var var5 = ConfigProfileActions.list();
         var27 = 2127281072;
         int var6 = var4 + 34;
         var27 = 232489283;
         if (var5.isEmpty()) {
            var27 = 516515320;
            var1.text(this.font, ConfigI18n.ui("No profiles saved."), var2 + 16, var6 + 12, -3092014);
            var27 = 625502061;
         } else {
            var27 = 437140351;
            int var7 = 0;
            var27 = 19050634;

            while (true) {
               int var14 = var5.size();
               if (var7 >= var14) {
                  var27 = lonowmtvhwedorua(var27, 295679916);
                  return;
               }

               var27 = 1264726205 ^ var27;
               int var15 = var7 * 44;
               int var8 = var6 + var15;
               var27 = 80833720 ^ var27;
               boolean var11 = this.isVisible(var8, 44);
               if (!var11) {
                  var27 = 603247191 ^ var27;
                  var27 = lonowmtvhwedorua(var27, 1757299805);
               } else {
                  label25:
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var27)) {
                        case 138081476:
                           var27 ^= 821429411;
                           break label25;
                        case 931173511:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                        case 1220839822:
                           break label25;
                        case 1488652161:
                     }
                  }

                  Object var12 = var5.get(var7);
                  var27 = 940450355 ^ var27;
                  SoundifyConfig var16 = SoundifyConfig.get();
                  String var17 = var16.getActiveProfileName();
                  boolean var9 = ((String)var12).equals(var17);
                  var27 = 866200775 ^ var27;
                  int var18 = var2 + 1;
                  int var21 = var3 - 2;
                  ConfigUi.card(var1, var18, var8, var21, 44, var9);
                  var27 = 1098082944 ^ var27;
                  Font var13 = this.font;
                  int var22 = var3 - 210;
                  int var20 = Math.max(1, var22);
                  String var10 = ConfigUi.fitText(var13, (String)var12, var20);
                  var27 = 2004149765 ^ var27;
                  Font var19 = this.font;
                  int var23 = var2 + 24;
                  int var24 = var8 + 15;
                  var1.text(var19, var10, var23, var24, -1);
                  var27 = 1175720152 ^ var27;
               }

               var7++;
               var27 = lonowmtvhwedorua(var27, 83479055);
            }
         }
      });
      this.drawScrollbar(var1);
   }

   private static boolean containsIgnoreCase(String var0, String var1) {
      byte var2;
      if (var0 != null && var0.toLowerCase(Locale.ROOT).contains(var1)) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      return (var2 != 0);
   }

   private void toggleReplacementDropdown(ConfigSoundEntry var1, int var2, int var3, int var4) {
      String var12 = this.activeDropdownSoundId;
      if (var1.id().equals(var12)) {
         this.closeDropdown();
         this.rebuildWidgets();
      } else {
         ArrayList var5 = new ArrayList();
         DropdownModal.Choice var13 = new DropdownModal.Choice("__import__", ConfigI18n.ui("+ Import"));
         var5.add(var13);
         DropdownModal.Choice var14 = new DropdownModal.Choice("", ConfigI18n.ui("Default"));
         var5.add(var14);
         var var6 = ConfigStore.settings().customSoundFolders().entrySet().iterator();

         while (true) {
            boolean var9 = var6.hasNext();
            if (!var9) {
               DropdownModal var15 = new DropdownModal(ReplacementSettings.soundIds(var1.id()), var5, var5x -> {
                  if ("__import__".equals(var5x.value())) {
                     this.toggleReplacementImportDropdown(var1.id(), var2, var3, var4);
                  } else {
                     if ("".equals(var5x.value())) {
                        this.activeDropdown.toggleSelection(var5x.value());
                        var var10x = this.activeDropdown.selectedValues().stream();
                        Predicate<String> var14x = var0 -> {
                           byte var1xx;
                           if (!"".equals(var0)) {
                              var1xx = 1;
                           } else {
                              var1xx = 0;
                           }

                           return (var1xx != 0);
                        };
                        var var11 = var10x.filter(var14x).toList();
                        DropdownModal var15x = this.activeDropdown;
                        var11.forEach(var15x::toggleSelection);
                     } else {
                        if (this.activeDropdown.isSelected("")) {
                           this.activeDropdown.toggleSelection("");
                        }

                        this.activeDropdown.toggleSelection(var5x.value());
                     }

                     var var7 = this.activeDropdown.selectedValues().stream();
                     Predicate var12x = var0 -> {
                        byte var1xx;
                        if (!"".equals(var0)) {
                           var1xx = 1;
                        } else {
                           var1xx = 0;
                        }

                        return (var1xx != 0);
                     };
                     var var8 = var7.filter(var12x);
                     Predicate var13x = var0 -> {
                        byte var1xx;
                        if (!"__import__".equals(var0)) {
                           var1xx = 1;
                        } else {
                           var1xx = 0;
                        }

                        return (var1xx != 0);
                     };
                     var var6x = var8.filter(var13x).toList();
                     ReplacementSettings.setSoundIds(var1.id(), var6x);
                     CustomSoundReplacementActions.stopActivePreview();
                     CustomSoundReplacements.clearPreviewReplacement(var1.id());
                     this.pinnedFilteredSoundIds.add(var1.id());
                     this.rebuildWidgets();
                  }
               });
               this.activeDropdown = var15;
               this.activeDropdownSoundId = var1.id();
               this.activeDropdownMultiSelect = true;
               this.activeDropdownX = var2;
               this.activeDropdownY = var3;
               this.activeDropdownWidth = var4;
               this.activeDropdownButtonHeight = 18;
               this.setDropdownScroll(0);
               this.rebuildWidgets();
               return;
            }

            Object var10 = var6.next();
            Object var17 = ((Entry)var10).getKey();
            Object var19 = ((Entry)var10).getValue();
            String var18 = this.customSoundHeading((String)var19);
            DropdownModal.Choice var16 = new DropdownModal.Choice((String)var17, var18);
            var5.add(var16);
         }
      }
   }

   private boolean isCardRowHovered(int var1, int var2, int var3, int var4) {
      byte var5;
      if (this.lastMouseY >= this.scrollTop()
         && this.lastMouseY < this.scrollBottom()
         && !this.isDropdownHovered(this.lastMouseX, this.lastMouseY)
         && ConfigUi.contains(this.lastMouseX, this.lastMouseY, var1 + 1, var2, var3 - 2, var4)) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      return (var5 != 0);
   }

   private boolean selectDropdownChoice(double var1, double var3) {
      if (this.activeDropdown == null) {
         return false;
      }

      int var5 = this.dropdownLayout().choiceIndexAt(var1, var3);
      if (var5 < 0) {
         return false;
      }

      DropdownModal var6 = this.activeDropdown;
      Object var7 = this.activeDropdown.choices().get(var5);
      if (!this.activeDropdownMultiSelect) {
         this.closeDropdown();
      }

      SoundPlayback.playUi(SoundEvents.UI_BUTTON_CLICK.value(), 1.0F, 0.25F);
      var6.select((DropdownModal.Choice)var7);
      return true;
   }

   ConfigScreen(Screen var1) {
      super(Component.literal("Soundify Config"));
      ConfigSoundReload var2 = new ConfigSoundReload(SoundifyConfig.get());
      this.soundReload = var2;
      this.scrollbarDrag = ConfigScreen.ScrollbarDrag.NONE;
      ArrayList var3 = new ArrayList();
      this.sidebarButtons = var3;
      this.librarySoundEntries = List.of();
      this.librarySoundEntriesDirty = true;
      HashMap var4 = new HashMap();
      this.librarySoundMissingByFolder = var4;
      HashSet var5 = new HashSet();
      this.pendingLibrarySoundChecks = var5;
      this.dropFeedbackKind = "";
      this.dropFeedbackId = "";
      this.dropFeedbackLabel = "";
      HashMap var6 = new HashMap();
      this.settingsToggleButtons = var6;
      String[] var15 = new String[]{"Killstreak Timeout"};
      ConfigExpandableCard var7 = new ConfigExpandableCard("Killstreak Sounds", var15);
      this.killstreakSection = var7;
      String[] var16 = new String[]{"Underwater Lowpass", "Underwater Bass Reverb", "Underwater Pitch", "Reverb settings"};
      ConfigExpandableCard var8 = new ConfigExpandableCard("Underwater Audio", var16);
      this.underwaterSection = var8;
      String[] var17 = new String[]{"Reverb Level", "Reverb settings"};
      ConfigExpandableCard var9 = new ConfigExpandableCard("Wide Reverb", var17);
      this.reverbSection = var9;
      String[] var18 = new String[]{"Soundify GUI Scale"};
      ConfigExpandableCard var10 = new ConfigExpandableCard("Follow Vanilla GUI Scale", var18);
      this.guiScaleSection = var10;
      this.soundCatalog = ConfigSoundOptions.catalog();
      this.activeDropdownSoundId = "";
      this.categorySearchQuery = "";
      ConfigCategorySearch var11 = new ConfigCategorySearch();
      this.categorySearches = var11;
      HashSet var12 = new HashSet();
      this.categoryFilterValues = var12;
      HashSet var13 = new HashSet();
      this.pinnedFilteredSoundIds = var13;
      HashMap var14 = new HashMap();
      this.filteredEntryCache = var14;
      this.cachedFilterQuery = "";
      this.cachedFilterValue = "";
      this.parent = var1;
   }

   private boolean configVisible() {
      return true;
   }

   private void drawSoundCard(
      GuiGraphicsExtractor var1, int var2, int var3, int var4, ConfigScreen.SoundRowLayout var5, ConfigSoundEntry var6, int var7, int var8
   ) {
      byte var16;
      if (!SoundifyConfig.get().getReplacementCustomSoundId(var6.id()).isBlank()) {
         var16 = 1;
      } else {
         var16 = 0;
      }

      boolean var9 = this.isDropFeedback("sound_row", var6.id());
      if (var9) {
         this.drawConfigCard(var1, var2 + 1, var4, var3 - 2, 38, false, true);
      } else if (var16 != 0) {
         ConfigUi.changedCard(var1, var2 + 1, var4, var3 - 2, 38, true);
      } else {
         this.drawConfigCard(var1, var2 + 1, var4, var3 - 2, 38, false, false);
      }

      int var10 = var2 + 12 + 10;
      int var11 = Math.max(1, var5.sliderX() - 10 - var10);
      ConfigSoundEntry.ChangeKind var12 = var6.changeKind();
      ConfigBadge var13 = badgeFor(var12);
      Component var14 = badgeLabelFor(var12);
      int var17;
      if (var13 == null) {
         var17 = 0;
      } else {
         var17 = var13.width(this.font, var14);
      }

      byte var20;
      if (var13 != null && var11 >= var17 + 6) {
         var20 = 1;
      } else {
         var20 = 0;
      }

      Font var18 = this.font;
      String var21;
      if (var9) {
         var21 = this.dropFeedbackLabel;
      } else {
         var21 = var6.label();
      }

      int var22;
      if (var20 != 0) {
         var22 = var11 - var17 - 6;
      } else {
         var22 = var11;
      }

      String var15 = ConfigUi.fitText(var18, var21, var22);
      byte var19;
      if (!this.isDropdownHovered(var7, var8) && ConfigUi.contains(var7, var8, var2 + 1, var4, var3 - 2, 38)) {
         var19 = 1;
      } else {
         var19 = 0;
      }

      var1.text(this.font, var15, var10, var4 + 15, ConfigUi.cardTextColor((var19 != 0)));
      if (var20 != 0) {
         Font var23 = this.font;
         var13.draw(var1, this.font, var14, var10 + this.font.width(var15) + 6, var4 + (38 - var13.height(var23)) / 2);
      }
   }

   private int headerLanguageButtonWidth() {
      return Math.max(24, this.font.width(ConfigI18n.languageLabel()) + 16);
   }

   private static byte[] cmijtplilcuxvbx() {
      return new byte[]{-1, -113, 127, 10, 101, 89, 108, 68, 95, 117};
   }

   private void drawHeaderText(GuiGraphicsExtractor var1, String var2, int var3, int var4, int var5) {
      String var6 = ConfigUi.fitText(this.font, var2, Math.max(1, var5));
      var1.text(this.font, var6, var3 + Math.max(0, var5 - this.font.width(var6)) / 2, var4, -3092014);
   }

   private int scrollTop() {
      int var1;
      if (this.showingCategoryTab()) {
         var1 = this.categoryListStartY();
      } else {
         var1 = this.contentStartY();
      }

      return var1;
   }

   private boolean isInsideSidebar(double var1, double var3) {
      int var5 = this.contentX();
      int var6 = this.sidebarTop();
      return ConfigUi.contains(var1, var3, var5, var6, this.sidebarWidth() + 3 + 6, this.sidebarBottom() - this.sidebarTop());
   }

   private int contentWidth() {
      return Math.min(900, this.width - 20 - 9);
   }

   private boolean handleExpandableCardClick(double var1, double var3) {
      if (var3 >= this.scrollTop() && var3 < this.scrollBottom()) {
         var var5 = this.children().stream();
         var var6 = var5.filter(AbstractWidget.class::isInstance);
         var var7 = var6.map(AbstractWidget.class::cast);
         Predicate<AbstractWidget> var10 = var4 -> {
            if (var4.visible) {
               int var6x = var4.getX();
               int var7x = var4.getY();
               int var8x = var4.getWidth();
               int var9x = var4.getHeight();
               if (ConfigUi.contains(var1, var3, var6x, var7x, var8x, var9x)) {
                  return true;
               }
            }

            return false;
         };
         if (var7.anyMatch(var10)) {
            return false;
         }
      }

      if (this.showingSettingsTab) {
         byte var9;
         if (!this.guiScaleSection.toggleAt(var1, var3) && !this.underwaterSection.toggleAt(var1, var3) && !this.reverbSection.toggleAt(var1, var3)) {
            var9 = 0;
         } else {
            var9 = 1;
         }

         return (var9 != 0);
      } else {
         byte var8;
         if (this.showingCategoryTab() && this.isKillCategory(this.selectedCategory()) && this.killstreakSection.toggleAt(var1, var3)) {
            var8 = 1;
         } else {
            var8 = 0;
         }

         return (var8 != 0);
      }
   }

   private void restoreNavigation() {
      if (!this.navigationRestored) {
         this.navigationRestored = true;
         ConfigNavigationState var1 = NAVIGATION.snapshot();
         if (var1 != null) {
            this.showingReplaceTab = var1.libraryTab();
            this.showingProfilesTab = var1.profilesTab();
            this.showingSettingsTab = var1.settingsTab();
            this.selectedCategoryIndex = var1.categoryIndex();
            this.rightScroll = var1.rightScroll();
            this.targetRightScroll = this.rightScroll;
            this.animatedRightScroll = this.rightScroll;
            this.sidebarScroll = var1.sidebarScroll();
            this.targetSidebarScroll = this.sidebarScroll;
            this.animatedSidebarScroll = this.sidebarScroll;
            this.categorySearchQuery = var1.searchQuery();
            this.categoryFilterValues.clear();
            this.categoryFilterValues.addAll(var1.filters());
            var var2 = var1.categoryQueries().entrySet().iterator();

            while (true) {
               boolean var4 = var2.hasNext();
               if (!var4) {
                  return;
               }

               Object var5 = var2.next();
               ConfigCategorySearch var6 = this.categorySearches;
               Object var7 = ((Entry)var5).getKey();
               Object var8 = ((Entry)var5).getValue();
               var6.setQuery((String)var7, (String)var8);
            }
         }
      }
   }

   private double animateScroll(double var1, int var3, double var4) {
      double var6 = var3 - var1;
      double var8;
      if (Math.abs(var6) < 0.1) {
         var8 = var3;
      } else {
         var8 = var1 + var6 * var4;
      }

      return var8;
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      this.lastMouseX = (int)Math.round(var1);
      this.lastMouseY = (int)Math.round(var3);
      super.mouseMoved(var1, var3);
   }

   private int dropdownScrollbarY() {
      return this.dropdownLayout().scrollbarY();
   }

   private int libraryHeadingColor(boolean var1, boolean var2, boolean var3) {
      if (var3) {
         return -43691;
      }

      byte var4;
      if (var1 && !var2) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      return ConfigUi.cardTextColor((var4 != 0));
   }

   private static int lonowmtvhwedorua(int var0, int var1) {
      return var0 ^ var1;
   }

   private void buildKillCategorySettingsWidgets(ConfigSoundCategory var1, int var2, int var3) {
      if (this.isKillCategory(var1)) {
         int var4 = this.categoryListStartY() - this.rightScroll;
         ConfigScreen.SoundRowLayout var5 = this.soundRowLayout(var2, var3);
         ConfigExpandableCard var6 = this.killstreakSection;
         boolean var7 = SoundifyConfig.get().killstreakEnabled();
         Runnable var8 = () -> {
            SoundifyConfig var1x = SoundifyConfig.get();
            byte var2x;
            if (!var1x.killstreakEnabled()) {
               var2x = 1;
            } else {
               var2x = 0;
            }

            var1x.setKillstreakEnabled((var2x != 0));
            ConfigStore.save();
            this.rebuildWidgets();
         };
         this.addVisibleExpandableSettingsButton(var5, var4, var6, var7, var8);
         if (this.killstreakSection.isExpanded()) {
            this.addVisibleKillstreakTimeoutSlider(var5.dropdownX(), var4 + 44 + 12, var5.dropdownWidth(), 20);
         }
      }
   }

   private void drawSoundAttributeHeader(GuiGraphicsExtractor var1, int var2, int var3) {
      int var4 = this.categoryAttributeHeaderTopY();
      ConfigUi.SECTION_HEADER_TEMPLATE.drawColumns(var1, var2 + 1, var4, var3 - 2, 20);
      ConfigScreen.SoundRowLayout var5 = this.soundRowLayout(var2, var3);
      int var6 = var2 + 12 + 10;
      int var7 = Math.max(1, var5.sliderX() - 10 - var6);
      this.drawHeaderText(var1, ConfigI18n.ui("Sound Name"), var6, var4 + 6, var7);
      ConfigSoundCategory var8 = this.selectedCategory();
      if (var8 != null && var8.isUnlinked()) {
         String var9 = ConfigI18n.ui("Preview");
         int var10 = var5.dropdownX();
         this.drawHeaderText(var1, var9, var10, var4 + 6, var5.dropdownWidth());
      } else {
         this.drawHeaderText(var1, ConfigI18n.ui("Volume"), var5.sliderX(), var4 + 6, var5.sliderWidth());
         this.drawHeaderText(var1, ConfigI18n.ui("Pitch"), var5.pitchSliderX(), var4 + 6, var5.pitchSliderWidth());
         this.drawHeaderText(var1, ConfigI18n.ui("Playback"), var5.dropdownX(), var4 + 6, var5.dropdownWidth());
      }
   }

   private boolean previewCardAt(double var1, double var3) {
      if (this.resourcesUnlocked() && !this.showingProfilesTab && !this.showingSettingsTab && !(var3 < this.scrollTop()) && !(var3 >= this.scrollBottom())) {
         byte var5;
         if (!this.showingReplaceTab && this.previewCategorySoundCard(var1, var3)) {
            var5 = 1;
         } else {
            var5 = 0;
         }

         return (var5 != 0);
      } else {
         return false;
      }
   }

   private void drawScrollbar(GuiGraphicsExtractor var1) {
      int var2 = this.rightScrollbarX();
      int var3 = this.rightScrollbarY();
      int var4 = this.rightScrollbarHeight();
      int var5 = this.rightScrollbarThumbHeight();
      int var6 = this.maxRightScroll();
      int var7 = this.rightScroll;
      ConfigScrollbarRenderer.draw(var1, var2, var3, var4, var5, var6, var7);
   }

   private boolean matchesCategoryFilter(ConfigSoundEntry var1) {
      int var18 = 1877838180;
      var18 = 627918120;
      if (this.pinnedFilteredSoundIds.contains(var1.id())) {
         var18 = 170175539;
         return true;
      }

      var18 = 2108468699;
      if (!this.hasActiveCategoryFilter()) {
         var18 = 394771660;
         return true;
      }

      var18 = 620844493;
      String var2 = SoundifyConfig.get().getReplacementCustomSoundId(var1.id());
      var18 = 638888298;
      var var3 = this.categoryFilterValues.iterator();
      var18 = 1433643447;

      while (true) {
         boolean var4 = var3.hasNext();
         if (!var4) {
            var18 = lonowmtvhwedorua(var18, 1505886810);
            return false;
         }

         var18 = 1278032024 ^ var18;
         Object var5 = var3.next();
         var18 = 485265898 ^ var18;
         boolean var6 = dslmadnmnt(mkkznsygazkfhbc(), ubfkmpemoqrorsp(), var18).equals((String)var5);
         if (var6) {
            var18 = 1098740183 ^ var18;
            ConfigSoundEntry.ChangeKind var7 = var1.changeKind();
            ConfigSoundEntry.ChangeKind var15 = ConfigSoundEntry.ChangeKind.EDIT;
            if (var7 == var15) {
               var18 = lonowmtvhwedorua(var18, 947571407);
               return true;
            }

            var18 = 1851839421 ^ var18;
         } else {
            var18 = lonowmtvhwedorua(var18, 790471274);
         }

         var18 = 2014112325 ^ var18;
         boolean var8 = dslmadnmnt(spvnavgfqqdcxak(), ubfkmpemoqrorsp(), var18).equals((String)var5);
         if (var8) {
            var18 = 1424957837 ^ var18;
            boolean var9 = var1.isNew();
            if (var9) {
               var18 = 2063192762 ^ var18;
               return true;
            }

            var18 = 1663545490 ^ var18;
         } else {
            label71:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var18)) {
                  case 1839078:
                     var18 ^= 935891231;
                     break label71;
                  case 600245059:
                     break;
                  case 1246601513:
                     break label71;
                  case 1966881763:
                  default:
                     throw new RuntimeException();
               }
            }
         }

         var18 = 963337223 ^ var18;
         boolean var10 = dslmadnmnt(mbfrtocuyywjwqv(), ubfkmpemoqrorsp(), var18).equals((String)var5);
         if (var10) {
            var18 = 1183325730 ^ var18;
            boolean var11 = var2.isBlank();
            if (!var11) {
               var18 = lonowmtvhwedorua(var18, 1715281933);
               return true;
            }

            var18 = 1598410302 ^ var18;
         } else {
            var18 = lonowmtvhwedorua(var18, 432918556);
         }

         var18 = 355913502 ^ var18;
         boolean var12 = dslmadnmnt(aqmvtiotdqhhvid(), ubfkmpemoqrorsp(), var18).equals((String)var5);
         if (var12) {
            var18 = 939077096 ^ var18;
            boolean var13 = var2.isBlank();
            if (var13) {
               var18 = lonowmtvhwedorua(var18, 464981189);
               return true;
            }

            var18 = 1979649746 ^ var18;
         } else {
            var18 = 1107698490 ^ var18;
         }

         var18 = 1564406092 ^ var18;
         boolean var14 = ((String)var5).equals(var2);
         if (var14) {
            var18 = 863433563 ^ var18;
            return true;
         }

         var18 = 808650951 ^ var18;
         var18 = 713288182 ^ var18;
      }
   }

   private int maxSidebarScroll() {
      return Math.max(0, this.sidebarContentHeight() - this.sidebarViewportHeight());
   }

   private static byte[] qzhcbksugvuiwvc() {
      return new byte[]{-4, -116, 126, 30, 100, 76, 107, 78, 86, 100, 115, 23, 78, 8, 62, 14, 33, 37};
   }

   private void drawSettingsTab(GuiGraphicsExtractor var1, int var2, int var3) {
      SettingsLayout var5 = this.settingsLayout();
      int var4 = this.contentStartY() - this.rightScroll;
      ConfigUi.scissor(var1, var2 + 1, this.scrollTop(), var3 - 2, this.scrollBottom() - this.scrollTop(), () -> {
         this.drawSettingsRow(var1, var2, var4, var3, "Open Config Key");
         this.drawSettingsRow(var1, var2, var4 + 44, var3, "Show Suggestion");
         this.drawSettingsRow(var1, var2, var4 + 88, var3, "Crafting Sounds");
         this.drawSettingsRow(var1, var2, var4 + 132, var3, "Swing Sound Cooldown");
         this.drawSettingsSection(var1, var2, var4 + 176, var3, this.guiScaleSection);
         ConfigExpandableCard var6 = this.underwaterSection;
         this.drawSettingsSection(var1, var2, var4 + var5.underwaterRow(), var3, var6);
         ConfigExpandableCard var7 = this.reverbSection;
         this.drawSettingsSection(var1, var2, var4 + var5.wideReverbRow(), var3, var7);
      });
      this.drawScrollbar(var1);
   }

   private int sidebarScrollbarHeight() {
      return Math.max(0, this.sidebarBottom() - this.sidebarTop());
   }

   private int scrollViewportHeight() {
      return Math.max(1, Minecraft.getInstance().getWindow().getGuiScaledHeight() - 12 - this.scrollTop() - 1);
   }

   private String customSoundHeading(String var1) {
      if (var1 != null && !var1.isBlank()) {
         try {
            return CustomSoundReplacementActions.folderName(Path.of(var1));
         } catch (InvalidPathException var3) {
            return var1;
         }
      } else {
         return ConfigI18n.ui("Unknown folder");
      }
   }

   private ConfigScreen.SoundRowLayout soundRowLayout(int var1, int var2) {
      int var3 = var1 + var2 - 12;
      int var4 = Math.max(1, Math.max(1, var3 - (var1 + 12) - 20) - Math.max(1, this.font.width(ConfigI18n.ui("Sound Name")) + 4) - 10);
      int var5 = Math.min(112, Math.max(Math.min(64, Math.max(1, var4 / 3)), var4 * 28 / 100));
      int var6 = Math.max(1, var4 - var5 - 20);
      int var7 = Math.min(48, Math.max(1, var6 / 2));
      int var8 = Math.min(Math.min(112, 132), Math.max(var7, (var6 - 10) / 2));
      int var9 = var3 - 10 - var5;
      int var10 = var9 - 10 - var8;
      return new ConfigScreen.SoundRowLayout(var10 - 10 - var8, var8, var10, var8, var9, var5);
   }

   private boolean isKillCategory(ConfigSoundCategory var1) {
      byte var2;
      if (var1 != null && var1.hasKillstreakSettings()) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      return (var2 != 0);
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      if (this.awaitingOpenConfigKey) {
         int var2 = var1.key();
         if (var2 == 41) {
            this.awaitingOpenConfigKey = false;
            this.rebuildWidgets();
            return true;
         }

         if (var2 != 42 && var2 != 76) {
            SoundifyClient.setOpenConfigKey(InputConstants.getKey(var1));
         } else {
            SoundifyClient.setOpenConfigKey(InputConstants.UNKNOWN);
         }

         this.awaitingOpenConfigKey = false;
         this.rebuildWidgets();
         return true;
      } else {
         return this.handleCategorySearchKey(var1) ? true : super.keyPressed(var1);
      }
   }

   private void addVisiblePitchSlider(int var1, int var2, int var3, int var4, ConfigSoundEntry var5) {
      if (this.isCategoryControlVisible(var2, var4)) {
         SoundifyConfig.PitchRange var6 = PitchSettings.get(var5.id());
         PitchRangeSlider var8 = new PitchRangeSlider(
            var1, var2, var3, var4, var6.min, var6.max, this.scrollTop(), this.scrollBottom(), (var2x, var3x) -> this.setPitch(var5, var2x, var3x)
         );
         this.addRenderableWidget(var8);
      }
   }

   private String selectedCategorySearchQuery() {
      ConfigSoundCategory var1 = this.selectedCategory();
      String var2;
      if (var1 == null) {
         var2 = "";
      } else {
         var2 = this.categorySearches.queryFor(var1.id());
      }

      return var2;
   }

   private int maxDropdownScroll() {
      return this.activeDropdown == null ? 0 : Math.max(0, this.activeDropdown.choices().size() - this.dropdownVisibleRows()) * 22;
   }

   private void addSidebarButton(ConfigButton var1) {
      var1.setY(var1.getY() + 1);
      var var2 = this.sidebarButtons;
      ConfigScreen.SidebarButton var5 = new ConfigScreen.SidebarButton(var1, var1.getY() - this.sidebarTop() + this.sidebarScroll);
      var2.add(var5);
      this.addRenderableWidget(var1);
   }

   private static byte[] mkkznsygazkfhbc() {
      return new byte[]{-13, -119, 115, 16, 97, 97, 99, 68, 94, 101, 118, 26, 75, 18, 48, 11, 45, 54, 1, 41, 119, 19};
   }

   private static String categoryFilterChangedLabel() {
      String var0;
      if (ConfigI18n.vietnamese()) {
         var0 = "Đã thay đổi";
      } else {
         var0 = "Changed";
      }

      return var0;
   }

   @Override
   public void onClose() {
      this.rememberNavigation();
      this.closeDropdown();
      CustomSoundReplacementActions.stopActivePreview();
      ConfigStore.save();
      if (this.minecraft != null) {
         this.minecraft.gui.setScreen(this.parent);
      }

      this.soundReload.applyOnClose(SoundifyConfig.get(), CustomSoundReplacements::reloadResources);
   }

   private void toggleReplacementImportDropdown(String var1, int var2, int var3, int var4) {
      this.toggleImportSourceDropdown(
         "__replacement_import__:" + var1,
         var2,
         var3,
         var4,
         () -> CustomSoundReplacementActions.chooseFolder(
            var1, var2x -> CustomSoundReplacementActions.importCustomSoundReplacement(var1, var2x, () -> this.rebuildWidgets())
         ),
         () -> CustomSoundReplacementActions.chooseSoundFile(
            var1, var2x -> CustomSoundReplacementActions.importCustomSoundReplacement(var1, var2x, () -> this.rebuildWidgets())
         )
      );
   }

   private void drawCategoryTab(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6) {
      ConfigSoundCategory var7 = this.selectedCategory();
      if (var7 == null) {
         var1.text(this.font, ConfigI18n.ui("No sound categories found."), var2 + 16, var3 + 16, -1);
      } else {
         int var8 = this.filteredEntryCount(var7);
         this.drawSoundAttributeHeader(var1, var2, var4);
         ConfigScreen.SoundRowLayout var9 = this.soundRowLayout(var2, var4);
         int var10 = this.categoryListStartY();
         int var11 = this.scrollBottom();
         int var13 = this.categoryListStartY();
         int var14 = this.scrollBottom();
         int var15 = this.categoryListStartY();
         Runnable var16 = () -> {
            int var38 = 1477962106;
            var38 = 262844631;
            this.drawKillCategorySettings(var1, var2, var4, var7);
            var38 = 1087997662;
            int var10x = this.categoryGroupsStartY(var7) - this.rightScroll;
            var38 = 1859197394;
            var var11x = var7.groups().iterator();
            var38 = 1747125242;

            while (true) {
               boolean var18 = var11x.hasNext();
               int var14x;
               if (var18) {
                  var38 = 1910400471 ^ var38;
                  Object var19 = var11x.next();
                  var38 = 471035286 ^ var38;
                  var var12x = this.filteredEntries((ConfigSoundGroup)var19);
                  var38 = 6358929 ^ var38;
                  boolean var20 = var12x.isEmpty();
                  if (var20) {
                     var38 = 236638136 ^ var38;
                     var38 = 1672921192 ^ var38;
                     continue;
                  }

                  var38 = lonowmtvhwedorua(var38, 1399668556);
                  var38 = 2077579730 ^ var38;
                  int var13x = var10x + 28;
                  var38 = 532844881 ^ var38;
                  int var27 = var12x.size();
                  int var28 = var27 * 38;
                  int var21 = 28 + var28;
                  var14x = var21 + 0;
                  var38 = 1308346622 ^ var38;
                  boolean var22 = this.isOutsideRange(var10x, var14x, var10, var11);
                  if (var22) {
                     var38 = 418148933 ^ var38;
                     int var23 = var10x + var14x;
                     var10x = var23;
                     var38 = 908065859 ^ var38;
                     var38 = 970899175 ^ var38;
                     continue;
                  }

                  label63:
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var38)) {
                        case 103545866:
                           var38 ^= 982028386;
                           break label63;
                        case 142117242:
                           break;
                        case 1205224060:
                           break label63;
                        case 1357655904:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                     }
                  }

                  boolean var24 = this.isVisible(var10x, 28);
                  if (var24) {
                     var38 = 781902864 ^ var38;
                     ConfigGroupTemplate var25 = ConfigUi.GROUP_TEMPLATE;
                     Font var30 = this.font;
                     int var31 = var2 + 1;
                     int var33 = var4 - 2;
                     var38 = 1477111081 ^ var38;
                     String var35 = ((ConfigSoundGroup)var19).name();
                     var38 = 1790821467 ^ var38;
                     var25.draw(var1, var30, var31, var10x, var33, 28, var35);
                     var38 = 1655317938 ^ var38;
                  } else {
                     var38 = lonowmtvhwedorua(var38, 2122836176);
                  }

                  int var15x = this.firstVisibleRowIndex(var13x, var10);
                  var38 = 209832802 ^ var38;
                  int var32 = var12x.size();
                  int var16x = this.visibleRowEndIndex(var13x, var11, var32);
                  var38 = 800752837 ^ var38;
                  var38 = 140404663 ^ var38;

                  label56:
                  while (var15x < var16x) {
                     var38 = 730222450 ^ var38;
                     int var29 = var15x * 38;
                     int var17 = var13x + var29;
                     var38 = 984433806 ^ var38;
                     Object var34 = var12x.get(var15x);
                     this.drawSoundCard(var1, var2, var4, var17, var9, (ConfigSoundEntry)var34, var5, var6);
                     var38 = 872997827 ^ var38;
                     var15x++;

                     while (true) {
                        switch (ewghpsnuxtikprom.intfxjihstfbuyra(var38)) {
                           case 121285396:
                              var38 ^= 623110207;
                              continue label56;
                           case 304354191:
                           default:
                              throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                           case 1072036819:
                              break;
                           case 2128662687:
                              continue label56;
                        }
                     }
                  }

                  label42:
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var38)) {
                        case 264409426:
                           var38 ^= 527580577;
                        case 996590178:
                           break label42;
                        case 1246564705:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                        case 1694432632:
                     }
                  }
               } else {
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var38)) {
                        case 163823511:
                           var38 = 2046040514 ^ var38;
                           return;
                        case 897239672:
                           break;
                        case 1172101633:
                           return;
                        case 1829191912:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                     }
                  }
               }

               int var26 = var10x + var14x;
               var10x = var26;
               var38 = 763009084 ^ var38;
               var38 = lonowmtvhwedorua(var38, 1246741982);
            }
         };
         ConfigUi.scissor(var1, var2 + 1, var13, var4 - 2, var14 - var15, var16);
         if (var8 == 0) {
            String var12;
            if (this.categorySearchQuery.isBlank() && !this.hasActiveCategoryFilter()) {
               var12 = ConfigI18n.ui("No sounds available.");
            } else {
               var12 = ConfigI18n.ui("No matching sounds.");
            }

            var1.text(this.font, var12, var2 + 16, this.categoryGroupsStartY(var7) - this.rightScroll + 12, -3092014);
         }

         this.drawScrollbar(var1);
      }
   }

   private static byte[] lanejsancoepslb() {
      return new byte[]{-2, -113, 119, 25, 104, 88, 106, 76, 87, 111, 112, 1, 75, 13};
   }

   private void buildCategoryFilterButton(int var1, int var2) {
      boolean var5 = "__category_filter__".equals(this.activeDropdownSoundId);
      BooleanSupplier var6 = () -> {
         byte var1x;
         if (this.activeDropdown != null && this.isInsideDropdown(this.lastMouseX, this.lastMouseY)) {
            var1x = 1;
         } else {
            var1x = 0;
         }

         return (var1x != 0);
      };
      Runnable var7 = () -> this.toggleCategoryFilterDropdown(var1, var2);
      ConfigDropdownButton var3 = new ConfigDropdownButton(
         this.categoryFilterX(var1, var2), categoryFilterButtonY(), this.categoryFilterWidth(var2), 18, this.categoryFilterLabel(), var5, 12, 46, var6, var7
      );
      this.addRenderableWidget(var3);
   }

   private void buildProfilesTabWidgets(int var1, int var2) {
      int var3 = this.contentStartY() - this.rightScroll;
      this.addVisibleButton(var1 + 16, var3, 68, 20, ConfigI18n.ui("Save"), () -> ConfigProfileActions.export(() -> this.rebuildWidgets()));
      this.addVisibleButton(var1 + 92, var3, 72, 20, ConfigI18n.ui("Import"), () -> ConfigProfileActions.importProfile(() -> this.rebuildWidgets()));
      var var4 = ConfigProfileActions.list();
      int var5 = var3 + 34;
      int var6 = 0;

      while (true) {
         int var9 = var4.size();
         if (var6 >= var9) {
            return;
         }

         Object var8 = var4.get(var6);
         int var10 = var6 * 44;
         int var7 = var5 + var10;
         int var11 = var1 + var2;
         int var12 = var11 - 164;
         int var15 = var7 + 10;
         String var17 = ConfigI18n.ui("Load");
         Runnable var19 = () -> {
            if (ConfigProfileActions.load((String)var8)) {
               this.rebuildWidgets();
            }
         };
         this.addVisibleButton(var12, var15, 68, 20, var17, var19);
         int var13 = var1 + var2;
         int var14 = var13 - 88;
         int var16 = var7 + 10;
         String var18 = ConfigI18n.ui("Delete");
         Runnable var20 = () -> {
            if (ConfigProfileActions.delete((String)var8)) {
               this.rebuildWidgets();
            }
         };
         this.addVisibleButton(var14, var16, 72, 20, var18, var20);
         var6++;
      }
   }

   private void buildReplaceTabWidgets(int var1, int var2) {
      int var53 = 1490761140;
      var53 = 838236182;
      if (this.librarySoundEntriesDirty) {
         var53 = 277186420;
         this.refreshLibrarySoundEntries();
         var53 = 1046425851;
         this.librarySoundEntriesDirty = false;
         var53 = 298776086;
      } else {
         var53 = 298776086;
      }

      int var3 = this.contentStartY();
      var53 = 1643316781;
      this.addVisibleButton(
         var1 + 16,
         var3 - this.rightScroll,
         88,
         20,
         ConfigI18n.ui("Import"),
         () -> this.toggleCustomSoundImportDropdown(var1 + 16, var3 - this.rightScroll, 88)
      );
      var53 = 1164413028;
      int var4 = var3 + 34;
      var53 = 800465154;
      var var5 = this.librarySoundEntries;
      var53 = 894108942;
      int var31 = this.rightScroll;
      var53 = 1585786631;
      int var38 = this.scrollTop();
      int var40 = this.librarySoundEntries.size();
      var53 = 1411291926;
      int var6 = ConfigVirtualList.firstVisibleIndex(var4, 74, var31, var38, var40);
      var53 = 626190153;
      int var32 = this.rightScroll;
      var53 = 2044149821;
      int var39 = this.scrollBottom();
      int var41 = var5.size();
      var53 = 629564453;
      int var7 = ConfigVirtualList.visibleEndIndex(var4, 74, var32, var39, var41);
      var53 = 1781421741;
      var53 = 1687344202;

      while (var6 < var7) {
         var53 = 890696043 ^ var53;
         Object var14 = var5.get(var6);
         var53 = 1699816045 ^ var53;
         Object var15 = ((Entry)var14).getKey();
         var53 = 886756220 ^ var53;
         int var23 = var6 * 74;
         int var16 = var4 + var23;
         int var24 = this.rightScroll;
         int var8 = var16 - var24;
         var53 = 1372188109 ^ var53;
         var53 = 698779924 ^ var53;
         int var9 = var8 + 74;
         var53 = 1058731586 ^ var53;
         int var17 = this.scrollTop();
         int var10 = Math.max(var17, var8);
         var53 = 832504970 ^ var53;
         int var18 = this.scrollBottom();
         int var11 = Math.min(var18, var9);
         var53 = 291503544 ^ var53;
         int var12 = this.customSoundButtonWidth(var2);
         var53 = 1329136986 ^ var53;
         int var25 = this.customSoundButtonX(var1, var2, 0);
         int var33 = var8 + 42;
         var53 = 174723267 ^ var53;
         String var42 = ConfigI18n.ui(dslmadnmnt(iokbghnwbhaffon(), ubfkmpemoqrorsp(), var53));
         Runnable var47 = () -> CustomSoundReplacementActions.previewCustomSound((String)var15);
         var53 = 1895817713 ^ var53;
         this.addVisibleButton(var25, var33, var12, 18, var42, var10, var11, var47);
         var53 = 1215734931 ^ var53;
         int var26 = this.customSoundButtonX(var1, var2, 1);
         int var34 = var8 + 42;
         var53 = 977803444 ^ var53;
         String var43 = ConfigI18n.ui(dslmadnmnt(cmijtplilcuxvbx(), ubfkmpemoqrorsp(), var53));
         Runnable var48 = () -> this.minecraft.gui.setScreen(CustomSoundEditScreen.open(this, (String)var15, (String)((Entry)var14).getValue()));
         var53 = 1722403721 ^ var53;
         this.addVisibleButton(var26, var34, var12, 18, var43, var10, var11, var48);
         var53 = 1279164291 ^ var53;
         int var27 = this.customSoundButtonX(var1, var2, 2);
         int var35 = var8 + 42;
         var53 = 213196014 ^ var53;
         String var44 = ConfigI18n.ui(dslmadnmnt(omnayivskevxwmw(), ubfkmpemoqrorsp(), var53));
         Runnable var49 = () -> CustomSoundReplacementActions.openSoundFolder((String)((Entry)var14).getValue());
         var53 = 1038509173 ^ var53;
         this.addVisibleButton(var27, var35, var12, 18, var44, var10, var11, var49);
         var53 = 1595769641 ^ var53;
         int var28 = this.customSoundButtonX(var1, var2, 3);
         int var36 = var8 + 42;
         var53 = 112275318 ^ var53;
         String var45 = ConfigI18n.ui(dslmadnmnt(eeaihmxzukjetqp(), ubfkmpemoqrorsp(), var53));
         Runnable var50 = () -> this.toggleCustomSoundUpdateDropdown((String)var15, (String)((Entry)var14).getValue(), this.customSoundButtonX(var1, var2, 3), var8 + 42, var12);
         var53 = 741532169 ^ var53;
         this.addVisibleButton(var28, var36, var12, 18, var45, var10, var11, var50);
         var53 = 1706244903 ^ var53;
         int var29 = this.customSoundButtonX(var1, var2, 4);
         int var37 = var8 + 42;
         var53 = 846336712 ^ var53;
         String var46 = ConfigI18n.ui(dslmadnmnt(lanejsancoepslb(), ubfkmpemoqrorsp(), var53));
         Runnable var51 = () -> CustomSoundReplacementActions.removeCustomSound((String)var15, this::rebuildLibraryWidgets);
         var53 = 64114487 ^ var53;
         ConfigButton var13 = this.addVisibleButton(var29, var37, var12, 18, var46, var10, var11, var51);
         var53 = 2059671437 ^ var53;
         if (var13 != null) {
            var53 = 1883072119 ^ var53;
            ConfigButtonTemplate var30 = ConfigUi.CLOSE_BUTTON_TEMPLATE;
            var13.setTemplate(var30);
            var53 = 1503604574 ^ var53;
         } else {
            label26:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var53)) {
                  case 188733670:
                     var53 ^= 698501417;
                     break label26;
                  case 853183360:
                     break;
                  case 1152031240:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
                  case 2049498612:
                     break label26;
               }
            }
         }

         var6++;
         var53 = 764778791 ^ var53;
      }

      var53 = 791345239 ^ var53;
   }

   private boolean beginSidebarScrollbarDrag(double var1, double var3) {
      int var5 = this.maxSidebarScroll();
      if (var5 > 0) {
         int var11 = this.sidebarScrollbarX();
         int var13 = this.sidebarScrollbarY();
         int var14 = this.sidebarScrollbarHeight();
         if (ConfigUi.contains(var1, var3, var11, var13, 6, var14)) {
            this.scrollbarDrag = ConfigScreen.ScrollbarDrag.SIDEBAR;
            int var6 = this.sidebarScrollbarThumbHeight();
            int var8 = this.sidebarScrollbarY();
            int var9 = this.sidebarScrollbarHeight();
            int var12 = this.sidebarScroll;
            int var7 = ConfigScrollbar.thumbY(var8, var9, var6, var5, var12);
            int var10;
            if (ConfigUi.contains(var1, var3, this.sidebarScrollbarX(), var7, 6, var6)) {
               var10 = (int)Math.round(var3) - var7;
            } else {
               var10 = var6 / 2;
            }

            this.scrollbarDragOffset = var10;
            this.updateScrollbarDrag(var3);
            return true;
         }
      }

      return false;
   }

   private Path customSoundFolder(String var1) {
      try {
         return Path.of(var1);
      } catch (InvalidPathException var3) {
         return Minecraft.getInstance().gameDirectory.toPath();
      }
   }

   private static Component badgeLabelFor(ConfigSoundEntry.ChangeKind var0) {
      MutableComponent var1;
      if (var0 == ConfigSoundEntry.ChangeKind.NEW) {
         var1 = Component.literal(ConfigI18n.ui("NEW"));
      } else {
         var1 = Component.literal(ConfigI18n.ui("EDIT"));
      }

      return var1;
   }

   private boolean matchesSearch(ConfigSoundEntry var1, String var2) {
      byte var3;
      if (!containsIgnoreCase(var1.label(), var2) && !containsIgnoreCase(var1.id(), var2) && !containsIgnoreCase(var1.searchText(), var2)) {
         var3 = 0;
      } else {
         var3 = 1;
      }

      return (var3 != 0);
   }

   private int visibleRowEndIndex(int var1, int var2, int var3) {
      return Math.max(0, Math.min(var3, Math.floorDiv(var2 - var1 + 38 - 1, 38)));
   }

   private int rightScrollbarY() {
      return this.scrollTop();
   }

   private int categoryHeaderControlWidth(int var1) {
      int var2 = this.categoryHeaderLeftInset(var1);
      return Math.max(1, this.headerGuideButtonX(0, var1) - 8 - var2);
   }

   private int categoryWidgetBottom() {
      return this.scrollBottom() + 76;
   }

   private boolean isLibraryCardHovered(int var1, int var2, int var3) {
      if (this.isDropdownHovered(this.lastMouseX, this.lastMouseY)) {
         return false;
      }

      boolean var4 = ConfigUi.contains(this.lastMouseX, this.lastMouseY, var1 + 1, var3, var2 - 2, 74);
      int var5 = 0;
      int var6 = this.customSoundButtonWidth(var2);

      for (int var7 = 0; var7 < 5; var7++) {
         int var10 = this.lastMouseX;
         int var12 = this.lastMouseY;
         int var13 = this.customSoundButtonX(var1, var2, var7);
         int var14 = var3 + 42;
         boolean var11 = ConfigUi.contains(var10, var12, var13, var14, var6, 18);
         int var8 = var5 | (var11 ? 1 : 0);
         var5 = var8;
      }

      byte var9;
      if (var4 && var5 == 0) {
         var9 = 1;
      } else {
         var9 = 0;
      }

      return (var9 != 0);
   }

   private ConfigSoundEntry categoryDropEntryAt(double var1, double var3) {
      int var27 = 255212957;
      var27 = 1967715174;
      if (!(var3 < this.categoryListStartY())) {
         var27 = 1929277046;
         if (!(var3 >= this.scrollBottom())) {
            var27 = 1924684348;
            int var5 = this.rightX();
            var27 = 1889300060;
            int var6 = this.rightWidth();
            var27 = 1895711860;
            ConfigSoundCategory var7 = this.selectedCategory();
            var27 = 1948088385;
            if (var7 == null) {
               var27 = 1038390310;
               return null;
            }

            var27 = 669924617;
            int var8 = this.categoryGroupsStartY(var7) - this.rightScroll;
            var27 = 1989484548;
            var var9 = var7.groups().iterator();
            var27 = 191023442;

            label66:
            while (true) {
               boolean var14 = var9.hasNext();
               if (!var14) {
                  var27 = 1539549033 ^ var27;
                  return null;
               }

               var27 = 396483215 ^ var27;
               Object var15 = var9.next();
               var27 = 1250235490 ^ var27;
               var var10 = this.filteredEntries((ConfigSoundGroup)var15);
               var27 = 1426295333 ^ var27;
               boolean var16 = var10.isEmpty();
               if (!var16) {
                  label63:
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var27)) {
                        case 51459973:
                           var27 ^= 635144412;
                           break label63;
                        case 733291424:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IOException());
                        case 939881338:
                           break;
                        case 2068959648:
                           break label63;
                     }
                  }

                  int var11 = var8 + 28;
                  var27 = 901810248 ^ var27;
                  int var21 = var10.size();
                  int var22 = var21 * 38;
                  int var17 = 28 + var22;
                  int var12 = var17 + 0;
                  var27 = 1101155376 ^ var27;
                  if (!(var3 < var11)) {
                     var27 = 1295346534 ^ var27;
                     int var24 = var10.size();
                     int var25 = var24 * 38;
                     int var23 = var11 + var25;
                     if (!(var3 >= var23)) {
                        var27 = lonowmtvhwedorua(var27, 931557222);
                        int var13 = (int)(var3 - var11) / 38;
                        var27 = 949107237 ^ var27;
                        Object var18 = var10.get(var13);
                        var27 = 2098343301 ^ var27;
                        var27 = 887674870 ^ var27;
                        if (((ConfigSoundEntry)var18).previewOnly()) {
                           var27 = 2077508609 ^ var27;
                           return null;
                        }

                        var27 = 1716818367 ^ var27;
                        ConfigSoundEntry var19;
                        if (ConfigUi.contains(var1, var3, var5 + 1, var11 + var13 * 38, var6 - 2, 38)) {
                           var27 = 2094725587 ^ var27;
                           var19 = (ConfigSoundEntry)var18;
                           var27 = lonowmtvhwedorua(var27, 1891032590);
                        } else {
                           var27 = 109138304 ^ var27;
                           var19 = null;
                           var27 = 183334493 ^ var27;
                        }

                        return var19;
                     }

                     var27 = 2098215760 ^ var27;
                  } else {
                     var27 = lonowmtvhwedorua(var27, 807751734);
                  }

                  int var20 = var8 + var12;
                  var8 = var20;
                  var27 = 1127581153 ^ var27;

                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var27)) {
                        case 28920175:
                           var27 ^= 714005947;
                        case 147176787:
                           continue label66;
                        case 431393586:
                        default:
                           throw com.soundify.internal.Failures.propagate(new IOException());
                        case 907366317:
                     }
                  }
               } else {
                  var27 = 1020303849 ^ var27;
                  var27 = lonowmtvhwedorua(var27, 888659233);
               }
            }
         }

         var27 = 26975793;
      } else {
         var27 = 26975793;
      }

      return null;
   }

   private int categoryHeaderLeftInset(int var1) {
      int var2;
      if (this.hideCategoryTabTitle(var1)) {
         var2 = 12;
      } else {
         var2 = var1 * 20 / 100;
      }

      return var2;
   }

   private void updateScrollbarDrag(double var1) {
      switch (this.scrollbarDrag) {
         case DROPDOWN:
            int var4 = this.dropdownScrollbarY();
            int var7 = this.dropdownScrollbarHeight();
            int var10 = this.dropdownScrollbarThumbHeight();
            double var14 = var1 - this.scrollbarDragOffset;
            this.setDropdownScroll(ConfigScrollbar.scrollForThumbY(var4, var7, var10, this.maxDropdownScroll(), var14));
            break;
         case RIGHT:
            int var3 = this.rightScrollbarY();
            int var6 = this.rightScrollbarHeight();
            int var9 = this.rightScrollbarThumbHeight();
            double var12 = var1 - this.scrollbarDragOffset;
            this.setRightScroll(ConfigScrollbar.scrollForThumbY(var3, var6, var9, this.maxRightScroll(), var12));
            break;
         case SIDEBAR:
            int var5 = this.sidebarScrollbarY();
            int var8 = this.sidebarScrollbarHeight();
            int var11 = this.sidebarScrollbarThumbHeight();
            double var16 = var1 - this.scrollbarDragOffset;
            this.setSidebarScroll(ConfigScrollbar.scrollForThumbY(var5, var8, var11, this.maxSidebarScroll(), var16));
      }
   }

   private void drawPanels(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6) {
      ConfigUi.PANEL_TEMPLATE.draw(var1, var2, 12, var3, var6 - 12);
      ConfigUi.PANEL_TEMPLATE.drawContent(var1, var4, 12, var5, var6 - 12, 34);
   }

   private static int categoryFilterButtonY() {
      return 19;
   }

   private int sidebarScrollbarY() {
      return this.sidebarTop();
   }

   private void drawSettingsRow(GuiGraphicsExtractor var1, int var2, int var3, int var4, String var5) {
      if (this.isVisible(var3, 44)) {
         ConfigUi.card(var1, var2 + 1, var3, var4 - 2, 44, false);
         this.drawSettingsLabel(var1, var2, var3, var4, var5);
      }
   }

   private void rememberCurrentCategoryScroll() {
      this.rememberNavigation();
   }

   private int dropdownScrollbarX() {
      return this.dropdownLayout().scrollbarX();
   }

   private boolean isCategoryControlVisible(int var1, int var2) {
      byte var3;
      if (var1 + var2 > this.categoryWidgetTop() && var1 < this.categoryWidgetBottom()) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      return (var3 != 0);
   }

   private int sidebarScrollbarX() {
      return this.contentX() + this.sidebarWidth() + 3;
   }

   private int dropdownX() {
      int var1 = this.dropdownWidth();
      return Math.max(this.dropdownMinX(), Math.min(this.activeDropdownX, this.dropdownMaxX() - var1));
   }

   private void showDropFeedback(String var1, String var2, Path var3) {
      if (var1 == null) {
         var1 = "";
      }

      this.dropFeedbackKind = var1;
      if (var2 == null) {
         var2 = "";
      }

      this.dropFeedbackId = var2;
      this.dropFeedbackLabel = ConfigI18n.ui("Dropped") + ": " + CustomSoundReplacementActions.folderName(var3);
      this.dropFeedbackUntilNanos = System.nanoTime() + 1800000000L;
   }

   private static byte[] caekxrgswkzjizb() {
      return new byte[]{
         -5,
         -119,
         127,
         26,
         100,
         88,
         98,
         65,
         84,
         106,
         114,
         18,
         67,
         6,
         60,
         7,
         45,
         48,
         7,
         21,
         119,
         111,
         105,
         72,
         111,
         68,
         94,
         126,
         112,
         24,
         75,
         16,
         49,
         27,
         32,
         49,
         13,
         31,
         117,
         56,
         97,
         19,
         98,
         8,
         83,
         47
      };
   }

   private void clampState() {
      this.selectedCategoryIndex = Math.max(0, Math.min(this.selectedCategoryIndex, Math.max(0, this.soundCatalog.categories().size() - 1)));
      int var1 = this.maxRightScroll();
      this.rightScroll = Math.max(0, Math.min(this.rightScroll, var1));
      this.targetRightScroll = Math.max(0, Math.min(this.targetRightScroll, var1));
      this.animatedRightScroll = Math.max(0.0, Math.min(this.animatedRightScroll, var1));
      int var2 = this.maxSidebarScroll();
      this.sidebarScroll = Math.max(0, Math.min(this.sidebarScroll, var2));
      this.targetSidebarScroll = Math.max(0, Math.min(this.targetSidebarScroll, var2));
      this.animatedSidebarScroll = Math.max(0.0, Math.min(this.animatedSidebarScroll, var2));
   }

   private static String categoryFilterButtonLabel() {
      String var0;
      if (ConfigI18n.vietnamese()) {
         var0 = "Lọc";
      } else {
         var0 = "Filter";
      }

      return var0;
   }

   private boolean hasActiveCategoryFilter() {
      byte var1;
      if (!this.categoryFilterValues.isEmpty()) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      return (var1 != 0);
   }

   private boolean beginScrollbarDrag(double var1, double var3) {
      byte var5;
      if (!this.beginDropdownScrollbarDrag(var1, var3) && !this.beginRightScrollbarDrag(var1, var3) && !this.beginSidebarScrollbarDrag(var1, var3)) {
         var5 = 0;
      } else {
         var5 = 1;
      }

      return (var5 != 0);
   }

   private int sidebarWidth() {
      int var1 = 0;
      if (this.resourcesUnlocked()) {
         var var2 = this.soundCatalog.categories().iterator();

         while (true) {
            boolean var5 = var2.hasNext();
            if (!var5) {
               var1 = Math.max(
                  Math.max(var1, this.font.width(ConfigUi.navigationLabel(ConfigI18n.ui("Library")))),
                  this.font.width(ConfigUi.navigationLabel(ConfigI18n.ui("Profiles")))
               );
               break;
            }

            Object var7 = var2.next();
            Font var10 = this.font;
            String var12 = ((ConfigSoundCategory)var7).name();
            String var13 = ConfigUi.navigationLabel(var12);
            int var11 = var10.width(var13);
            int var8 = Math.max(var1, var11);
            var1 = var8;
         }
      }

      int var14 = Math.max(var1, this.font.width(ConfigUi.navigationLabel(ConfigI18n.ui("Settings"))));
      String var15 = ConfigUi.navigationLabel(ConfigI18n.ui("Sounds"));
      String var3 = ConfigUi.navigationLabel(ConfigI18n.ui("Others"));
      int var6 = this.font.width(var15);
      Font var9 = this.font;
      int var4 = BRAND_HEADER.width(this.font);
      return Math.max(80, Math.max(var14 + 52 + 2, Math.max(Math.max(var6, var9.width(var3)) + 24 + 2, var4)));
   }

   private void addVisibleButton(int var1, int var2, int var3, int var4, String var5, Runnable var6) {
      if (this.isVisible(var2, var4)) {
         int var8 = this.scrollTop();
         int var9 = this.scrollBottom();
         this.addRenderableWidget(ConfigUi.clippedButton(var1, var2, var3, var4, var5, var8, var9, var6));
      }
   }

   private int dropdownRowsBelow() {
      return this.rowsForDropdownHeight(this.scrollBottom() - (this.activeDropdownY + this.activeDropdownButtonHeight + 2));
   }

   private boolean beginRightScrollbarDrag(double var1, double var3) {
      int var5 = this.maxRightScroll();
      if (var5 > 0) {
         int var11 = this.rightScrollbarX();
         int var13 = this.rightScrollbarY();
         int var14 = this.rightScrollbarHeight();
         if (ConfigUi.contains(var1, var3, var11, var13, 6, var14)) {
            this.scrollbarDrag = ConfigScreen.ScrollbarDrag.RIGHT;
            int var6 = this.rightScrollbarThumbHeight();
            int var8 = this.rightScrollbarY();
            int var9 = this.rightScrollbarHeight();
            int var12 = this.rightScroll;
            int var7 = ConfigScrollbar.thumbY(var8, var9, var6, var5, var12);
            int var10;
            if (ConfigUi.contains(var1, var3, this.rightScrollbarX(), var7, 6, var6)) {
               var10 = (int)Math.round(var3) - var7;
            } else {
               var10 = var6 / 2;
            }

            this.scrollbarDragOffset = var10;
            this.updateScrollbarDrag(var3);
            return true;
         }
      }

      return false;
   }

   private enum ScrollbarDrag {
      NONE, DROPDOWN, RIGHT, SIDEBAR;
   }

   private record SettingsLayout(
      int underwaterRow,
      int underwaterLowpassRow,
      int underwaterBassReverbRow,
      int underwaterPitchRow,
      int wideReverbRow,
      int reverbStrengthRow,
      int contentHeight
   ) {
      static {

      }
   }

   private record SidebarButton(ConfigButton button, int contentY) {
      static {

      }
   }

   private record SoundRowLayout(int sliderX, int sliderWidth, int pitchSliderX, int pitchSliderWidth, int dropdownX, int dropdownWidth) {
      static {

      }
   }
}
