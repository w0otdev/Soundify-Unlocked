package com.soundify.sound.replacement;

import com.soundify.SoundifyReborn;
import com.soundify.client.SoundifyClientScheduler;
import com.soundify.config.ConfigStore;
import com.soundify.config.SoundifyConfig;
import com.soundify.sound.SoundReloader;
import com.soundify.sound.catalog.CustomSounds;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadPoolExecutor.DiscardOldestPolicy;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import javax.sound.sampled.AudioFormat;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundEventRegistration;
import net.minecraft.client.resources.sounds.Sound.Type;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.client.sounds.JOrbisAudioStream;
import net.minecraft.client.sounds.LoopingAudioStream;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.valueproviders.ConstantFloat;

public final class CustomSoundReplacements {
   private static final String SAVED_CACHE_VERSION = "wav-v2";
   private static final ThreadPoolExecutor PREPARATION_EXECUTOR = new ThreadPoolExecutor(
      1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<>(1), var0 -> {
         Thread var1 = new Thread(var0, "Soundify replacement preparation");
         var1.setDaemon(true);
         return var1;
      }, new DiscardOldestPolicy()
   );
   private static final Pattern INVALID_PATH_CHARS = Pattern.compile("[^a-z0-9/._-]");
   private static final Object DYNAMIC_SOUND_CACHE_LOCK = new Object();
   private static final Map<String, String> REPLACEMENT_EVENT_SOUND_IDS = new LinkedHashMap<>();
   private static final Map<CustomSoundReplacements.DynamicSoundCacheKey, CustomSoundReplacements.DynamicSoundCacheEntry> DYNAMIC_SOUND_EVENT_CACHE = new ConcurrentHashMap<>();
   private static final String CUSTOM_SOUND_LIBRARY_ROOT = "custom_sound_library";
   private static final AtomicLong DYNAMIC_SOUND_CACHE_GENERATION = new AtomicLong();
   private static final Map<Identifier, Path> EXTERNAL_STREAM_PATHS = new ConcurrentHashMap<>();
   private static final Set<Identifier> EXTERNAL_SOUND_LOCATIONS = Collections.newSetFromMap(new ConcurrentHashMap<>());
   private static final Path TRIMMED_CACHE_DIRECTORY = trimmedCacheDirectory();
   private static final PreparedSoundEventLookup PREPARED_EVENTS = new PreparedSoundEventLookup();
   private static final Map<String, SoundEvent> REPLACEMENT_EVENTS = new LinkedHashMap<>();
   private static volatile CustomSoundReplacements.PreviewReplacement previewReplacement;
   private static final Map<Identifier, CustomSoundReplacements.AudioPreview> MEMORY_PREVIEW_STREAMS = new ConcurrentHashMap<>();
   private static final ReplacementFileCatalog FILE_CATALOG = new ReplacementFileCatalog();
   private static volatile Map<String, SoundEvent> ACTIVE_REPLACEMENT_EVENTS = Map.of();
   private static final Set<Identifier> PREPARED_PREVIEW_SOUND_LOCATIONS = Collections.newSetFromMap(new ConcurrentHashMap<>());
   private static final PackResources PACK_RESOURCES = new CustomSoundReplacements.ReplacementPackResources();
   private static final Pattern INVALID_SEGMENT_CHARS = Pattern.compile("[^a-z0-9._-]");
   private static final AtomicLong MEMORY_PREVIEW_IDS = new AtomicLong();
   private static final Object TRIMMED_CACHE_LOCK = new Object();
   private static final int DYNAMIC_SOUND_CACHE_LIMIT = 1024;
   private static final String SAVED_CACHE_SUFFIX = ".trim.wav";
   private static final String REPLACEMENT_EVENT_ROOT = "custom_replacement_events";
   private static final String PACK_ID = "echonix-custom-replacements";
   private static final Path SAVED_CACHE_DIRECTORY = TRIMMED_CACHE_DIRECTORY.resolve("saved");
   private static final String VIRTUAL_SOUND_ROOT = "custom_replacements";
   private static final String PREVIEW_SOUND_ROOT = "custom_replacement_preview";

   public static List<Identifier> previewSoundLocations(String var0, Path var1) {
      if (canReplace(var0) && var1 != null) {
         var var2 = cachedSoundFiles(var1);
         return locationsForFiles(var0, "custom_replacement_preview", var2);
      } else {
         return List.of();
      }
   }

   private static void registerCustomSoundLibrary(Map<Identifier, Resource> var0) {
      for (Entry var2 : ConfigStore.settings().customSoundFolders().entrySet()) {
         try {
            Path var3 = Path.of((String)var2.getValue());
            var var4 = cachedSoundFiles(var3);
            var var5 = locationsForFiles((String)var2.getKey(), "custom_sound_library", var4);

            for (int var6 = 0; var6 < var4.size(); var6++) {
               registerSoundResource(var0, (Identifier)var5.get(var6), (Path)var4.get(var6));
            }
         } catch (InvalidPathException var7) {
         }
      }
   }

