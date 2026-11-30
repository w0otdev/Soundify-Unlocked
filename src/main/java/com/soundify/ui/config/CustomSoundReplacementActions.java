package com.soundify.ui.config;

import com.soundify.SoundifyReborn;
import com.soundify.config.ConfigStore;
import com.soundify.config.SoundifyConfig;
import com.soundify.platform.dialog.FileDialogs;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.catalog.CustomSounds;
import com.soundify.sound.replacement.AudioPreviewService;
import com.soundify.sound.replacement.CustomSoundReplacements;
import com.soundify.sound.replacement.SoundFileScanner;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

final class CustomSoundReplacementActions {
   private static final AtomicLong PREVIEW_REQUESTS;
   private static SoundInstance activePreviewSound;

   private static List<Path> validatedSoundFiles(List<Path> var0) {
      if (var0 != null && !var0.isEmpty()) {
         ArrayList var1 = new ArrayList();
         var var2 = var0.iterator();

         while (true) {
            boolean var3 = var2.hasNext();
            if (!var3) {
               return var1.stream().distinct().toList();
            }

            Object var4 = var2.next();
            if ((Path)var4 == null) {
               break;
            }

            LinkOption[] var8 = new LinkOption[0];
            boolean var5 = Files.isRegularFile((Path)var4, var8);
            if (!var5) {
               break;
            }

            int var6 = SoundFileScanner.count((Path)var4);
            if (var6 == 0) {
               break;
            }

            Path var9 = ((Path)var4).toAbsolutePath();
            Path var10 = var9.normalize();
            var1.add(var10);
         }

         toast("Soundify", "Select only playable .ogg, .wav or .mp3 files");
         return List.of();
      } else {
         return List.of();
      }
   }

