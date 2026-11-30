package com.soundify.ui.config;

import com.soundify.sound.catalog.CustomSounds;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.sounds.SoundEvent;

public final class ConfigSoundCatalog {
   private final List<ConfigSoundCategory> categories;
   static final String ALL_SOUNDS_ID = "__all_sounds__";
   private static String nbrovgrzse = ByteBuffer.wrap(rgplgxddlnkkwhq()).asCharBuffer().toString();

   private static String normalizeKey(String var0, String var1) {
      if (var0 != null && !var0.isBlank()) {
         var1 = var0.trim();
      }

      return var1;
   }

   private static boolean isVanillaPrefix(String var0) {
      byte var1;
      if (!"entity".equals(var0) && !"block".equals(var0) && !"weather".equals(var0) && !"item".equals(var0) && !"ui".equals(var0) && !"player".equals(var0)) {
         var1 = 0;
      } else {
         var1 = 1;
      }

      return (var1 != 0);
   }

   private static byte[] nfpoojsvsuuowuf() {
      return new byte[]{0, 0, 0, 0, 0, 0, 0, 0};
   }

   private static byte[] eqoxjzyrrsymjgn() {
      return new byte[]{0, 0, 0, 10, 0, 0, 0, 0};
   }

   public List<ConfigSoundCategory> categories() {
      return this.categories;
   }

   private static byte[] dcvmmhogrqqcnkh() {
      return new byte[]{0, 0, 0, 14, 0, 0, 0, 10};
   }

   private static int xeningfkcxijybar(int var0, int var1) {
      return var1 ^ var0;
   }

