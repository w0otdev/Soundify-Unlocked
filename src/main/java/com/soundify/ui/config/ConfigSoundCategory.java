package com.soundify.ui.config;

import java.util.List;
import java.util.Random;

public record ConfigSoundCategory(String id, String name, ConfigSoundCategory.Kind kind, List<ConfigSoundGroup> groups) {
   private static ConfigSoundCategory.Kind kindFor(String var0) {
      if ("__all_sounds__".equals(var0)) {
         return ConfigSoundCategory.Kind.ALL;
      }

      if (var0 != null && var0.startsWith("minecraft_")) {
         return ConfigSoundCategory.Kind.VANILLA;
      }

      if ("kill".equals(var0)) {
         return ConfigSoundCategory.Kind.KILL;
      }

      ConfigSoundCategory.Kind var1;
      if ("minecraft_unlinked".equals(var0)) {
         var1 = ConfigSoundCategory.Kind.UNLINKED;
      } else {
         var1 = ConfigSoundCategory.Kind.CUSTOM;
      }

      return var1;
   }

   public ConfigSoundCategory(String id, String name, ConfigSoundCategory.Kind kind, List<ConfigSoundGroup> groups) {
      if (id == null) {
         id = "";
      }

      if (name == null) {
         name = "";
      }

      if (kind == null) {
         kind = kindFor(id);
      }

      this.id = id;
      this.name = name;
      this.kind = kind;
      this.groups = List.copyOf(groups);
   }

   public boolean belongsToVanillaSection() {
      byte var1;
      if (this.kind != ConfigSoundCategory.Kind.VANILLA && this.kind != ConfigSoundCategory.Kind.UNLINKED) {
         var1 = 0;
      } else {
         var1 = 1;
      }

      return (var1 != 0);
   }

   public boolean isUnlinked() {
      byte var1;
      if (this.kind == ConfigSoundCategory.Kind.UNLINKED) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      return (var1 != 0);
   }

   public boolean hasKillstreakSettings() {
      byte var1;
      if (this.kind == ConfigSoundCategory.Kind.KILL) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      return (var1 != 0);
   }

   public ConfigSoundCategory(String var1, String var2, List<ConfigSoundGroup> var3) {
      this(var1, var2, kindFor(var1), var3);
   }

   public boolean isVanilla() {
      byte var1;
      if (this.kind == ConfigSoundCategory.Kind.VANILLA) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      return (var1 != 0);
   }

   public enum Kind {
      ALL, CUSTOM, VANILLA, KILL, UNLINKED;
   }
}
