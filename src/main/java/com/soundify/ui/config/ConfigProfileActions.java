package com.soundify.ui.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.soundify.SoundifyReborn;
import com.soundify.platform.dialog.FileDialogs;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;

public final class ConfigProfileActions {
   private static final Path PROFILE_DIRECTORY = FabricLoader.getInstance().getConfigDir().resolve("soundify-reborn").resolve("profiles");

   private static final Gson GSON;

   public static boolean save(String name) {
      name = sanitize(name);
      if (name.isBlank()) return false;
      try {
         Files.createDirectories(PROFILE_DIRECTORY);
         com.soundify.config.SoundifyConfig.get().setActiveProfileName(name);
         try (var writer = Files.newBufferedWriter(profilePath(name))) {
            GSON.toJson(com.soundify.config.SoundifyConfig.get(), writer);
         }
         com.soundify.config.ConfigStore.save();
         return true;
      } catch (Exception error) {
         SoundifyReborn.LOGGER.warn("Failed to save Soundify profile {}", name, error);
         return false;
      }
   }

   public static boolean load(String name) {
      String cleanName = sanitize(name);
      return loadFile(profilePath(cleanName), cleanName);
   }

   private static String importFile(Path path) {
      if (!Files.isRegularFile(path)) return "";
      try (var reader = Files.newBufferedReader(path)) {
         var config = GSON.fromJson(reader, com.soundify.config.SoundifyConfig.class);
         if (config == null) return "";
         String name = displayName(path);
         if (name.isBlank()) name = "imported_profile";
         name = uniqueProfileName(name);
         Files.createDirectories(PROFILE_DIRECTORY);
         try (var writer = Files.newBufferedWriter(profilePath(name))) {
            GSON.toJson(config, writer);
         }
         return name;
      } catch (Exception error) {
         SoundifyReborn.LOGGER.warn("Failed to import Soundify profile {}", path, error);
         return "";
      }
   }

   public static void loadFromFile(Runnable var0) {
      Minecraft var1 = Minecraft.getInstance();
      CompletableFuture var2 = CompletableFuture.supplyAsync(() -> chooseImportFile(var1.gameDirectory.toPath()));
      Consumer<Optional<Path>> var4 = var2x -> var2x.ifPresent(var2xx -> var1.execute(() -> {
         if (!loadFile(var2xx, displayName(var2xx))) {
            toast("Soundify", "Invalid Soundify profile");
         } else {
            toast("Soundify", "Loaded profile: " + var2xx.getFileName());
            if (var0 != null) {
               var0.run();
            }
         }
      }));
      var2.thenAccept(var4);
   }

   private static void toast(String var0, String var1) {
      ConfigToast.show(var0, var1);
   }

   static {

      GsonBuilder var0 = new GsonBuilder();
      GSON = var0.setPrettyPrinting().disableHtmlEscaping().create();
   }

   private static int ordxdapuukwaujsw(int var0, int var1) {
      return var0 ^ var1;
   }

   private static Path profilePath(String var0) {
      return PROFILE_DIRECTORY.resolve(var0 + ".json");
   }

   public static void export(Runnable var0) {
      Minecraft var1 = Minecraft.getInstance();
      CompletableFuture var2 = CompletableFuture.supplyAsync(() -> chooseExportFile(var1.gameDirectory.toPath(), "soundify-profile"));
      Consumer<Optional<Path>> var4 = var2x -> var2x.ifPresent(var2xx -> var1.execute(() -> {
         Path var2xxx = ensureJsonExtension(var2xx);
         String var3 = displayName(var2xxx);
         if (var3.isBlank()) {
            var3 = "soundify-profile";
         }

         if (save(var3) && writeProfile(var2xxx)) {
            toast("Soundify", "Exported profile: " + var2xxx.getFileName());
            if (var0 != null) {
               var0.run();
            }
         } else {
            toast("Soundify", "Failed to export profile");
         }
      }));
      var2.thenAccept(var4);
   }

