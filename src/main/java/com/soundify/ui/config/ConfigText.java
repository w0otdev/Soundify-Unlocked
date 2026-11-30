package com.soundify.ui.config;

import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.regex.Pattern;

final class ConfigText {
   private static final Pattern SEPARATORS = Pattern.compile("[_/\\-]+");
   private static final Pattern LETTER_DIGIT_BOUNDARY = Pattern.compile("(?<=[A-Za-z])(?=\\d)|(?<=\\d)(?=[A-Za-z])");
   private static final Pattern SPACES = Pattern.compile("\\s+");

   private static byte[] sfraazuoobzdfyd() {
      return new byte[]{
         18,
         90,
         116,
         121,
         97,
         100,
         13,
         106,
         52,
         34,
         64,
         122,
         106,
         112,
         43,
         27,
         109,
         41,
         67,
         1,
         83,
         10,
         86,
         115,
         49,
         16,
         33,
         119,
         16,
         95,
         30,
         78,
         96,
         61,
         33,
         98,
         54,
         105,
         12,
         31,
         51,
         73,
         106,
         10,
         48,
         27,
         9,
         68,
         20,
         42,
         23,
         2,
         90,
         74,
         125,
         101,
         99,
         61,
         101,
         115,
         83,
         57,
         11,
         41,
         108,
         123,
         124,
         8,
         97,
         33,
         124,
         76,
         26,
         60,
         11,
         52,
         45,
         63,
         115,
         125,
         116,
         8
      };
   }

   static boolean matchesSearch(String var0, String var1) {
      if (var1.isBlank()) {
         return true;
      }

      String var2 = var1.toLowerCase(Locale.ROOT).trim();
      String var3 = normalizeWords(var1);
      String var4 = var3.replace(" ", "");
      byte var5;
      if (!var0.contains(var2) && !var0.contains(var3) && !var0.contains(var4)) {
         var5 = 0;
      } else {
         var5 = 1;
      }

      return (var5 != 0);
   }

   private ConfigText() {
   }

   public static String mojrnmbnsk(byte[] var0, byte[] var1, int var2) {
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

   private static int rauneaujbeeeuyih(int var0, int var1) {
      return var0 ^ var1;
   }

   private static void addSearchTerms(Set<String> var0, String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.toLowerCase(Locale.ROOT).trim();
         String var3 = normalizeWords(var1);
         var0.add(var2);
         var0.add(var3);
         var0.add(var3.replace(" ", ""));
      }
   }

   static String normalizeWords(String var0) {
      return SPACES.matcher(LETTER_DIGIT_BOUNDARY.matcher(SEPARATORS.matcher(var0).replaceAll(" ")).replaceAll(" ").toLowerCase(Locale.ROOT).trim())
         .replaceAll(" ");
   }

   static String label(String var0) {
      var0 = var0;
      int var23 = 748899744;
      var23 = 275314978;
      if (var0.isBlank()) {
         var23 = 1184377150;
         return "Misc";
      }

      var23 = 894183724;
      String var1 = normalizeWords(var0);
      var23 = 733982201;
      StringBuilder var2 = new StringBuilder();
      var23 = 216771722;
      String[] var3 = var1.split(" ");
      int var4 = 0;
      var23 = 679193436;

      while (true) {
         if (var4 < var3.length) {
            var23 = 1915813876 ^ var23;
            String var6 = var3[var4];
            String var5 = var6;
            var23 = 1353300524 ^ var23;
            String var7 = var5;
            boolean var8 = var7.isBlank();
            if (var8) {
               var23 = 1121398743 ^ var23;

               label40:
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var23)) {
                     case 199782053:
                        var23 ^= 564119000;
                     case 429072916:
                        break label40;
                     case 661808816:
                        break;
                     case 1632272592:
                     default:
                        throw new RuntimeException();
                  }
               }
            } else {
               label56:
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var23)) {
                     case 85435645:
                        var23 ^= 2014354662;
                     case 729041988:
                        break label56;
                     case 1144483855:
                     default:
                        throw new RuntimeException();
                     case 1155590103:
                  }
               }

               boolean var9 = var2.isEmpty();
               if (!var9) {
                  var23 = 1473391442 ^ var23;
                  var2.append(' ');
                  var23 = 938048532 ^ var23;
               } else {
                  label48:
                  while (true) {
                     switch (ewghpsnuxtikprom.intfxjihstfbuyra(var23)) {
                        case 136238175:
                           break;
                        case 246796143:
                           var23 ^= 1614501702;
                        case 931469980:
                           break label48;
                        case 1524947338:
                        default:
                           throw new RuntimeException();
                     }
                  }
               }

               String var13 = var5;
               String var14 = var13.substring(0, 1);
               Locale var19 = Locale.ROOT;
               String var15 = var14.toUpperCase(var19);
               StringBuilder var11 = var2.append(var15);
               String var16 = var5;
               var23 = 1834257469 ^ var23;
               String var17 = var16.substring(1);
               Locale var20 = Locale.ROOT;
               String var18 = var17.toLowerCase(var20);
               var11.append(var18);
               var23 = 372747666 ^ var23;
            }
         } else {
            var23 = rauneaujbeeeuyih(var23, 1260004044);
            if (var2.isEmpty()) {
               var23 = 697156626 ^ var23;

               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var23)) {
                     case 19504327:
                        var23 = 1389248901 ^ var23;
                        return var0;
                     case 901359767:
                        break;
                     case 924396032:
                     default:
                        throw new RuntimeException();
                     case 1679388232:
                        return var0;
                  }
               }
            } else {
               label65:
               while (true) {
                  switch (ewghpsnuxtikprom.intfxjihstfbuyra(var23)) {
                     case 9214438:
                        var23 ^= 207811656;
                     case 37271251:
                        break label65;
                     case 1878826141:
                        break;
                     case 1949382584:
                     default:
                        throw new RuntimeException();
                  }
               }

               var0 = var2.toString();
               var23 = 1998680543 ^ var23;
               return var0;
            }
         }

         var4++;
         var23 = 1104261079 ^ var23;
      }
   }

   private static byte[] vdhmzubtalwfjzr() {
      return new byte[]{-38, -109, 69, 64};
   }

   static String searchIndex(String... var0) {
      int var10 = 846819936;
      var10 = 704255531;
      LinkedHashSet var1 = new LinkedHashSet();
      var10 = 1721400304;
      int var2 = 0;
      var10 = 229357256;

      label23:
      while (var2 < var0.length) {
         var10 = 1778337036 ^ var10;
         String var4 = var0[var2];
         String var3 = var4;
         var10 = 556044674 ^ var10;
         String var5 = var3;
         addSearchTerms(var1, var5);
         var10 = 1218072312 ^ var10;
         String var6 = var3;
         String var7 = label(var6);
         addSearchTerms(var1, var7);
         var10 = 1918777411 ^ var10;
         var2++;

         while (true) {
            switch (ewghpsnuxtikprom.intfxjihstfbuyra(var10)) {
               case 124557086:
                  var10 ^= 1914675765;
                  continue label23;
               case 567793665:
                  break;
               case 1579802386:
                  continue label23;
               case 1665155205:
               default:
                  throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
            }
         }
      }

      var10 = rauneaujbeeeuyih(var10, 717292444);
      return String.join(mojrnmbnsk(vdhmzubtalwfjzr(), sfraazuoobzdfyd(), var10), var1);
   }

}
