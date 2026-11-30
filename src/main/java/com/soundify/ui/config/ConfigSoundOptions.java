package com.soundify.ui.config;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.Random;

public final class ConfigSoundOptions {
   private static volatile ConfigSoundCatalog catalog = ConfigSoundCatalog.load();

   public static ConfigSoundCatalog catalog() {
      return catalog;
   }

   public static void reloadCategories() {
      catalog = ConfigSoundCatalog.load();
   }

   private ConfigSoundOptions() {
   }

   private static byte[] nrpvwlrjnfxwhwg() {
      return new byte[0];
   }

   static {
      ByteBuffer.wrap(nrpvwlrjnfxwhwg()).asCharBuffer().toString();

   }

   public static List<ConfigSoundCategory> categories() {
      return catalog.categories();
   }
}