   public static List<String> list() {
      if (!Files.isDirectory(PROFILE_DIRECTORY)) return List.of();
      try (var paths = Files.list(PROFILE_DIRECTORY)) {
         return paths.filter(Files::isRegularFile)
            .filter(path -> path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".json"))
            .map(ConfigProfileActions::displayName).sorted(String.CASE_INSENSITIVE_ORDER).toList();
      } catch (Exception error) {
         SoundifyReborn.LOGGER.warn("Failed to list Soundify profiles", error);
         return List.of();
      }
   }

   private static String displayName(Path var0) {
      String var1 = var0.getFileName().toString();
      int var2;
      if (var1.toLowerCase(Locale.ROOT).endsWith(".json")) {
         var2 = var1.length() - 5;
      } else {
         var2 = var1.length();
      }

      return sanitize(var1.substring(0, var2));
   }

   private static String sanitize(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.trim().replaceAll("[\\x00-\\x1F<>:\"/\\\\|?*]+", "_").replaceAll("[. ]+$", "").replaceAll("_+", "_");
      if (!var1.equals(".") && !var1.equals("..")) {
         String var2;
         if (var1.length() > 48) {
            var2 = var1.substring(0, 48);
         } else {
            var2 = var1;
         }

         return var2;
      } else {
         return "";
      }
   }

   private static Optional<Path> chooseImportFile(Path var0) {
      return FileDialogs.chooseJsonFile("Import Soundify profile", var0);
   }

   public static void export(String var0, Runnable var1) {
      String var2 = sanitize(var0);
      if (var2.isBlank()) {
         toast("Soundify", "Enter a profile name first");
      } else {
         Minecraft var3 = Minecraft.getInstance();
         CompletableFuture var4 = CompletableFuture.supplyAsync(() -> chooseExportFile(var3.gameDirectory.toPath(), var2));
         Consumer<Optional<Path>> var6 = var3x -> var3x.ifPresent(var3xx -> var3.execute(() -> {
            Path var3xxx = ensureJsonExtension(var3xx);
            if (save(var2) && writeProfile(var3xxx)) {
               toast("Soundify", "Exported profile: " + var3xxx.getFileName());
               if (var1 != null) {
                  var1.run();
               }
            } else {
               toast("Soundify", "Failed to export profile");
            }
         }));
         var4.thenAccept(var6);
      }
   }

   public static void importProfile(Runnable var0) {
      Minecraft var1 = Minecraft.getInstance();
      CompletableFuture var2 = CompletableFuture.supplyAsync(() -> chooseImportFile(var1.gameDirectory.toPath()));
      Consumer<Optional<Path>> var4 = var2x -> var2x.ifPresent(var2xx -> var1.execute(() -> {
         String var2xxx = importFile(var2xx);
         if (var2xxx.isBlank()) {
            toast("Soundify", "Invalid Soundify profile");
         } else {
            toast("Soundify", "Imported profile: " + var2xxx);
            if (var0 != null) {
               var0.run();
            }
         }
      }));
      var2.thenAccept(var4);
   }

   private static boolean loadFile(Path path, String name) {
      if (!Files.isRegularFile(path)) return false;
      try (var reader = Files.newBufferedReader(path)) {
         var config = GSON.fromJson(reader, com.soundify.config.SoundifyConfig.class);
         if (config == null) return false;
         com.soundify.config.SoundifyConfig.apply(config);
         com.soundify.config.SoundifyConfig.get().setActiveProfileName(name);
         com.soundify.config.ConfigStore.save();
         return true;
      } catch (Exception error) {
         SoundifyReborn.LOGGER.warn("Failed to load Soundify profile {}", path, error);
         return false;
      }
   }

   private static Optional<Path> chooseExportFile(Path var0, String var1) {
      return FileDialogs.saveJsonFile("Save Soundify profile", var0.resolve(var1 + ".json"));
   }

   private static Path ensureJsonExtension(Path var0) {
      String var1 = var0.getFileName().toString();
      if (var1.toLowerCase(Locale.ROOT).endsWith(".json")) {
         return var0;
      }

      Path var2 = var0.getParent();
      Path var3 = Path.of(var1 + ".json");
      Path var4;
      if (var2 == null) {
         var4 = var3;
      } else {
         var4 = var2.resolve(var3);
      }

      return var4;
   }

   private static String uniqueProfileName(String var0) {
      int var9 = 23143306;
      var9 = 1768146314;
      var9 = 956703880;
      int var1 = 2;
      String var6 = var0;
      var9 = 678649572;

      label23:
      while (true) {
         Path var2 = profilePath(var6);
         LinkOption[] var5 = new LinkOption[0];
         boolean var3 = Files.exists(var2, var5);
         if (!var3) {
            var9 = ordxdapuukwaujsw(var9, 132832128);
            return var6;
         }

         var9 = 745335088 ^ var9;
         String var4 = var0 + "_" + var1;
         var6 = var4;
         var9 = 1012048598 ^ var9;
         var1++;

         while (true) {
            switch (ewghpsnuxtikprom.intfxjihstfbuyra(var9)) {
               case 219504894:
                  var9 ^= 272518118;
               case 496450570:
                  continue label23;
               case 1199278857:
                  break;
               case 1349275623:
               default:
                  throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
            }
         }
      }
   }

   private static boolean writeProfile(Path path) {
      try {
         Path parent = path.toAbsolutePath().normalize().getParent();
         if (parent != null) Files.createDirectories(parent);
         try (var writer = Files.newBufferedWriter(path)) {
            GSON.toJson(com.soundify.config.SoundifyConfig.get(), writer);
         }
         return true;
      } catch (Exception error) {
         SoundifyReborn.LOGGER.warn("Failed to export Soundify profile {}", path, error);
         return false;
      }
   }

   public static boolean delete(String var0) {
      try {
         return Files.deleteIfExists(profilePath(sanitize(var0)));
      } catch (Exception var3) {
         SoundifyReborn.LOGGER.warn("Failed to delete Soundify profile {}", var0, var3);
         return false;
      }
   }

   private ConfigProfileActions() {
   }
}