   static void updateCustomSound(String var0, List<Path> var1, Runnable var2) {
      int var12 = 2069383048;
      var12 = 1508228585;
      stopActivePreview();
      var12 = 1290969743;
      var var3 = validatedSoundFiles(var1);
      var12 = 1271961211;
      if (var3.isEmpty()) {
         var12 = 2037743451;
      } else {
         var12 = 350054098;
         SoundifyConfig var4 = SoundifyConfig.get();
         var12 = 649143262;
         var4.setCustomSoundFolder(var0, ((Path)var3.getFirst()).toString());
         var12 = 1418712902;
         int var5 = 1;
         var12 = 908272037;

         label27:
         while (true) {
            int var7 = var3.size();
            if (var5 >= var7) {
               var12 = 1653880488 ^ var12;
               ConfigStore.save();
               var12 = 1523430619 ^ var12;
               runAfterLocalChange(var2);
               var12 = 1713225905 ^ var12;
               toast(sqbkkaouyy(ecrzeujqznaqtpq(), ygygeolveirzimu(), var12), "Updated custom sound with " + var3.size() + " selected file(s)");
               var12 = 1902899359 ^ var12;
               return;
            }

            var12 = 882650942 ^ var12;
            Object var8 = var3.get(var5);
            String var9 = ((Path)var8).toString();
            var4.addCustomSound(var9);
            var12 = 903791468 ^ var12;
            var5++;

            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var12)) {
                  case 189614191:
                     var12 ^= 21163090;
                     continue label27;
                  case 479374785:
                     break;
                  case 706439534:
                     continue label27;
                  case 1904102267:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
               }
            }
         }
      }
   }

   static void previewCustomSoundFile(Path var0, float var1, float var2, float var3, float var4, float var5) {
      previewCustomSoundFile(var0, var1, var2, var3, var4, var5, var1);
   }

   public static String sqbkkaouyy(byte[] var0, byte[] var1, int var2) {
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

   static void previewCustomSoundFile(Path var0, float var1) {
      previewCustomSoundFile(var0, 0.0F, 1.0F, var1);
   }

   static void addReplacement(String var0, Path var1, Runnable var2) {
      stopActivePreview();
      if (var1 == null) {
         toast("Soundify", "Select a sound folder or file first");
      } else {
         Path var3 = validateSoundSource(var1);
         if (var3 != null) {
            int var4 = SoundFileScanner.count(var3);
            SoundifyConfig var5 = SoundifyConfig.get();
            CustomSoundReplacements.clearPreviewReplacement(var0);
            var5.setReplacementFolder(var0, var3.toString());
            ConfigStore.save();
            runAfterLocalChange(var2);
            toast("Soundify", "Replaced " + var0 + " with " + var4 + " custom sound file(s)");
         }
      }
   }

   private static void acceptSelectedSoundFiles(List<Path> var0, Consumer<List<Path>> var1) {
      if (var0 != null && !var0.isEmpty()) {
         var var2 = validatedSoundFiles(var0);
         if (!var2.isEmpty()) {
            var1.accept(var2);
         }
      } else {
         toast("Soundify", "No sound file selected");
      }
   }

   static void clearFolder(String var0, Runnable var1) {
      stopActivePreview();
      SoundifyConfig var2 = SoundifyConfig.get();
      CustomSoundReplacements.clearPreviewReplacement(var0);
      var2.clearReplacement(var0);
      ConfigStore.save();
      runAfterLocalChange(var1);
      toast("Soundify", "Cleared replacement for " + var0);
   }

   private static Optional<Path> showFolderDialog(Path var0) {
      return FileDialogs.chooseFolder("Select custom sound folder", var0);
   }

   static void chooseSoundFiles(Path var0, Consumer<List<Path>> var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (!FileDialogs.isWindows()) {
         var2.gui.setScreen(SoundFolderPickerScreen.openFiles(var2.gui.screen(), initialDirectory(var0), var1));
      } else {
         CompletableFuture var3 = CompletableFuture.supplyAsync(() -> showSoundFilesDialog(var0));
         Consumer<Optional<List<Path>>> var6 = var2x -> var2.execute(() -> acceptSelectedSoundFiles(var2x.orElse(List.of()), var1));
         var var4 = var3.thenAccept(var6);
         Function var7 = var1x -> {
            var2.execute(() -> toast("Soundify", "Could not open the sound file picker"));
            return null;
         };
         var4.exceptionally(var7);
      }
   }

   static String folderName(Path var0) {
      Path var1 = var0.getFileName();
      String var2;
      if (var1 == null) {
         var2 = var0.toString();
      } else {
         var2 = var1.toString();
      }

      return var2;
   }

   private static void stopActivePreview(Minecraft var0) {
      PREVIEW_REQUESTS.incrementAndGet();
      if (activePreviewSound != null) {
         SoundPlayback.stopInstance(activePreviewSound);
         activePreviewSound = null;
      }
   }

   static void addReplacement(String var0, Path var1) {
      addReplacement(var0, var1, null);
   }

   private static void playPreview(String var0, List<Identifier> var1, float var2) {
      playPreview(var0, var1, var2, 1.0F);
   }

   static void clearFolder(String var0) {
      clearFolder(var0, null);
   }

   static void previewSound(String var0) {
      previewSound(var0, 1.0F);
   }

   private static List<String> importSoundFiles(List<Path> var0) {
      var var1 = validatedSoundFiles(var0);
      if (var1.isEmpty()) {
         return List.of();
      }

      SoundifyConfig var2 = SoundifyConfig.get();
      return var1.stream().map(var1x -> var2.addCustomSound(var1x.toString())).toList();
   }

   private static void playPreview(String var0, List<Identifier> var1, float var2, float var3) {
      Minecraft var6 = Minecraft.getInstance();
      CustomSounds.SoundEntry var7 = CustomSounds.entry(var0);
      String var11;
      if (var7 == null) {
         var11 = "";
      } else {
         var11 = var7.category();
      }

      SoundSource var8 = ConfigPreviewSettings.soundSource(var0, var11);
      if (!var1.isEmpty()) {
         RandomSource var4 = SoundInstance.createUnseededRandom();
         CustomReplacementPreviewSoundInstance var9 = new CustomReplacementPreviewSoundInstance(CustomSounds.get(var0).location(), var1, var8, var4, var2, var3);
         playConfigPreview(var6, var9);
      } else {
         Attenuation var5 = Attenuation.NONE;
         ConfigPreviewSoundInstance var10 = new ConfigPreviewSoundInstance(
            CustomSounds.get(var0), var8, var2, var3, SoundInstance.createUnseededRandom(), false, 0, var5, 0.0, 0.0, 0.0, true
         );
         playConfigPreview(var6, var10);
      }
   }

   private static void playConfigPreview(Minecraft var0, SoundInstance var1) {
      stopActivePreview(var0);
      activePreviewSound = var1;
      SoundPlayback.playInstance(var1);
   }

   static void previewSound(String var0, float var1) {
      previewSound(var0, var1, 1.0F);
   }

   private static Path initialFolder(String var0, Minecraft var1) {
      Path var2 = initialSoundSource(var0, var1);
      return Files.isRegularFile(var2) && var2.getParent() != null ? var2.getParent() : var2;
   }

   static void updateCustomSound(String var0, Path var1, Runnable var2) {
      stopActivePreview();
      if (var1 == null) {
         toast("Soundify", "Select a sound folder or file first");
      } else {
         Path var3 = validateSoundSource(var1);
         if (var3 != null) {
            SoundifyConfig.get().setCustomSoundFolder(var0, var3.toString());
            ConfigStore.save();
            runAfterLocalChange(var2);
            toast("Soundify", "Updated custom sound " + var0);
         }
      }
   }

   private static void acceptSelectedSoundSource(Path var0, Consumer<Path> var1) {
      Path var2 = validateSoundSource(var0);
      if (var2 != null) {
         var1.accept(var2);
         toast("Soundify", "Selected sound: " + folderName(var2));
      }
   }

   private CustomSoundReplacementActions() {
   }

   static void chooseSoundFile(String var0, Consumer<Path> var1) {
      if (!CustomSoundReplacements.canReplace(var0)) {
         toast("Soundify", "Unknown sound id: " + var0);
      } else {
         chooseSoundFile(initialSoundSource(var0, Minecraft.getInstance()), var1);
      }
   }

   static void previewOrphanAsset(String source) {
      if (source == null || source.isBlank()) return;
      Identifier id;
      try {
         String path = source.endsWith(".ogg") ? source.substring(0, source.length() - 4) : source;
         id = Identifier.fromNamespaceAndPath("minecraft", path);
      } catch (RuntimeException error) {
         toast("Soundify", "Sound is not available");
         return;
      }
      SoundSource category = ConfigPreviewSettings.soundSource("minecraft:" + source, "minecraft");
      var sound = new CustomReplacementPreviewSoundInstance(id, List.of(id), category, SoundInstance.createUnseededRandom());
      playConfigPreview(Minecraft.getInstance(), sound);
   }

   static void removeCustomSound(String var0, Runnable var1) {
      stopActivePreview();
      SoundifyConfig.get().removeCustomSound(var0);
      ConfigStore.save();
      runAfterLocalChange(var1);
      toast("Soundify", "Removed custom sound " + var0);
   }

   static void previewCustomSoundFile(Path var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      String var7 = previewSoundId();
      if (!var7.isBlank() && var0 != null && Files.isRegularFile(var0)) {
         stopActivePreview();
         long requestId = PREVIEW_REQUESTS.get();
         CompletableFuture<CustomSoundReplacements.AudioPreview> var8 = CompletableFuture.supplyAsync(() -> AudioPreviewService.createPlayheadPreview(var0, var1, var2, var3, var4, var6));
         Consumer<CustomSoundReplacements.AudioPreview> var10 = var4x -> Minecraft.getInstance().execute(() -> {
            if (requestId == PREVIEW_REQUESTS.get()) {
               if (var4x == null) {
                  toast("Soundify", "Custom sound is not available");
               } else {
                  var var5x = CustomSoundReplacements.preparePreviewStreams(var7, var4x);
                  if (var5x.isEmpty()) {
                     toast("Soundify", "Custom sound is not available");
                  } else {
                     playPreview(var7, var5x, 1.0F, Math.max(0.1F, Math.min(2.0F, var5)));
                  }
               }
            }
         });
         var8.thenAccept(var10);
      } else {
         toast("Soundify", "Custom sound is not available");
      }
   }

   private static byte[] ecrzeujqznaqtpq() {
      return new byte[]{-14, -25, 114, 51, 118, 75, 9, 25, 60, 68, 11, 32, 122, 127, 49, 100, 77, 118};
   }

   static void previewCustomSoundFile(Path var0, float var1, float var2, float var3) {
      previewCustomSoundFile(var0, var1, var2, 0.0F, 0.0F, var3);
   }

   static void toast(String var0, String var1) {
      ConfigToast.show(var0, var1);
   }

   static void chooseFolder(Path var0, Consumer<Path> var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (!FileDialogs.isWindows()) {
         var2.gui.setScreen(SoundFolderPickerScreen.openFolder(var2.gui.screen(), initialDirectory(var0), var1));
      } else {
         CompletableFuture var3 = CompletableFuture.supplyAsync(() -> showFolderDialog(initialDirectory(var0)));
         Consumer<Optional<Path>> var5 = var2x -> var2x.ifPresent(var2xx -> var2.execute(() -> acceptSelectedSoundSource(var2xx, var1)));
         var3.thenAccept(var5);
      }
   }

   static String folderSummary(String var0) {
      String var1 = SoundifyConfig.get().getReplacementFolder(var0);
      if (var1.isBlank()) {
         return "None";
      }

      try {
         return folderName(Path.of(var1));
      } catch (InvalidPathException var3) {
         return var1;
      }
   }

   static void useDroppedSoundSource(List<Path> var0, Consumer<Path> var1) {
      if (var0 != null && !var0.isEmpty()) {
         if (var0.size() == 1 && var0.getFirst() != null) {
            acceptSelectedSoundSource((Path)var0.getFirst(), var1);
         } else {
            toast("Soundify", "Drop one sound folder or file at a time");
         }
      } else {
         toast("Soundify", "Drop a sound folder or file first");
      }
   }

   static void previewSound(String var0, Path var1) {
      if (!CustomSoundReplacements.canReplace(var0)) {
         toast("Soundify", "Unknown sound id: " + var0);
      } else if (var1 == null) {
         previewSound(var0, 1.0F);
      } else {
         Path var2 = validateSoundSource(var1);
         if (var2 != null) {
            if (isConfiguredFolder(var0, var2)) {
               previewSound(var0, 1.0F);
            } else {
               var var3 = CustomSoundReplacements.preparePreviewStreams(var0, var2);
               if (var3.isEmpty()) {
                  toast("Soundify", "No previewable custom sound file(s) found");
               } else {
                  playPreview(var0, var3, ConfigPreviewSettings.inputVolume(var0, 1.0F), 1.0F);
               }
            }
         }
      }
   }

   private static Optional<Path> showSoundFileDialog(Path var0) {
      return FileDialogs.chooseSoundFile("Select custom sound file", var0);
   }

   static void addCustomSound(Path var0, Runnable var1) {
      stopActivePreview();
      if (var0 == null) {
         toast("Soundify", "Select a sound folder or file first");
      } else {
         Path var2 = validateSoundSource(var0);
         if (var2 != null) {
            int var3 = SoundFileScanner.count(var2);
            SoundifyConfig var4 = SoundifyConfig.get();
            String var5 = var4.customSoundIdForFolder(var2.toString());
            String var6 = var4.addCustomSound(var2.toString());
            ConfigStore.save();
            runAfterLocalChange(var1);
            if (var5.isBlank()) {
               toast("Soundify", "Added library sound " + var6 + " with " + var3 + " custom sound file(s)");
            } else {
               toast("Soundify", "Updated library sound " + var6 + " with " + var3 + " custom sound file(s)");
            }
         }
      }
   }

   private static void runAfterLocalChange(Runnable var0) {
      if (var0 != null) {
         var0.run();
      }
   }

   static void stopActivePreview() {
      stopActivePreview(Minecraft.getInstance());
      AudioPreviewService.releaseStreams();
   }

   static void chooseSoundFiles(String var0, Consumer<List<Path>> var1) {
      if (!CustomSoundReplacements.canReplace(var0)) {
         toast("Soundify", "Unknown sound id: " + var0);
      } else {
         chooseSoundFiles(initialSoundSource(var0, Minecraft.getInstance()), var1);
      }
   }

   private static Optional<List<Path>> showSoundFilesDialog(Path var0) {
      return FileDialogs.chooseSoundFiles("Select custom sound files", var0);
   }

   static void previewSelectedSound(String var0, float var1, float var2) {
      if (!CustomSoundReplacements.canReplace(var0)) {
         toast("Soundify", "Unknown sound id: " + var0);
      } else {
         float var3 = ConfigPreviewSettings.inputVolume(var0, var1);
         if (SoundifyConfig.get().getReplacementCustomSoundIds(var0).isEmpty()) {
            playOriginalPreview(var0, var3, var2);
         } else {
            var var4 = CustomSoundReplacements.prepareSelectedPreviewStreams(var0);
            if (var4.isEmpty()) {
               toast("Soundify", "Selected custom sound files are not available");
            } else {
               playPreview(var0, var4, var3, var2);
            }
         }
      }
   }

   static void addCustomSound(List<Path> var0, Runnable var1) {
      stopActivePreview();
      var var2 = importSoundFiles(var0);
      if (!var2.isEmpty()) {
         ConfigStore.save();
         runAfterLocalChange(var1);
         toast("Soundify", "Imported " + var2.size() + " sound file(s)");
      }
   }

   private static Path initialSoundSource(String sound, Minecraft minecraft) {
      String source = SoundifyConfig.get().getReplacementFolder(sound);
      if (!source.isBlank()) {
         try {
            Path path = Path.of(source);
            if (Files.isDirectory(path) || Files.isRegularFile(path)) return path;
         } catch (InvalidPathException ignored) {}
      }
      return minecraft.gameDirectory.toPath();
   }

   private static Path validateSoundSource(Path var0) {
      Path var1 = var0.toAbsolutePath().normalize();
      if (!Files.isDirectory(var1) && !Files.isRegularFile(var1)) {
         toast("Soundify", "Selected path is not a sound folder or file");
         return null;
      }

      if (SoundFileScanner.count(var1) == 0) {
         if (SoundFileScanner.supportedExtensionCount(var1) == 0) {
            toast("Soundify", "No " + SoundFileScanner.supportedExtensionDescription() + " files found in selected path");
         } else {
            toast("Soundify", "Found audio file(s), but no playable sound file(s)");
         }

         return null;
      } else {
         return var1;
      }
   }

   static {

      AtomicLong var0 = new AtomicLong();
      PREVIEW_REQUESTS = var0;
   }

   static void chooseSoundFile(Path var0, Consumer<Path> var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (!FileDialogs.isWindows()) {
         var2.gui.setScreen(SoundFolderPickerScreen.openFile(var2.gui.screen(), initialDirectory(var0), var1));
      } else {
         CompletableFuture var3 = CompletableFuture.supplyAsync(() -> showSoundFileDialog(var0));
         Consumer<Optional<Path>> var5 = var2x -> var2x.ifPresent(var2xx -> var2.execute(() -> acceptSelectedSoundSource(var2xx, var1)));
         var3.thenAccept(var5);
      }
   }

   static void importCustomSoundReplacement(String var0, Path var1, Runnable var2) {
      stopActivePreview();
      if (var1 != null) {
         Path var3 = validateSoundSource(var1);
         if (var3 != null) {
            int var4 = SoundFileScanner.count(var3);
            SoundifyConfig var5 = SoundifyConfig.get();
            String var6 = var5.customSoundIdForFolder(var3.toString());
            String var7 = var5.addCustomSound(var3.toString());
            CustomSoundReplacements.clearPreviewReplacement(var0);
            var5.setReplacementCustomSound(var0, var7);
            ConfigStore.save();
            runAfterLocalChange(var2);
            if (var6.isBlank()) {
               toast("Soundify", "Imported " + var7 + " with " + var4 + " custom sound file(s)");
            } else {
               toast("Soundify", "Reloaded " + var7 + " with " + var4 + " custom sound file(s)");
            }
         }
      }
   }

   static void previewSound(String var0, float var1, float var2) {
      if (!CustomSoundReplacements.canReplace(var0)) {
         toast("Soundify", "Unknown sound id: " + var0);
      } else {
         playPreview(var0, CustomSoundReplacements.soundLocations(var0), ConfigPreviewSettings.inputVolume(var0, var1), var2);
      }
   }

   private static String previewSoundId() {
      return CustomSounds.registeredIds().stream().findFirst().orElse("");
   }

   private static void playOriginalPreview(String var0, float var1, float var2) {
      CustomSoundReplacements.clearPreviewReplacement(var0);
      playPreview(var0, List.of(), var1, var2);
   }

   private static byte[] ygygeolveirzimu() {
      return new byte[]{
         61, 47, 71, 81, 64, 20, 63, 93, 13, 19, 58, 115, 79, 39, 7, 50, 123, 62, 17, 71, 105, 60, 57, 84, 45, 36, 86, 118, 61, 37, 86, 15, 101, 40, 65
      };
   }

   static void previewSelectedSound(String var0, float var1) {
      previewSelectedSound(var0, var1, 1.0F);
   }

   static void openSoundFolder(String source) {
      if (source != null && !source.isBlank()) {
         try {
            Path path = Path.of(source);
            Path folder = Files.isRegularFile(path) ? path.getParent() : path;
            if (folder != null && Files.isDirectory(folder)) {
               CompletableFuture.runAsync(() -> {
                  try {
                     openFolderInSystemFileManager(folder);
                  } catch (Exception error) {
                     SoundifyReborn.LOGGER.warn("Failed to open Soundify sound folder {}", folder, error);
                     Minecraft.getInstance().execute(() -> toast("Soundify", "Failed to open sound folder"));
                  }
               });
               return;
            }
         } catch (InvalidPathException ignored) {}
      }
      toast("Soundify", "Sound folder is unavailable");
   }

   static String customSoundSummary(String var0) {
      String var1 = SoundifyConfig.get().getCustomSoundFolder(var0);
      if (var1.isBlank()) {
         return "None";
      }

      try {
         return folderName(Path.of(var1));
      } catch (InvalidPathException var3) {
         return var1;
      }
   }

   private static void openFolderInSystemFileManager(Path var0) throws IOException {
      Locale var4 = Locale.ROOT;
      if (System.getProperty("os.name", "").toLowerCase(var4).contains("win")) {
         String[] var6 = new String[]{"explorer.exe", var0.toString()};
         ProcessBuilder var2 = new ProcessBuilder(var6);
         var2.start();
      } else {
         if (Desktop.isDesktopSupported()) {
            Action var5 = Action.OPEN;
            if (Desktop.getDesktop().isSupported(var5)) {
               Desktop.getDesktop().open(var0.toFile());
               return;
            }
         }

         UnsupportedOperationException var1 = new UnsupportedOperationException("Desktop folder opening is unavailable");
         throw var1;
      }
   }

   private static boolean isConfiguredFolder(String var0, Path var1) {
      String var2 = SoundifyConfig.get().getReplacementFolder(var0);
      if (var2.isBlank()) {
         return false;
      }

      try {
         return Path.of(var2).toAbsolutePath().normalize().equals(var1);
      } catch (InvalidPathException var4) {
         return false;
      }
   }

   private static Path initialDirectory(Path var0) {
      if (var0 != null && Files.isRegularFile(var0) && var0.getParent() != null) {
         return var0.getParent();
      }

      if (var0 == null) {
         var0 = Minecraft.getInstance().gameDirectory.toPath();
      }

      return var0;
   }

   static void previewCustomSound(String var0) {
      stopActivePreview();
      String var1 = previewSoundId();
      String var2 = SoundifyConfig.get().getCustomSoundFolder(var0);
      if (!var1.isBlank() && !var2.isBlank()) {
         Path var3;
         try {
            var3 = Path.of(var2).toAbsolutePath().normalize();
         } catch (InvalidPathException var6) {
            toast("Soundify", "Unknown custom sound: " + var0);
            return;
         }

         var var5 = CustomSoundReplacements.preparePreviewStreams(var1, var3);
         if (var5.isEmpty()) {
            toast("Soundify", "Unknown custom sound: " + var0);
         } else {
            playPreview(var1, var5, 1.0F, 1.0F);
         }
      } else {
         toast("Soundify", "Unknown custom sound: " + var0);
      }
   }

   static void chooseFolder(String var0, Consumer<Path> var1) {
      if (!CustomSoundReplacements.canReplace(var0)) {
         toast("Soundify", "Unknown sound id: " + var0);
      } else {
         chooseFolder(initialFolder(var0, Minecraft.getInstance()), var1);
      }
   }

   static void importCustomSoundReplacement(String var0, List<Path> var1, Runnable var2) {
      stopActivePreview();
      var var3 = importSoundFiles(var1);
      if (!var3.isEmpty()) {
         CustomSoundReplacements.clearPreviewReplacement(var0);
         SoundifyConfig.get().setReplacementCustomSounds(var0, var3);
         ConfigStore.save();
         runAfterLocalChange(var2);
         toast("Soundify", "Imported " + var3.size() + " sound file(s)");
      }
   }
}