   private static byte[] rgplgxddlnkkwhq() {
      return new byte[]{
         49,
         121,
         55,
         89,
         52,
         89,
         50,
         16,
         52,
         99,
         49,
         87,
         55,
         64,
         52,
         91,
         50,
         84,
         52,
         67,
         49,
         103,
         55,
         106,
         52,
         84,
         50,
         92,
         52,
         92,
         49,
         103,
         55,
         70,
         52,
         90,
         50,
         69,
         52,
         94,
         49,
         92,
         55,
         70,
         52,
         106,
         50,
         111,
         49,
         22,
         49,
         68,
         50,
         86,
         52,
         92,
         48,
         89,
         50,
         93,
         49,
         90,
         50,
         93,
         52,
         84,
         55,
         91,
         57,
         88,
         55,
         86,
         54,
         92,
         48,
         84,
         54,
         75,
         49,
         86,
         56,
         80,
         57,
         68,
         55,
         105,
         56,
         81,
         56,
         94,
         52,
         94,
         54,
         81,
         55,
         83,
         49,
         91,
         52,
         66,
         55,
         95,
         56,
         82,
         57,
         75,
         53,
         90,
         51,
         71,
         48,
         67,
         57,
         71,
         56,
         90,
         57,
         94,
         50,
         111,
         48,
         88,
         51,
         84,
         53,
         85,
         51,
         109,
         48,
         67,
         57,
         92,
         56,
         64,
         57,
         93,
         50,
         84,
         48,
         74,
         49,
         91,
         52,
         70,
         56,
         84,
         53,
         89,
         49,
         69,
         56,
         90,
         51,
         86,
         55,
         72,
         57,
         84,
         49,
         71,
         49,
         84,
         54,
         89,
         57,
         71,
         57,
         92,
         50,
         64,
         49,
         94,
         54,
         89,
         57,
         92,
         57,
         80,
         50,
         92,
         49,
         69,
         50,
         80,
         52,
         64,
         54,
         94,
         53,
         87,
         50,
         66,
         55,
         91,
         51,
         92,
         51,
         71,
         53,
         80,
         57,
         95,
         49,
         71,
         49,
         93,
         57,
         65,
         53,
         64,
         49,
         65,
         50,
         84,
         50,
         87,
         51,
         76,
         57,
         87,
         49,
         67,
         49,
         92,
         52,
         93,
         56,
         88,
         49,
         93,
         53,
         87,
         49,
         67,
         52,
         85,
         56,
         80,
         49,
         76,
         53,
         107,
         49,
         107,
         48,
         107,
         52,
         88,
         56,
         84,
         53,
         85,
         49,
         107,
         48,
         71,
         52,
         86,
         56,
         77,
         53,
         87,
         49,
         80,
         48,
         71,
         52,
         102,
         56,
         103,
         50,
         70,
         48,
         85,
         54,
         85,
         52,
         71,
         52,
         81,
         50,
         84,
         48,
         66,
         54,
         81,
         56,
         86,
         48,
         64,
         53,
         94,
         54,
         66,
         52,
         65,
         49,
         91,
         51,
         89,
         50,
         91,
         50,
         81,
         55,
         90,
         49,
         68,
         51,
         81,
         50,
         83,
         50,
         64,
         55,
         102,
         49,
         66,
         53,
         91,
         49,
         111,
         48,
         25,
         49,
         77,
         48,
         90,
         49,
         90,
         50,
         69,
         56,
         81,
         55,
         92,
         55,
         74,
         49,
         85,
         57,
         71,
         51,
         91,
         49,
         71,
         57,
         86,
         49,
         87,
         57,
         70,
         49,
         90,
         49,
         85,
         57,
         65,
         56,
         93,
         55,
         71,
         48,
         86,
         48,
         92,
         50,
         68,
         50,
         80,
         49,
         87,
         57,
         84,
         49,
         87,
         55,
         87,
         57,
         93,
         49,
         72,
         55,
         94,
         48,
         80,
         48,
         65,
         55,
         80,
         49,
         74,
         49,
         83,
         53,
         86,
         54,
         70,
         53,
         94,
         56,
         68,
         49,
         79,
         53,
         95,
         54,
         92,
         50,
         92,
         52,
         86,
         50,
         86,
         50,
         68,
         53,
         83,
         50,
         82,
         51,
         70,
         53,
         109,
         53,
         87,
         49,
         84,
         52,
         87,
         52,
         93,
         51,
         71,
         48,
         80,
         49,
         88,
         56,
         87,
         56,
         80,
         49,
         93,
         50,
         83,
         54,
         74,
         48,
         89,
         53,
         93,
         50,
         87,
         54,
         93,
         50,
         87,
         54,
         92,
         54,
         71,
         50,
         81,
         54,
         84,
         50,
         71,
         50,
         91,
         50,
         84,
         51,
         74,
         49,
         87,
         55,
         64,
         50,
         64,
         56,
         88,
         55,
         89,
         49,
         72,
         54,
         86,
         50,
         66,
         54,
         84,
         49,
         86,
         56,
         91,
         48,
         83,
         51,
         67,
         51,
         89,
         53,
         92,
         56,
         104,
         49,
         25
      };
   }

   private static String normalizeCategory(CustomSounds.SoundEntry var0) {
      String var1 = normalizeKey(var0.category(), "other");
      if (!var0.vanilla()) {
         String var5;
         if ("__all_sounds__".equals(var1)) {
            var5 = "custom_all_sounds";
         } else {
            var5 = var1;
         }

         return var5;
      } else {
         if (!var1.startsWith("minecraft_")) {
            return var1;
         }

         String[] var2 = var0.eventPath().split("\\.");
         if (var2.length != 0 && isVanillaPrefix(var2[0])) {
            return switch (var2[0]) {
               case "entity" -> {
                  if (var2.length > 1) {
                     String var8 = var2[1];
                     if ("player".equals(var8)) {
                        yield "player";
                     }
                  }

                  yield "entity";
               }
               case "block", "item" -> var2[0];
               case "weather" -> "environment";
               case "ui" -> "gui";
               default -> "other";
            };
         } else {
            String var6;
            if (var1.startsWith("minecraft_")) {
               var6 = var1.substring(10);
            } else {
               var6 = var1;
            }

            if ("ui".equals(var6)) {
               var6 = "gui";
            } else if ("unlinked".equals(var6)) {
               var6 = "other";
            }

            return var6;
         }
      }
   }