   public static Path materializeTrimmedAudio(Path var0, float var1, float var2, float var3, float var4) {
      if (var0 == null) {
         return null;
      }

      Path var5 = var0.toAbsolutePath().normalize();
      float var6 = clampProgress(var1);
      float var7 = clampProgress(var2);
      float var8 = clampFadeSeconds(var3);
      float var9 = clampFadeSeconds(var4);
      Path var10 = savedTrimmedPath(var5);
      synchronized (TRIMMED_CACHE_LOCK) {
         cleanupLegacySavedCaches();
         if (var6 <= 0.0F && var7 >= 1.0F && var8 <= 0.0F && var9 <= 0.0F) {
            try {
               Files.deleteIfExists(var10);
            } catch (IOException var14) {
            }

            return var5;
         } else {
            return renderTrimmedAudio(var5, var6, var7, var8, var9, var10);
         }
      }
   }

   private static AudioStream openRawExternalStream(Path var0) throws IOException {
      return isOggFile(var0) ? new JOrbisAudioStream(Files.newInputStream(var0)) : new FileAudioStream(var0);
   }

   public static Path externalStreamPath(Identifier var0) {
      return EXTERNAL_STREAM_PATHS.get(var0);
   }

   public static WeighedSoundEvents dynamicSoundEvents(Identifier var0) {
      return resourceGateOpen() ? PREPARED_EVENTS.get(var0) : null;
   }

   private static List<Sound> originalSounds(CustomSounds.SoundEntry var0) {
      if (var0 == null) {
         return List.of();
      }

      var var1 = var0.sounds();
      if (var1.isEmpty()) {
         return var0.soundPath().isBlank()
            ? List.of()
            : List.of(
               new Sound(
                  parseSoundLocation(var0.soundPath(), var0.defaultVariantNamespace()),
                  ConstantFloat.of(1.0F),
                  ConstantFloat.of(1.0F),
                  1,
                  Type.FILE,
                  false,
                  false,
                  16
               )
            );
      }

      ArrayList var2 = new ArrayList();

      for (CustomSounds.SoundVariant var4 : var1) {
         var2.add(
            new Sound(
               parseSoundLocation(var4.name(), var0.defaultVariantNamespace()),
               ConstantFloat.of(var4.volume()),
               ConstantFloat.of(var4.pitch()),
               var4.weight(),
               var4.type(),
               var4.stream(),
               var4.preload(),
               var4.attenuationDistance()
            )
         );
      }

      return List.copyOf(var2);
   }

   private static Identifier eventIdentifier(String var0) {
      int var1 = var0.indexOf(58);
      return var1 >= 0
         ? Identifier.fromNamespaceAndPath(var0.substring(0, var1), var0.substring(var1 + 1))
         : Identifier.fromNamespaceAndPath("soundify-reborn", var0);
   }

   private static void registerReplacement(
      String var0, CustomSoundReplacements.ResolvedReplacement var1, Map<Identifier, Resource> var2, BiConsumer<Identifier, SoundEventRegistration> var3
   ) {
      if (canReplace(var0)) {
         var var4 = var1.files();
         if (!var4.isEmpty()) {
            SoundifyReborn.LOGGER.info("Replacing sound '{}' with {} custom sound file(s) from {}", new Object[]{var0, var4.size(), var1.folderValue()});
            ArrayList var5 = new ArrayList();
            String var6 = sanitizePath(var0);

            for (int var7 = 0; var7 < var4.size(); var7++) {
               Path var8 = (Path)var4.get(var7);
               Identifier var9 = Identifier.fromNamespaceAndPath("soundify-reborn", "custom_replacements/" + var6 + "/" + soundName(var7, var8));
               registerSoundResource(var2, var9, var8);
               var5.add(new Sound(var9, ConstantFloat.of(1.0F), ConstantFloat.of(1.0F), 1, Type.FILE, shouldStream(var9), false, 16));
            }

            var3.accept(eventIdentifier(var0), new SoundEventRegistration(var5, true, null));
            var3.accept(replacementEventId(var0), new SoundEventRegistration(var5, true, null));
         }
      }
   }

   public static void clearPreviewReplacement(String var0) {
      CustomSoundReplacements.PreviewReplacement var1 = previewReplacement;
      if (var1 == null || var1.soundId().equals(var0)) {
         previewReplacement = null;
         if (var1 != null) {
            invalidateDynamicSoundCache();
         }
      }

      clearPreparedPreviewStreams();
   }

   private CustomSoundReplacements() {
   }

   private static Identifier parseSoundLocation(String var0, String var1) {
      int var2 = var0.indexOf(58);
      return var2 >= 0 ? Identifier.fromNamespaceAndPath(var0.substring(0, var2), var0.substring(var2 + 1)) : Identifier.fromNamespaceAndPath(var1, var0);
   }

   private static Path trimmedAudioPath(Path var0) throws IOException {
      SoundifyConfig.AudioTrim var1 = ConfigStore.settings().customSoundTrim(var0);
      if (var1 == null) {
         return var0;
      }

      Path var2 = savedTrimmedPath(var0);
      return Files.isRegularFile(var2) && fileSize(var2) > 44L && cacheIsAtLeastAsNewAsSource(var2, var0) ? var2 : var0;
   }

