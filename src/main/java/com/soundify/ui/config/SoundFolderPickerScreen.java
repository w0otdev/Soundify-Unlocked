package com.soundify.ui.config;

import com.soundify.ui.UiScale;
import com.soundify.ui.widget.ConfigUi;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

final class SoundFolderPickerScreen extends Screen {
   private int panelX;
   private final boolean multiSelectFiles;
   private List<Path> directories;
   private int scroll;
   private static final int PANEL_MAX_WIDTH = 620;
   private String status;
   private final boolean foldersOnly;
   private final Set<Path> selectedPaths;
   private int panelHeight;
   private static final int HEADER_HEIGHT = 34;
   private int listBottom;
   private static final int PANEL_MAX_HEIGHT = 460;
   private Path selectedPath;
   private static final int ROW_HEIGHT = 24;
   private boolean loading;
   private int panelY;
   private int panelWidth;
   private final Consumer<List<Path>> selectedPathsConsumer;
   private final Screen parent;
   private Path currentDirectory;
   private int listTop;

   private void openSelectedPath() {
      if (this.selectedPath != null && Files.isDirectory(this.selectedPath)) {
         this.currentDirectory = this.selectedPath;
         this.selectedPath = null;
         this.selectedPaths.clear();
         this.reloadDirectories();
      }
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      if (var1.key() == 41) {
         this.onClose();
         return true;
      }

      if (var1.key() == 42) {
         this.goToParent();
         return true;
      }

      if (var1.key() != 40 && var1.key() != 88) {
         return super.keyPressed(var1);
      }

      if (this.multiSelectFiles && !this.foldersOnly && !this.selectedPaths.isEmpty()) {
         this.selectCurrentPath();
      } else if (!this.foldersOnly && !this.multiSelectFiles && this.selectedPath != null) {
         this.selectCurrentPath();
      } else {
         this.openSelectedPath();
      }

      return true;
   }

   @Override
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      ConfigUi.PANEL_TEMPLATE.backdrop(var1, this.width, this.height, 1711276032);
      ConfigUi.PANEL_TEMPLATE.drawContent(var1, this.panelX, this.panelY, this.panelWidth, this.panelHeight, 34);
      int var11 = this.panelWidth - 24;
      int var8 = this.panelX + 12;
      int var12 = this.panelY + 12;
      var1.text(this.font, ConfigUi.fitText(this.font, this.title.getString(), var11), var8, var12, -1, false);
      String var5;
      if (this.currentDirectory == null) {
         var5 = "";
      } else {
         var5 = this.currentDirectory.toString();
      }