   private static String normalizeGroup(CustomSounds.SoundEntry var0, String var1) {
      if (!var0.vanilla()) {
         return normalizeKey(var0.group(), "general");
      }

      String var2 = normalizeKey(var0.group(), "general");
      String[] var3 = var0.eventPath().split("\\.");
      String var4;
      if (var3.length > 1) {
         var4 = normalizeKey(var3[1], "general");
      } else {
         var4 = "general";
      }

      if (!normalizeKey(var0.category(), "").startsWith("minecraft_") && !var2.equals(var4)) {
         return var2;
      }

      byte var6;
      label31: {
         if ("player".equals(var1) && var3.length > 1) {
            String var7 = var3[1];
            if ("player".equals(var7)) {
               var6 = 2;
               break label31;
            }
         }

         var6 = 1;
      }

      String var5;
      if (var3.length > var6) {
         var5 = normalizeKey(var3[var6], var2);
      } else {
         var5 = var2;
      }

      return var5;
   }

   static ConfigSoundCatalog load(Collection<CustomSounds.SoundEntry> var0) {
      int var41 = 1668183997;
      var41 = 997678344;
      LinkedHashMap var2 = new LinkedHashMap();
      var41 = 1666881108;
      var var3 = var0.iterator();
      var41 = 901052099;

      label70:
      while (true) {
         boolean var8 = var3.hasNext();
         if (var8) {
            var41 = 1216081772 ^ var41;
            Object var14 = var3.next();
            var41 = 50372908 ^ var41;
            String var38 = normalizeCategory((CustomSounds.SoundEntry)var14);
            var41 = 891223730 ^ var41;
            String var6 = normalizeGroup((CustomSounds.SoundEntry)var14, var38);
            var41 = 2060135221 ^ var41;
            List var15 = ((CustomSounds.SoundEntry)var14).sounds();
            var var16 = var15.stream();
            Function<CustomSounds.SoundVariant, String> var27 = CustomSounds.SoundVariant::name;
            var41 = 162061519 ^ var41;
            var var17 = var16.map(var27);
            var41 = 1480112998 ^ var41;
            Collector var28 = Collectors.joining(vgkaccdziw(mkrvgkevmhgjaov(), var41));
            Object var18 = var17.collect(var28);
            var41 = 737714289 ^ var41;
            String var19 = ((CustomSounds.SoundEntry)var14).name();
            boolean var20 = var19.isBlank();
            String var22;
            if (var20) {
               var41 = 845138052 ^ var41;
               String var21 = ((CustomSounds.SoundEntry)var14).id();
               var22 = ConfigI18n.soundLabel(var21, var6);
               var41 = xeningfkcxijybar(var41, 55384717);
            } else {
               var41 = 158399275 ^ var41;
               var22 = ((CustomSounds.SoundEntry)var14).name();
               var41 = 945957154 ^ var41;
            }

            var41 = 1408364035 ^ var41;
            var41 = 2009957431 ^ var41;
            String var29 = ((CustomSounds.SoundEntry)var14).id();
            String[] var31 = new String[6];
            var41 = 241408461 ^ var41;
            String var35 = ((CustomSounds.SoundEntry)var14).id();
            var31[0] = var35;
            var31[1] = var22;
            var31[2] = var38;
            var31[3] = var6;
            String var36 = ((CustomSounds.SoundEntry)var14).soundPath();
            var31[4] = var36;
            var31[5] = (String)var18;
            var41 = 884371738 ^ var41;
            String var32 = ConfigI18n.searchIndex(var31);
            var41 = 831512588 ^ var41;
            SoundEvent var34 = ((CustomSounds.SoundEntry)var14).event();
            ConfigSoundEntry var7 = new ConfigSoundEntry(var29, var22, var32, var34, vgkaccdziw(nfpoojsvsuuowuf(), var41), false);
            var41 = 9938094 ^ var41;
            Function<String, ConfigSoundCatalog.CategoryBuilder> var30 = var1x -> new ConfigSoundCatalog.CategoryBuilder(var1x, ((CustomSounds.SoundEntry)var14).vanilla());
            Object var23 = var2.computeIfAbsent(var38, var30);
            var41 = 1584366847 ^ var41;
            ConfigSoundCatalog.GroupBuilder var24 = ((ConfigSoundCatalog.CategoryBuilder)var23).group(var6);
            var41 = 1609500246 ^ var41;
            var24.add(var7);
            var41 = 2008803006 ^ var41;

            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var41)) {
                  case 85665015:
                     var41 ^= 371076160;
                  case 249322970:
                     continue label70;
                  case 892672818:
                     break;
                  case 1275313925:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
               }
            }
         } else {
            label63:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var41)) {
                  case 135179181:
                     var41 ^= 1244922411;
                     break label63;
                  case 459008584:
                     break;
                  case 1021582677:
                     break label63;
                  case 1466198075:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
               }
            }

            var var9 = var2.values().stream();
            Function<ConfigSoundCatalog.CategoryBuilder, ConfigSoundCategory> var26 = ConfigSoundCatalog.CategoryBuilder::build;
            var41 = 1365233457 ^ var41;
            var41 = 2064858979 ^ var41;
            var var37 = var9.map(var26).toList();
            var41 = 1652432986 ^ var41;
            if (var37.isEmpty()) {
               var41 = 29475760 ^ var41;
               return new ConfigSoundCatalog(List.of());
            }

            label55:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var41)) {
                  case 199823552:
                     var41 ^= 1611876947;
                     break label55;
                  case 1157503723:
                     break;
                  case 1209890057:
                     break label55;
                  case 1343075347:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
               }
            }

            ArrayList var4 = new ArrayList(var37.size() + 1);
            var41 = 1317964246 ^ var41;
            if (!var37.isEmpty()) {
               var41 = 1825326909 ^ var41;
               var41 = 398636940 ^ var41;
               ConfigSoundCategory.Kind var1 = ConfigSoundCategory.Kind.ALL;
               var41 = 233322332 ^ var41;
               var var33 = mergeGroups(var37);
               ConfigSoundCategory var5 = new ConfigSoundCategory(
                  vgkaccdziw(dcvmmhogrqqcnkh(), var41), ConfigI18n.ui(vgkaccdziw(eqoxjzyrrsymjgn(), var41)), var1, var33
               );
               var41 = 531579710 ^ var41;
               var4.add(var5);
               var41 = 794741899 ^ var41;
               var4.addAll(var37);
               var41 = 2106997868 ^ var41;
               return new ConfigSoundCatalog(var4);
            }

            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var41)) {
                  case 13420924:
                     var41 = 998339636 ^ var41;
                     return new ConfigSoundCatalog(var4);
                  case 1922771091:
                     break;
                  case 2033259392:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IOException());
                  case 2033919224:
                     return new ConfigSoundCatalog(var4);
               }
            }
         }
      }
   }

   public static String vgkaccdziw(byte[] var0, int var1) {
      byte[] var2 = Integer.toString(var1).getBytes();
      byte var6 = var0[0];
      byte var9 = var0[1];
      byte var10 = var0[2];
      byte var11 = var0[3];
      byte var7 = var0[4];
      byte var12 = var0[5];
      byte var13 = var0[6];
      byte var14 = var0[7];
      int var3 = (var7 & 255) << 24 | (var12 & 255) << 16 | (var13 & 255) << 8 | var14 & 255;
      Charset var15 = StandardCharsets.UTF_16BE;
      byte[] var4 = nbrovgrzse.substring(var3, var3 + ((var6 & 255) << 24 | (var9 & 255) << 16 | (var10 & 255) << 8 | var11 & 255)).getBytes(var15);

      for (int var5 = 0; var5 < var4.length; var5++) {
         byte var16 = var4[var5];
         int var19 = var5 % var2.length;
         byte var18 = var2[var19];
         int var17 = var16 ^ var18;
         var4[var5] = (byte)var17;
      }

      return new String(var4, StandardCharsets.UTF_16BE);
   }

   private static byte[] mkrvgkevmhgjaov() {
      return new byte[]{0, 0, 0, 1, 0, 0, 0, 24};
   }

   private static List<ConfigSoundGroup> mergeGroups(List<ConfigSoundCategory> var0) {
      int var18 = 1733951524;
      var18 = 804901107;
      LinkedHashMap var2 = new LinkedHashMap();
      var18 = 1636714470;
      var var3 = var0.iterator();
      var18 = 1787223088;

      while (true) {
         boolean var5 = var3.hasNext();
         if (!var5) {
            var18 = xeningfkcxijybar(var18, 1771987952);
            var var12 = var2.entrySet().stream();
            Function<java.util.Map.Entry<String, List<ConfigSoundEntry>>, ConfigSoundGroup> var15 = var0x -> new ConfigSoundGroup(
               (String)var0x.getKey(), ConfigI18n.label((String)var0x.getKey()), (List<ConfigSoundEntry>)var0x.getValue()
            );
            var18 = 1520519973 ^ var18;
            var18 = 1358321884 ^ var18;
            var18 = 902910413 ^ var18;
            return var12.<ConfigSoundGroup>map(var15).toList();
         }

         var18 = 27404644 ^ var18;
         Object var6 = var3.next();
         var18 = 1209985529 ^ var18;
         List var7 = ((ConfigSoundCategory)var6).groups();
         var var4 = var7.iterator();
         var18 = 89535128 ^ var18;

         while (true) {
            boolean var8 = var4.hasNext();
            if (!var8) {
               label27:
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var18)) {
                     case 175226858:
                        var18 ^= 1401417950;
                        break label27;
                     case 462081772:
                     default:
                        throw new RuntimeException();
                     case 941781066:
                        break;
                     case 1041898457:
                        break label27;
                  }
               }

               var18 = 527237851 ^ var18;
               break;
            }

            var18 = 1950670519 ^ var18;
            Object var9 = var4.next();
            var18 = 50972380 ^ var18;
            String var13 = ((ConfigSoundGroup)var9).id();
            Function var1 = var0x -> new ArrayList();
            Object var10 = var2.computeIfAbsent(var13, var1);
            List var14 = ((ConfigSoundGroup)var9).entries();
            ((List)var10).addAll(var14);
            var18 = 693465766 ^ var18;
            var18 = 1578658509 ^ var18;
         }
      }
   }

   public static ConfigSoundCatalog load() {
      return load(CustomSounds.entries());
   }

   private ConfigSoundCatalog(List<ConfigSoundCategory> var1) {
      this.categories = List.copyOf(var1);
   }

   private static final class CategoryBuilder {
      private final ConfigSoundCategory.Kind kind;
      private final Map<String, ConfigSoundCatalog.GroupBuilder> groups;
      private final String id;

      private ConfigSoundCategory build() {
         var var3 = this.groups.values().stream();
         Function<ConfigSoundCatalog.GroupBuilder, ConfigSoundGroup> var1 = ConfigSoundCatalog.GroupBuilder::build;
         var var2 = var3.map(var1).toList();
         ConfigSoundCategory.Kind var5 = this.kind;
         return new ConfigSoundCategory(this.id, ConfigI18n.categoryLabel(this.id), var5, var2);
      }

      private static byte[] xdwjchxocngjmvk() {
         return new byte[]{49, 92, 53, 88, 50, 92, 53, 92};
      }

      static {
         ByteBuffer.wrap(xdwjchxocngjmvk()).asCharBuffer().toString();

      }

      private CategoryBuilder(String var1, boolean var2) {
         LinkedHashMap var3 = new LinkedHashMap();
         this.groups = var3;
         this.id = var1;
         this.kind = kindFor(var1, var2);
      }

      private ConfigSoundCatalog.GroupBuilder group(String var1) {
         return this.groups.computeIfAbsent(var1, ConfigSoundCatalog.GroupBuilder::new);
      }

      private static ConfigSoundCategory.Kind kindFor(String var0, boolean var1) {
         return "kill".equals(var0) ? ConfigSoundCategory.Kind.KILL : ConfigSoundCategory.Kind.CUSTOM;
      }
   }

   private static final class GroupBuilder {
      private final Map<String, ConfigSoundEntry> entries;
      private final String id;

      private GroupBuilder(String var1) {
         LinkedHashMap var2 = new LinkedHashMap();
         this.entries = var2;
         this.id = var1;
      }

      static {

      }

      private ConfigSoundGroup build() {
         return new ConfigSoundGroup(this.id, ConfigI18n.label(this.id), this.entries.values().stream().toList());
      }

      private ConfigSoundCatalog.GroupBuilder add(ConfigSoundEntry var1) {
         this.entries.putIfAbsent(var1.id(), var1);
         return this;
      }
   }
}
