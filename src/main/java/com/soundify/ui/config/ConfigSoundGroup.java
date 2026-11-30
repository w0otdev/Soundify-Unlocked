package com.soundify.ui.config;

import java.util.List;
import java.util.Random;

public record ConfigSoundGroup(String id, String name, List<ConfigSoundEntry> entries) {

   public ConfigSoundGroup(String id, String name, List<ConfigSoundEntry> entries) {
      if (id == null) {
         id = "";
      }

      if (name == null) {
         name = "";
      }

      this.id = id;
      this.name = name;
      this.entries = List.copyOf(entries);
   }

   public ConfigSoundGroup(String var1, List<ConfigSoundEntry> var2) {
      this(var1, var1, var2);
   }
}
