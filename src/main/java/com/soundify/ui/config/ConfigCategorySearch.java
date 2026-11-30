package com.soundify.ui.config;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

final class ConfigCategorySearch {
   private final Map<String, String> queries;

   private static byte[] ipbhvcixgznfyjh() {
      return new byte[0];
   }

   private static String categoryKey(String var0) {
      if (var0 == null) {
         var0 = "";
      }

      return var0;
   }

   String queryFor(String var1) {
      return this.queries.getOrDefault(categoryKey(var1), "");
   }

   static {
      ByteBuffer.wrap(ipbhvcixgznfyjh()).asCharBuffer().toString();

   }

   ConfigCategorySearch() {
      HashMap var1 = new HashMap();
      this.queries = var1;
   }

   void setQuery(String var1, String var2) {
      String var3 = categoryKey(var1);
      if (var2 == null) {
         var2 = "";
      }

      if (var2.isEmpty()) {
         this.queries.remove(var3);
      } else {
         this.queries.put(var3, var2);
      }
   }
}