      int var9 = this.panelX + 100;
      var1.text(this.font, ConfigUi.fitText(this.font, var5, this.panelWidth - 112), var9, this.panelY + 34 + 14, -3092014, false);
      int var6 = this.panelX + 12;
      int var7 = this.listTop;
      int var10 = this.panelWidth - 24;
      int var13 = Math.max(1, this.listBottom - this.listTop);
      Runnable var14 = () -> {
         if (this.loading) {
            var1.text(this.font, this.status, this.panelX + 18, this.listTop + 10, -3092014, false);
         } else {
            int var2x = this.firstVisibleIndex();

            while (true) {
               var var18 = this.directories;
               int var19 = var18.size();
               if (var2x >= var19) {
                  break;
               }

               int var5x = this.listTop;
               int var20 = var2x * 24;
               int var6x = var5x + var20;
               int var21 = this.scroll;
               int var3x = var6x - var21;
               int var22 = this.listBottom;
               if (var3x >= var22) {
                  break;
               }

               Object var8x;
               boolean var17;
               label42: {
                  var var7x = this.directories;
                  var8x = var7x.get(var2x);
                  boolean var9x = this.multiSelectFiles;
                  if (var9x) {
                     boolean var10x = this.foldersOnly;
                     if (!var10x) {
                        var var11x = this.selectedPaths;
                        var17 = var11x.contains((Path)var8x);
                        break label42;
                     }
                  }

                  Path var26 = this.selectedPath;
                  var17 = ((Path)var8x).equals(var26);
               }

               int var23 = this.panelX;
               int var24 = var23 + 12;
               int var27 = this.panelWidth;
               int var28 = var27 - 24;
               ConfigUi.card(var1, var24, var3x, var28, 22, var17);
               Path var12x = ((Path)var8x).getFileName();
               String var4x = var12x.toString();
               boolean var13x = this.multiSelectFiles;
               if (var13x) {
                  boolean var14x = this.foldersOnly;
                  if (!var14x) {
                     String var15;
                     if (var17) {
                        var15 = "[x] ";
                     } else {
                        var15 = "[ ] ";
                     }

                     String var16 = var15 + var4x;
                     var4x = var16;
                  }
               }

               Font var25 = this.font;
               int var29 = this.panelX;
               int var30 = var29 + 24;
               int var31 = var3x + 7;
               var1.text(var25, var4x, var30, var31, -1, false);
               var2x++;
            }

            if (this.directories.isEmpty() && !this.status.isBlank()) {
               var1.text(this.font, this.status, this.panelX + 18, this.listTop + 10, -3092014, false);
            }
         }
      };
      ConfigUi.scissor(var1, var6, var7, var10, var13, var14);
      ConfigUi.PANEL_TEMPLATE.divider(var1, this.panelX + 12, this.listBottom, this.panelWidth - 24);
      super.extractRenderState(var1, var2, var3, var4);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (ConfigUi.contains(var1, var3, this.panelX + 12, this.listTop, this.panelWidth - 24, this.listBottom - this.listTop)) {
         int var9 = this.scroll;
         long var10 = Math.round(var7 * 24.0);
         this.scroll = Math.max(0, Math.min(this.maxScroll(), var9 - (int)var10));
         return true;
      } else {
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   @Override
   public void onClose() {
      this.minecraft.gui.setScreen(this.parent);
   }

   static SoundFolderPickerScreen openFile(Screen var0, Path var1, Consumer<Path> var2) {
      return new SoundFolderPickerScreen(var0, var1, false, false, var1x -> var2.accept(var1x.getFirst()), 2044120536);
   }

   private static byte[] yfeblbjqbzfmbdp() {
      return new byte[]{
         57,
         27,
         51,
         89,
         57,
         83,
         57,
         87,
         49,
         26,
         49,
         70,
         48,
         86,
         52,
         78,
         49,
         23,
         51,
         92,
         56,
         66,
         51,
         1,
         49,
         106,
         49,
         24,
         48,
         107,
         51,
         23,
         51,
         107,
         50,
         75,
         53,
         105,
         53,
         19,
         49,
         124,
         56,
         91,
         54,
         22,
         54,
         81,
         50,
         89,
         49,
         94,
         56,
         80,
         54,
         83,
         54,
         69,
         50,
         69,
         49,
         18,
         56,
         82,
         54,
         89,
         54,
         66,
         50,
         88,
         49,
         86,
         50,
         99,
         57,
         86,
         49,
         85,
         51,
         82,
         53,
         81,
         50,
         68,
         51,
         124,
         48,
         73,
         51,
         81,
         49,
         95,
         49,
         125,
         56,
         68,
         48,
         81,
         55,
         94,
         49,
         98,
         56,
         68,
         49,
         123,
         49,
         87,
         54,
         86,
         50,
         90,
         56,
         86,
         49,
         84,
         50,
         124,
         54,
         88,
         51,
         80,
         50,
         82,
         53,
         92,
         50,
         94,
         54,
         80,
         51,
         17,
         50,
         80,
         53,
         90,
         50,
         92,
         54,
         83,
         51,
         84,
         50,
         68,
         53,
         70,
         50,
         30,
         54,
         25,
         51,
         31,
         49,
         126,
         56,
         86,
         51,
         95,
         49,
         84,
         56,
         80,
         49,
         74,
         56,
         25,
         51,
         90,
         49,
         67,
         56,
         21,
         49,
         77,
         56,
         87,
         51,
         82,
         49,
         70,
         56,
         84,
         49,
         81,
         56,
         85,
         51,
         82,
         49,
         82,
         56,
         89,
         49,
         93,
         49,
         102,
         57,
         93,
         48,
         66,
         56,
         89,
         49,
         87,
         49,
         21,
         57,
         84,
         48,
         94,
         56,
         91,
         49,
         86,
         49,
         21,
         57,
         91,
         48,
         68,
         56,
         23,
         49,
         70,
         49,
         91,
         57,
         83,
         48,
         65,
         56,
         86,
         49,
         90,
         49,
         89,
         57,
         83,
         48,
         85,
         56,
         91,
         49,
         86,
         54,
         99,
         51,
         91,
         54,
         66,
         50,
         89,
         54,
         82,
         48,
         19,
         52,
         80,
         55,
         91,
         55,
         90,
         54,
         85,
         51,
         20,
         54,
         94,
         50,
         68,
         54,
         22,
         48,
         70,
         52,
         88,
         55,
         83,
         55,
         64,
         54,
         81,
         51,
         93,
         54,
         91,
         50,
         86,
         54,
         84,
         48,
         95,
         52,
         83
      };
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if (var1.button() == 1) {
         int var6 = this.panelX + 12;
         int var7 = this.listTop;
         int var8 = this.panelWidth - 24;
         int var9 = this.listBottom - this.listTop;
         if (ConfigUi.contains(var1.x(), var1.y(), var6, var7, var8, var9)) {
            int var3 = Math.floorDiv((int)var1.y() - this.listTop + this.scroll, 24);
            if (var3 >= 0 && var3 < this.directories.size()) {
               Object var4 = this.directories.get(var3);
               if (this.multiSelectFiles && Files.isRegularFile((Path)var4)) {
                  if (!this.selectedPaths.add((Path)var4)) {
                     this.selectedPaths.remove((Path)var4);
                  }

                  this.selectedPath = null;
               } else {
                  this.selectedPath = (Path)var4;
                  if (this.multiSelectFiles && Files.isDirectory((Path)var4)) {
                     this.selectedPaths.clear();
                  }
               }

               if (var2 && Files.isDirectory((Path)var4)) {
                  this.selectedPath = (Path)var4;
                  this.openSelectedPath();
               }

               return true;
            }
         }
      }

      return super.mouseClicked(var1, var2);
   }

   private void selectCurrentPath() {
      if (this.foldersOnly) {
         if (this.currentDirectory != null && Files.isDirectory(this.currentDirectory)) {
            this.selectedPathsConsumer.accept(List.of(this.currentDirectory));
            this.onClose();
         } else {
            this.status = ConfigI18n.ui("Folder is unavailable");
         }
      } else if (this.multiSelectFiles) {
         var var2 = this.selectedPaths.stream();
         Predicate<Path> var3 = var0 -> Files.isRegularFile(var0);
         var var1 = var2.filter(var3).toList();
         if (var1.isEmpty()) {
            this.status = ConfigI18n.ui("Sound file is unavailable");
         } else {
            this.selectedPathsConsumer.accept(var1);
            this.onClose();
         }
      } else {
         Path var4 = this.selectedPath;
         if (this.selectedPath != null && Files.isDirectory(var4)) {
            this.openSelectedPath();
         } else if (var4 != null && Files.isRegularFile(var4)) {
            this.selectedPathsConsumer.accept(List.of(var4));
            this.onClose();
         } else {
            this.status = ConfigI18n.ui("Sound file is unavailable");
         }
      }
   }

   private void reloadDirectories() {
      this.loading = true;
      this.status = ConfigI18n.ui("Loading folders...");
      this.scroll = 0;
      Path var1x = this.currentDirectory;
      CompletableFuture<List<Path>> var1 = CompletableFuture.supplyAsync(() -> this.listDirectories(var1x));
      Consumer<List<Path>> var3 = var2 -> this.minecraft.execute(() -> {
         if (Objects.equals(var1x, this.currentDirectory)) {
            this.directories = var2;
            this.loading = false;
            String var3x;
            if (var2.isEmpty()) {
               var3x = ConfigI18n.ui("No folders found");
            } else {
               var3x = "";
            }

            this.status = var3x;
         }
      });
      var1.thenAccept(var3);
   }

   private int maxScroll() {
      return Math.max(0, this.directories.size() * 24 - (this.listBottom - this.listTop));
   }

   private SoundFolderPickerScreen(Screen var1, Path var2, boolean var3, boolean var4, Consumer<List<Path>> var5, int var6) {
      int var10 = 1151207353;
      String var8;
      if (var3) {
         var10 = 594813977;
         var8 = "Select custom sound folder";
         var10 = 954174971;
      } else {
         var10 = 741955616;
         var8 = "Select custom sound file";
         var10 = 954174971;
      }

      super(Component.literal(ConfigI18n.ui(var8)));
      var10 = 1871469342;
      var10 = 493306304 ^ 470857719 ^ 388849905 ^ var6;
      var10 = wajqmgglnnrqruqn(var10, 1166074884);
      var10 = 143009651 ^ var10;
      LinkedHashSet var7 = new LinkedHashSet();
      this.selectedPaths = var7;
      var10 = 1096371151 ^ var10;
      this.directories = List.of();
      var10 = 730561062 ^ var10;
      this.status = "";
      var10 = 158863966 ^ var10;
      this.parent = var1;
      var10 = 922507542 ^ var10;
      this.currentDirectory = normalizeDirectory(var2);
      var10 = 26070371 ^ var10;
      this.foldersOnly = var3;
      var10 = 1644888976 ^ var10;
      this.multiSelectFiles = var4;
      var10 = 547956821 ^ var10;
      this.selectedPathsConsumer = var5;
      var10 = 1566444600 ^ var10;
   }

   static {
      ByteBuffer.wrap(yfeblbjqbzfmbdp()).asCharBuffer().toString();

   }

   private static boolean isSupportedSoundFile(Path var0) {
      if (Files.isRegularFile(var0) && var0.getFileName() != null) {
         Locale var3 = Locale.ROOT;
         String var1 = var0.getFileName().toString().toLowerCase(var3);
         byte var2;
         if (!var1.endsWith(".ogg") && !var1.endsWith(".wav") && !var1.endsWith(".mp3")) {
            var2 = 0;
         } else {
            var2 = 1;
         }

         return (var2 != 0);
      } else {
         return false;
      }
   }

   private int firstVisibleIndex() {
      return Math.max(0, Math.min(this.directories.size(), this.scroll / 24));
   }

   private static int wajqmgglnnrqruqn(int var0, int var1) {
      return var0 ^ var1;
   }

   @Override
   protected void init() {
      if (!UiScale.refresh()) {
         super.init();
         this.panelWidth = Math.min(620, this.width - 24);
         this.panelHeight = Math.min(460, this.height - 24);
         this.panelX = (this.width - this.panelWidth) / 2;
         this.panelY = (this.height - this.panelHeight) / 2;
         this.listTop = this.panelY + 34 + 34;
         this.listBottom = this.panelY + this.panelHeight - 44;
         int var5 = this.panelX + 12;
         String var6 = ConfigI18n.ui("Up");
         Runnable var11 = this::goToParent;
         this.addRenderableWidget(ConfigUi.button(var5, this.panelY + 34 + 8, 76, 20, var6, var11));
         if (this.foldersOnly) {
            String var7 = ConfigI18n.ui("Open");
            Runnable var12 = this::openSelectedPath;
            this.addRenderableWidget(ConfigUi.button(this.panelX + this.panelWidth - 304, this.panelY + this.panelHeight - 32, 92, 20, var7, var12));
         }

         String var10;
         if (!this.foldersOnly && !this.multiSelectFiles) {
            var10 = "Open";
         } else {
            var10 = "Select";
         }

         String var8 = ConfigI18n.ui(var10);
         Runnable var13 = this::selectCurrentPath;
         this.addRenderableWidget(ConfigUi.button(this.panelX + this.panelWidth - 204, this.panelY + this.panelHeight - 32, 92, 20, var8, var13));
         String var9 = ConfigI18n.ui("Cancel");
         Runnable var14 = this::onClose;
         this.addRenderableWidget(ConfigUi.button(this.panelX + this.panelWidth - 104, this.panelY + this.panelHeight - 32, 92, 20, var9, var14));
         this.reloadDirectories();
      }
   }

   private static Path normalizeDirectory(Path var0) {
      if (var0 == null) {
         return null;
      }

      Path var1 = var0.toAbsolutePath().normalize();
      return Files.isRegularFile(var1) ? var1.getParent() : var1;
   }

   private List<Path> listDirectories(Path directory) {
      if (directory == null || !Files.isDirectory(directory)) return List.of();
      try (var paths = Files.list(directory)) {
         return paths.filter(path -> Files.isDirectory(path) || !this.foldersOnly && isSupportedSoundFile(path))
            .sorted(java.util.Comparator.comparing(path -> path.getFileName().toString(), String.CASE_INSENSITIVE_ORDER)).toList();
      } catch (Exception error) {
         return List.of();
      }
   }

   @Override
   public boolean isPauseScreen() {
      return false;
   }

   static SoundFolderPickerScreen openFolder(Screen var0, Path var1, Consumer<Path> var2) {
      return new SoundFolderPickerScreen(var0, var1, true, false, var1x -> var2.accept(var1x.getFirst()), 2044120536);
   }

   static SoundFolderPickerScreen openFiles(Screen var0, Path var1, Consumer<List<Path>> var2) {
      return new SoundFolderPickerScreen(var0, var1, false, true, var2, 2044120536);
   }

   private void goToParent() {
      Path var1;
      if (this.currentDirectory == null) {
         var1 = null;
      } else {
         var1 = this.currentDirectory.getParent();
      }

      if (var1 != null) {
         this.currentDirectory = var1;
         this.selectedPath = null;
         this.selectedPaths.clear();
         this.reloadDirectories();
      }
   }
}