   private static boolean isOggFile(Path var0) {
      return var0.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".ogg");
   }

   public static List<Identifier> customSoundLocations(String var0) {
      if (!resourceGateOpen()) {
         return List.of();
      }

      String var1 = ConfigStore.settings().customSoundFolder(var0);
      if (var1.isBlank()) {
         return List.of();
      }

      try {
         return locationsForFiles(var0, "custom_sound_library", cachedSoundFiles(Path.of(var1)));
      } catch (InvalidPathException var2) {
         return List.of();
      }
   }

   private static Path renderTrimmedAudio(Path var0, float var1, float var2, float var3, float var4, Path var5) {
      Path var6 = null;

      try {
         CustomSoundReplacements.AudioPreview var7 = createPlayheadPreview(var0, var1, var2, var3, var4, Math.min(var1, var2));
         if (var7 != null && var7.pcm().length != 0) {
            AudioFormat var8 = var7.format();
            byte[] var9 = var7.pcm();
            int var10 = Math.max(1, var8.getChannels());
            int var11 = Math.max(1, Math.round(var8.getSampleRate()));
            int var12 = var8.getSampleSizeInBits();
            int var13 = var8.getFrameSize();
            ByteBuffer var14 = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
            var14.putInt(1179011410).putInt(36 + var9.length).putInt(1163280727);
            var14.putInt(544501094).putInt(16).putShort((short)1).putShort((short)var10);
            var14.putInt(var11).putInt(var11 * var13).putShort((short)var13).putShort((short)var12).putInt(1635017060).putInt(var9.length);
            Files.createDirectories(var5.getParent());
            var6 = Files.createTempFile(var5.getParent(), "soundify-trim-", ".tmp");

            try (OutputStream var15 = Files.newOutputStream(var6)) {
               var15.write(var14.array());
               var15.write(var9);
            }

            try {
               Files.move(var6, var5, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException var20) {
               Files.move(var6, var5, StandardCopyOption.REPLACE_EXISTING);
            }

            return var5;
         } else {
            return null;
         }
      } catch (IOException | RuntimeException var22) {
         if (var6 != null) {
            try {
               Files.deleteIfExists(var6);
            } catch (IOException var18) {
            }
         }

         SoundifyReborn.LOGGER.warn("Unable to save edited audio '{}': {}", var0, var22.getMessage());
         return null;
      }
   }

   public static void setPreviewReplacement(String var0, Path var1) {
      CustomSoundReplacements.PreviewReplacement var2 = previewReplacement;
      if (canReplace(var0) && var1 != null) {
         CustomSoundReplacements.PreviewReplacement var3 = new CustomSoundReplacements.PreviewReplacement(var0, var1.toAbsolutePath().normalize());
         if (!var3.equals(var2)) {
            invalidateDynamicSoundCache();
         }

         previewReplacement = var3;
      } else {
         previewReplacement = null;
         if (var2 != null) {
            invalidateDynamicSoundCache();
         }
      }
   }

   private static Identifier replacementEventId(String var0) {
      return Identifier.fromNamespaceAndPath("soundify-reborn", "custom_replacement_events/" + sanitizePath(var0));
   }

   private static boolean requiresExternalStream(Path var0) {
      String var1 = var0.getFileName().toString().toLowerCase(Locale.ROOT);
      return var1.endsWith(".wav") || var1.endsWith(".mp3");
   }

   private static Map<String, CustomSoundReplacements.ResolvedReplacement> resolveReplacementFolders(Map<String, List<String>> var0) {
      LinkedHashMap var1 = new LinkedHashMap();

      for (Entry var3 : FILE_CATALOG.resolve(var0, CustomSoundReplacements::canReplace).entrySet()) {
         List var4 = (List)var0.get(var3.getKey());
         var1.put((String)var3.getKey(), new CustomSoundReplacements.ResolvedReplacement(String.join(", ", var4), (List<Path>)var3.getValue()));
      }

      return var1;
   }

   private static void registerPreviewReplacement(Map<Identifier, Resource> var0, CustomSoundReplacements.PreviewReplacement var1) {
      if (var1 != null) {
         var var2 = cachedSoundFiles(var1.folder());
         var var3 = locationsForFiles(var1.soundId(), "custom_replacement_preview", var2);

         for (int var4 = 0; var4 < var2.size(); var4++) {
            registerSoundResource(var0, (Identifier)var3.get(var4), (Path)var2.get(var4));
         }
      }
   }

   public static CustomSoundReplacements.AudioWaveform waveform(Path var0, int var1) {
      int var2 = Math.max(8, var1);
      if (var0 == null) {
         return new CustomSoundReplacements.AudioWaveform(new float[var2], 0.0F);
      }

      try {
         CustomSoundReplacements.DecodedPcm var3 = readDecodedPcm(var0);
         AudioFormat var4 = var3.format();
         int var5 = Math.max(1, var4.getFrameSize());
         int var6 = Math.max(1, var4.getChannels());
         int var7 = Math.max(1, var4.getSampleSizeInBits() / 8);
         byte[] var8 = var3.pcm();
         int var9 = var8.length / var5;
         float[] var10 = new float[var2];
         if (var9 == 0) {
            return new CustomSoundReplacements.AudioWaveform(var10, 0.0F);
         }

         ByteBuffer var11 = ByteBuffer.wrap(var8).order(ByteOrder.LITTLE_ENDIAN);

         for (int var12 = 0; var12 < var9; var12++) {
            float var13 = 0.0F;

            for (int var14 = 0; var14 < var6; var14++) {
               int var15 = var12 * var5 + var14 * var7;
               if (var15 + var7 > var8.length) {
                  break;
               }

               float var16;
               if (var7 >= 2) {
                  var16 = Math.abs(var11.getShort(var15) / 32768.0F);
               } else {
                  var16 = Math.abs((Byte.toUnsignedInt(var8[var15]) - 128) / 128.0F);
               }

               var13 = Math.max(var13, var16);
            }

            int var19 = Math.min(var2 - 1, var12 * var2 / var9);
            var10[var19] = Math.max(var10[var19], Math.min(1.0F, var13));
         }

         float var18 = var4.getSampleRate() > 0.0F ? var4.getSampleRate() : 44100.0F;
         return new CustomSoundReplacements.AudioWaveform(var10, var9 / var18);
      } catch (IOException | RuntimeException var17) {
         return new CustomSoundReplacements.AudioWaveform(new float[var2], 0.0F);
      }
   }

   public static List<Identifier> soundLocations(String var0) {
      return !canReplace(var0) ? List.of() : locationsForFiles(var0, "custom_replacements", replacementFiles(var0));
   }

   @Deprecated
   public static Path createTrimmedPreview(Path var0, float var1, float var2, float var3, float var4) {
      return materializeTrimmedAudio(var0, var1, var2, var3, var4);
   }

   public static String volumeSoundId(String var0) {
      String var1 = REPLACEMENT_EVENT_SOUND_IDS.get(var0);
      if (var1 != null) {
         return var1;
      }

      String var2 = soundIdForEventPath(var0);
      return var2 == null ? var0 : var2;
   }

   public static int soundFileCount(Path var0) {
      return FILE_CATALOG.soundFileCount(var0);
   }

   private static Path savedTrimmedPath(Path var0) {
      Path var1 = var0.toAbsolutePath().normalize();
      String var2 = var1 + "|wav-v2";

      try {
         byte[] var3 = MessageDigest.getInstance("SHA-256").digest(var2.getBytes(StandardCharsets.UTF_8));
         StringBuilder var4 = new StringBuilder(var3.length * 2);

         for (byte var8 : var3) {
            var4.append(String.format(Locale.ROOT, "%02x", var8));
         }

         return SAVED_CACHE_DIRECTORY.resolve(var4 + ".trim.wav");
      } catch (NoSuchAlgorithmException var9) {
         return SAVED_CACHE_DIRECTORY.resolve(Integer.toHexString(var2.hashCode()) + ".trim.wav");
      }
   }

   public static boolean resourceGateOpen() {
      return true;
   }

   private static float clampFadeSeconds(float var0) {
      return Float.isFinite(var0) ? Math.max(0.0F, Math.min(5.0F, var0)) : 0.0F;
   }

   private static SoundEventRegistration fallbackRegistration(String var0) {
      CustomSounds.SoundEntry var1 = CustomSounds.entry(var0);
      var var2 = originalSounds(var1);
      return var2.isEmpty() ? new SoundEventRegistration(List.of(), true, null) : new SoundEventRegistration(var2, true, null);
   }

   public static List<Identifier> preparePreviewStreams(String var0, CustomSoundReplacements.AudioPreview var1) {
      if (canReplace(var0) && var1 != null) {
         clearPreparedPreviewStreams();
         Identifier var2 = Identifier.fromNamespaceAndPath("soundify-reborn", "custom_replacement_preview/memory/" + MEMORY_PREVIEW_IDS.incrementAndGet());
         MEMORY_PREVIEW_STREAMS.put(Sound.SOUND_LISTER.idToFile(var2), var1);
         EXTERNAL_SOUND_LOCATIONS.add(var2);
         PREPARED_PREVIEW_SOUND_LOCATIONS.add(var2);
         return List.of(var2);
      } else {
         return List.of();
      }
   }

   private static long fileSize(Path var0) {
      try {
         return Files.size(var0);
      } catch (IOException var1) {
         return 0L;
      }
   }

   private static WeighedSoundEvents dynamicSoundEventsForSources(Identifier var0, Function<String, List<String>> var1) {
      if (resourceGateOpen() && var0 != null) {
         String var2 = soundIdForEvent(var0);
         if (var2 != null && CustomSounds.contains(var2)) {
            List var3 = (List)var1.apply(var2);
            if (var3 != null && !var3.isEmpty()) {
               CustomSoundReplacements.DynamicSoundCacheKey var4 = new CustomSoundReplacements.DynamicSoundCacheKey(
                  var0, var2, String.join("\n", var3), DYNAMIC_SOUND_CACHE_GENERATION.get()
               );
               CustomSoundReplacements.DynamicSoundCacheEntry var5 = DYNAMIC_SOUND_EVENT_CACHE.get(var4);
               if (var5 == null) {
                  synchronized (DYNAMIC_SOUND_CACHE_LOCK) {
                     var5 = DYNAMIC_SOUND_EVENT_CACHE.get(var4);
                     if (var5 == null) {
                        var5 = createDynamicSoundCacheEntry(var0, var2, filesForSources(var3));
                        trimCache(DYNAMIC_SOUND_EVENT_CACHE, 1024);
                        DYNAMIC_SOUND_EVENT_CACHE.put(var4, var5);
                     }
                  }
               }

               return var5.events();
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   @Deprecated
   public static Path createTrimmedPreview(Path var0, float var1, float var2) {
      return materializeTrimmedAudio(var0, var1, var2, 0.0F, 0.0F);
   }

   public static boolean hasSoundFiles(Path var0) {
      return FILE_CATALOG.hasSoundFiles(var0);
   }

   private static void registerFallbackReplacementEvents(BiConsumer<Identifier, SoundEventRegistration> var0) {
      for (String var2 : REPLACEMENT_EVENTS.keySet()) {
         var0.accept(replacementEventId(var2), fallbackRegistration(var2));
      }
   }

   public static AudioStream openExternalStream(Identifier var0, boolean var1) throws IOException {
      CustomSoundReplacements.AudioPreview var2 = MEMORY_PREVIEW_STREAMS.get(var0);
      if (var2 != null) {
         return var2.openStream(var1);
      }

      Path var3 = EXTERNAL_STREAM_PATHS.get(var0);
      if (var3 == null) {
         return null;
      }

      Path var4 = trimmedAudioPath(var3);
      SoundifyConfig.AudioTrim var5 = ConfigStore.settings().customSoundTrim(var3);
      if (var5 != null && var4.equals(var3)) {
         CustomSoundReplacements.AudioPreview var6 = createPlayheadPreview(var3, var5.start, var5.end, var5.fadeIn, var5.fadeOut, var5.start);
         if (var6 == null) {
            throw new IOException("Unable to prepare edited sound: " + var3);
         } else {
            return var6.openStream(var1);
         }
      } else if (var1) {
         return isOggFile(var4)
            ? new LoopingAudioStream(JOrbisAudioStream::new, Files.newInputStream(var4))
            : new LoopingAudioStream(var1x -> new FileAudioStream(var4), InputStream.nullInputStream());
      } else {
         return openRawExternalStream(var4);
      }
   }

   public static CustomSoundReplacements.AudioPreview createPlayheadPreview(Path var0, float var1, float var2, float var3, float var4, float var5) {
      if (var0 == null) {
         return null;
      }

      try {
         CustomSoundReplacements.DecodedPcm var6 = readDecodedPcm(var0);
         AudioFormat var7 = var6.format();
         int var8 = Math.max(1, var7.getFrameSize());
         int var9 = var6.pcm().length / var8;
         if (var9 == 0) {
            return null;
         }

         float var10 = Math.min(clampProgress(var1), clampProgress(var2));
         float var11 = Math.max(clampProgress(var1), clampProgress(var2));
         float var12 = Math.max(var10, Math.min(var11, clampProgress(var5)));
         int var13 = Math.min(var9 - 1, Math.round(var9 * var10));
         int var14 = Math.max(var13 + 1, Math.min(var9, Math.round(var9 * var11)));
         byte[] var15 = Arrays.copyOfRange(var6.pcm(), var13 * var8, var14 * var8);
         applyFades(
            var15,
            var8,
            Math.max(1, var7.getChannels()),
            var7.getSampleSizeInBits(),
            Math.max(1, Math.round(var7.getSampleRate())),
            clampFadeSeconds(var3),
            clampFadeSeconds(var4)
         );
         int var16 = Math.max(var13, Math.min(var14, Math.round(var9 * var12)));
         byte[] var17 = var16 == var13 ? var15 : Arrays.copyOfRange(var15, (var16 - var13) * var8, var15.length);
         return new CustomSoundReplacements.AudioPreview(var7, var17);
      } catch (IOException | RuntimeException var18) {
         SoundifyReborn.LOGGER.warn("Unable to prepare audio preview '{}': {}", var0, var18.getMessage());
         return null;
      }
   }

   private static List<Path> filesForSources(List<String> var0) {
      return FILE_CATALOG.filesForSources(var0);
   }

   private static void refreshActiveReplacementEvents() {
      if (!resourceGateOpen()) {
         ACTIVE_REPLACEMENT_EVENTS = Map.of();
      } else {
         refreshActiveReplacementEvents(ConfigStore.settings().replacementSources());
      }
   }

   private static void invalidateDynamicSoundCache() {
      synchronized (DYNAMIC_SOUND_CACHE_LOCK) {
         PREPARED_EVENTS.invalidate();
         DYNAMIC_SOUND_CACHE_GENERATION.incrementAndGet();
         DYNAMIC_SOUND_EVENT_CACHE.clear();
         FILE_CATALOG.invalidate();
      }

      SoundifyClientScheduler.cancel("soundify-replacement-prepare");
   }

   private static List<Identifier> locationsForFiles(String var0, String var1, List<Path> var2) {
      String var3 = sanitizePath(var0);
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < var2.size(); var5++) {
         var4.add(Identifier.fromNamespaceAndPath("soundify-reborn", var1 + "/" + var3 + "/" + soundName(var5, (Path)var2.get(var5))));
      }

      return List.copyOf(var4);
   }

   public static void initialize() {
      if (REPLACEMENT_EVENTS.isEmpty()) {
         for (String var1 : CustomSounds.registeredIds()) {
            Identifier var2 = replacementEventId(var1);
            SoundEvent var3 = Registry.register(BuiltInRegistries.SOUND_EVENT, var2, SoundEvent.createVariableRangeEvent(var2));
            REPLACEMENT_EVENTS.put(var1, var3);
            REPLACEMENT_EVENT_SOUND_IDS.put(var2.getPath(), var1);
         }
      }
   }

   public static boolean dynamicLookupMayMatch(Identifier var0) {
      return !PREPARED_EVENTS.isEmpty() && PREPARED_EVENTS.get(var0) != null;
   }

   public static String supportedSoundFileDescription() {
      return FILE_CATALOG.supportedSoundFileDescription();
   }

   private static String soundName(int var0, Path var1) {
      String var2 = var1.getFileName().toString();
      int var3 = var2.lastIndexOf(46);
      String var4 = var3 > 0 ? var2.substring(0, var3) : var2;
      return String.format(Locale.ROOT, "%03d_%s", var0 + 1, sanitizeSegment(var4));
   }

   public static void applyTo(Map<Identifier, Resource> var0, BiConsumer<Identifier, SoundEventRegistration> var1) {
      invalidateDynamicSoundCache();
      EXTERNAL_STREAM_PATHS.clear();
      MEMORY_PREVIEW_STREAMS.clear();
      EXTERNAL_SOUND_LOCATIONS.clear();
      PREPARED_PREVIEW_SOUND_LOCATIONS.clear();
      if (!resourceGateOpen()) {
         ACTIVE_REPLACEMENT_EVENTS = Map.of();
      } else {
         var var2 = resolveReplacementFolders(ConfigStore.settings().replacementSources());
         refreshActiveReplacementEvents(var2.keySet());
         CustomSoundReplacements.PreviewReplacement var3 = previewReplacement;
         registerFallbackReplacementEvents(var1);
         if (!var2.isEmpty() || var3 != null) {
            for (Entry var5 : var2.entrySet()) {
               registerReplacement((String)var5.getKey(), (CustomSoundReplacements.ResolvedReplacement)var5.getValue(), var0, var1);
            }

            if (!var2.isEmpty()) {
               registerCustomSoundLibrary(var0);
            }

            registerPreviewReplacement(var0, var3);
            publishPreparedEvents(PREPARED_EVENTS.generation(), var2);
         }
      }
   }

   public static void releasePreviewStreams() {
      clearPreparedPreviewStreams();
   }

   public static List<Path> soundFiles(Path var0) {
      return cachedSoundFiles(var0);
   }

   public static void invalidateReplacementCache() {
      invalidateDynamicSoundCache();
      long var0 = PREPARED_EVENTS.generation();
      SoundifyClientScheduler.schedule("soundify-replacement-prepare", 1, () -> {
         var var2 = Map.copyOf(ConfigStore.settings().replacementSources());
         PREPARATION_EXECUTOR.execute(() -> {
            if (var0 == PREPARED_EVENTS.generation() && resourceGateOpen()) {
               try {
                  publishPreparedEvents(var0, resolveReplacementFolders(var2));
               } catch (RuntimeException var4) {
                  SoundifyReborn.LOGGER.warn("Unable to prepare sound replacements", var4);
               }
            }
         });
      });
   }

   private static List<Identifier> preparePreviewFiles(String var0, List<Path> var1) {
      clearPreparedPreviewStreams();
      var var2 = locationsForFiles(var0, "custom_replacement_preview", var1);

      for (int var3 = 0; var3 < var1.size(); var3++) {
         registerExternalStream((Identifier)var2.get(var3), (Path)var1.get(var3));
         PREPARED_PREVIEW_SOUND_LOCATIONS.add((Identifier)var2.get(var3));
      }

      return var2;
   }

   private static String sanitizeSegment(String var0) {
      String var1 = INVALID_SEGMENT_CHARS.matcher(var0.toLowerCase(Locale.ROOT)).replaceAll("_");
      var1 = var1.replaceAll("_+", "_");
      return var1.isBlank() ? "sound" : var1;
   }

   private static CustomSoundReplacements.DynamicSoundCacheEntry createDynamicSoundCacheEntry(Identifier var0, String var1, List<Path> var2) {
      if (var2.isEmpty()) {
         return new CustomSoundReplacements.DynamicSoundCacheEntry(null);
      }

      WeighedSoundEvents var3 = new WeighedSoundEvents(var0, null);
      var var4 = locationsForFiles(var1, "custom_replacements", var2);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         Identifier var6 = (Identifier)var4.get(var5);
         registerExternalStream(var6, (Path)var2.get(var5));
         var3.addSound(new Sound(var6, ConstantFloat.of(1.0F), ConstantFloat.of(1.0F), 1, Type.FILE, true, false, 16));
      }

      return new CustomSoundReplacements.DynamicSoundCacheEntry(var3);
   }

   private static CustomSoundReplacements.DecodedPcm readDecodedPcm(Path var0) throws IOException {
      try (AudioStream var1 = openRawExternalStream(var0)) {
         AudioFormat var2 = var1.getFormat();
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();

         ByteBuffer var4;
         while ((var4 = var1.read(16384)) != null && var4.hasRemaining()) {
            byte[] var5 = new byte[var4.remaining()];
            var4.get(var5);
            var3.write(var5);
         }

         return new CustomSoundReplacements.DecodedPcm(var2, var3.toByteArray());
      }
   }

   private static String sanitizePath(String var0) {
      String var1 = INVALID_PATH_CHARS.matcher(var0.toLowerCase(Locale.ROOT)).replaceAll("_");
      var1 = var1.replaceAll("_+", "_");
      return var1.isBlank() ? "sound" : var1;
   }

   public static boolean canReplace(String var0) {
      return resourceGateOpen() && CustomSounds.contains(var0);
   }

   private static String sourceFingerprint(Path var0) {
      try {
         return Files.size(var0) + ":" + Files.getLastModifiedTime(var0).toMillis();
      } catch (IOException var1) {
         return "missing";
      }
   }

   public static boolean shouldStream(Identifier var0) {
      return EXTERNAL_SOUND_LOCATIONS.contains(var0);
   }

   public static boolean hasExternalStream(Identifier var0) {
      return MEMORY_PREVIEW_STREAMS.containsKey(var0) || EXTERNAL_STREAM_PATHS.containsKey(var0);
   }

   private static void publishPreparedEvents(long var0, Map<String, CustomSoundReplacements.ResolvedReplacement> var2) {
      synchronized (DYNAMIC_SOUND_CACHE_LOCK) {
         if (var0 == PREPARED_EVENTS.generation()) {
            LinkedHashMap var4 = new LinkedHashMap();

            for (Entry var6 : var2.entrySet()) {
               String var7 = (String)var6.getKey();
               Identifier var8 = eventIdentifier(var7);
               WeighedSoundEvents var9 = createDynamicSoundCacheEntry(var8, var7, ((CustomSoundReplacements.ResolvedReplacement)var6.getValue()).files())
                  .events();
               if (var9 != null) {
                  var4.put(var8, var9);
                  var4.put(replacementEventId(var7), var9);
               }
            }

            PREPARED_EVENTS.publish(var0, var4);
            refreshActiveReplacementEvents(var2.keySet());
         }
      }
   }

   public static List<Identifier> preparePreviewStreams(String var0, Path var1) {
      if (canReplace(var0) && var1 != null) {
         clearPreparedPreviewStreams();
         return preparePreviewFiles(var0, cachedSoundFiles(var1));
      } else {
         return List.of();
      }
   }

   public static String volumeSoundId(Identifier var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = REPLACEMENT_EVENT_SOUND_IDS.get(var0.getPath());
      if (var1 != null) {
         return var1;
      }

      String var2 = var0.toString();
      return CustomSounds.contains(var2) ? CustomSounds.normalizeId(var2) : var2;
   }

   private static String soundIdForEventPath(String var0) {
      String var1 = REPLACEMENT_EVENT_SOUND_IDS.get(var0);
      if (var1 != null) {
         return var1;
      }

      if (CustomSounds.contains(var0)) {
         return CustomSounds.normalizeId(var0);
      }

      String var2 = "minecraft:" + var0;
      return CustomSounds.contains(var2) ? var2 : null;
   }

   private static boolean cacheIsAtLeastAsNewAsSource(Path var0, Path var1) {
      try {
         return Files.getLastModifiedTime(var0).toMillis() >= Files.getLastModifiedTime(var1).toMillis();
      } catch (IOException var2) {
         return false;
      }
   }

   private static float clampProgress(float var0) {
      return Float.isFinite(var0) ? Math.max(0.0F, Math.min(1.0F, var0)) : 0.0F;
   }

   public static int supportedExtensionFileCount(Path var0) {
      return FILE_CATALOG.supportedExtensionFileCount(var0);
   }

   private static String soundIdForEvent(Identifier var0) {
      String var1 = REPLACEMENT_EVENT_SOUND_IDS.get(var0.getPath());
      if (var1 != null) {
         return var1;
      } else {
         String var2 = var0.toString();
         if (CustomSounds.contains(var2)) {
            return CustomSounds.normalizeId(var2);
         } else {
            return "soundify-reborn".equals(var0.getNamespace()) && CustomSounds.contains(var0.getPath()) ? CustomSounds.normalizeId(var0.getPath()) : null;
         }
      }
   }

   public static List<Path> replacementFiles(String var0) {
      return filesForSources(SoundifyConfig.get().getReplacementSources(var0));
   }

   private static void refreshActiveReplacementEvents(Iterable<String> var0) {
      LinkedHashMap var1 = new LinkedHashMap();

      for (String var3 : var0) {
         SoundEvent var4 = REPLACEMENT_EVENTS.get(var3);
         if (var4 != null && CustomSounds.contains(var3)) {
            var1.put(var3, var4);
         }
      }

      ACTIVE_REPLACEMENT_EVENTS = Map.copyOf(var1);
   }

   private static void registerExternalStream(Identifier var0, Path var1) {
      EXTERNAL_SOUND_LOCATIONS.add(var0);
      EXTERNAL_STREAM_PATHS.put(Sound.SOUND_LISTER.idToFile(var0), var1);
   }

   private static <K, V> void trimCache(Map<K, V> var0, int var1) {
      while (var0.size() >= var1) {
         Object var2 = var0.keySet().stream().findFirst().orElse(null);
         if (var2 == null) {
            return;
         }

         var0.remove(var2);
      }
   }

   private static void clearPreparedPreviewStreams() {
      for (Identifier var1 : PREPARED_PREVIEW_SOUND_LOCATIONS) {
         EXTERNAL_SOUND_LOCATIONS.remove(var1);
         EXTERNAL_STREAM_PATHS.remove(Sound.SOUND_LISTER.idToFile(var1));
         MEMORY_PREVIEW_STREAMS.remove(Sound.SOUND_LISTER.idToFile(var1));
      }

      PREPARED_PREVIEW_SOUND_LOCATIONS.clear();
   }

   private static void cleanupLegacySavedCaches() {
      try {
         if (!Files.isDirectory(SAVED_CACHE_DIRECTORY)) {
            return;
         }

         try (var var0 = Files.list(SAVED_CACHE_DIRECTORY)) {
            var0.filter(var0x -> Files.isRegularFile(var0x))
               .filter(var0x -> var0x.getFileName().toString().endsWith(".wav"))
               .filter(var0x -> !var0x.getFileName().toString().endsWith(".trim.wav"))
               .forEach(var0x -> {
                  try {
                     Files.deleteIfExists(var0x);
                  } catch (IOException var1) {
                  }
               });
         }
      } catch (IOException var5) {
      }
   }

   private static void applyFades(byte[] var0, int var1, int var2, int var3, int var4, float var5, float var6) {
      if (var0.length != 0 && (!(var5 <= 0.0F) || !(var6 <= 0.0F))) {
         int var7 = var0.length / Math.max(1, var1);
         int var8 = Math.min(var7, Math.round(var5 * var4));
         int var9 = Math.min(var7, Math.round(var6 * var4));
         if (var3 == 8 || var3 == 16) {
            int var10 = var3 / 8;
            if (var1 >= var2 * var10) {
               for (int var11 = 0; var11 < var7; var11++) {
                  float var12 = 1.0F;
                  if (var8 > 0 && var11 < var8) {
                     var12 *= (float)var11 / var8;
                  }

                  int var13 = var7 - 1 - var11;
                  if (var9 > 0 && var13 < var9) {
                     var12 *= (float)var13 / var9;
                  }

                  if (!(var12 >= 0.99999F)) {
                     int var14 = var11 * var1;

                     for (int var15 = 0; var15 < var2; var15++) {
                        int var16 = var14 + var15 * var10;
                        if (var10 == 2) {
                           short var17 = (short)(var0[var16] & 0xFF | var0[var16 + 1] << 8);
                           int var18 = Math.max(-32768, Math.min(32767, Math.round(var17 * var12)));
                           var0[var16] = (byte)var18;
                           var0[var16 + 1] = (byte)(var18 >> 8);
                        } else {
                           int var19 = Byte.toUnsignedInt(var0[var16]) - 128;
                           int var20 = Math.max(-128, Math.min(127, Math.round(var19 * var12)));
                           var0[var16] = (byte)(var20 + 128);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void refreshActiveReplacementEvents(Map<String, List<String>> var0) {
      refreshActiveReplacementEvents(resolveReplacementFolders(var0).keySet());
   }

   private static void registerSoundResource(Map<Identifier, Resource> var0, Identifier var1, Path var2) {
      Identifier var3 = Sound.SOUND_LISTER.idToFile(var1);
      var0.put(var3, new Resource(PACK_RESOURCES, IoSupplier.create(var2)));
      if (requiresExternalStream(var2) || ConfigStore.settings().customSoundTrim(var2) != null) {
         registerExternalStream(var1, var2);
      }
   }

   private static Path trimmedCacheDirectory() {
      try {
         Path var0 = FabricLoader.getInstance().getConfigDir();
         if (var0 != null) {
            return var0.resolve("soundify-reborn").resolve("trimmed-audio");
         }
      } catch (RuntimeException var1) {
      }

      return Path.of(System.getProperty("java.io.tmpdir", "."), "soundify-reborn", "trimmed-audio");
   }

   public static List<Identifier> prepareSelectedPreviewStreams(String var0) {
      return !canReplace(var0) ? List.of() : preparePreviewFiles(var0, replacementFiles(var0));
   }

   public static CompletableFuture<Void> reloadResources() {
      invalidateDynamicSoundCache();
      refreshActiveReplacementEvents();
      return SoundReloader.reloadSounds();
   }

   private static List<Path> cachedSoundFiles(Path var0) {
      return FILE_CATALOG.files(var0);
   }

   public static SoundEvent eventFor(String var0) {
      return !resourceGateOpen() ? null : ACTIVE_REPLACEMENT_EVENTS.get(var0);
   }

   static WeighedSoundEvents dynamicSoundEvents(Identifier var0, Function<String, String> var1) {
      return dynamicSoundEventsForSources(var0, var1x -> {
         String var2 = (String)var1.apply(var1x);
         return var2 != null && !var2.isBlank() ? List.of(var2) : List.of();
      });
   }

   public record AudioPreview(AudioFormat format, byte[] pcm) {
      public AudioStream openStream(boolean var1) {
         return new MemoryAudioStream(this.format, this.pcm, var1);
      }
   }

   public record AudioWaveform(float[] peaks, float durationSeconds) {
   }

   private record DecodedPcm(AudioFormat format, byte[] pcm) {
   }

   private record DynamicSoundCacheEntry(WeighedSoundEvents events) {
   }

   private record DynamicSoundCacheKey(Identifier eventId, String soundId, String folder, long generation) {
   }

   private record PreviewReplacement(String soundId, Path folder) {
   }

   private static final class ReplacementPackResources implements PackResources {
      private final PackLocationInfo location = new PackLocationInfo(
         "echonix-custom-replacements", Component.literal("Soundify Custom Replacements"), PackSource.BUILT_IN, Optional.empty()
      );

      @Override
      public <T> T getMetadataSection(MetadataSectionType<T> var1) {
         return null;
      }

      @Override
      public Set<String> getNamespaces(PackType var1) {
         return Set.of("soundify-reborn");
      }

      @Override
      public PackLocationInfo location() {
         return this.location;
      }

      @Override
      public void listResources(PackType var1, String var2, String var3, ResourceOutput var4) {
      }

      @Override
      public IoSupplier<InputStream> getResource(PackType var1, Identifier var2) {
         return null;
      }

      @Override
      public IoSupplier<InputStream> getRootResource(String... var1) {
         return null;
      }

      @Override
      public void close() {
      }
   }

   private record ResolvedReplacement(String folderValue, List<Path> files) {
   }
}
