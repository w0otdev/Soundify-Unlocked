package com.soundify.ui.config;

import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.sounds.SoundSource;

final class ConfigPreviewSettings {
   private static final Map<String, SoundSource> SOURCE_OVERRIDES = Map.of(
      "trident_thunder_extra",
      SoundSource.NEUTRAL,
      "lingering_potion_throw",
      SoundSource.NEUTRAL,
      "sneak",
      SoundSource.UI,
      "stand",
      SoundSource.UI,
      "world_join",
      SoundSource.UI
   );
   private static final Set<String> PLAYER_MIXED_GUI_SOUNDS = Set.of("hold_item", "place_inventory_slot", "swap_slot");

   private ConfigPreviewSettings() {
   }

   static float inputVolume(String var0, float var1) {
      return triggerVolume(var0) * var1;
   }

   static SoundSource soundSource(String var0, String var1) {
      Object var6 = SOURCE_OVERRIDES.get(var0);
      if ((SoundSource)var6 != null) {
         return (SoundSource)var6;
      }

      if (PLAYER_MIXED_GUI_SOUNDS.contains(var0)) {
         return SoundSource.PLAYERS;
      }

      if ("gui".equals(var1)) {
         return SoundSource.UI;
      }

      if ("environment".equals(var1)) {
         return SoundSource.AMBIENT;
      }

      if (!"block".equals(var1) && !"explosion".equals(var1)) {
         if ("minecraft".equals(var1) || var0 != null && var0.startsWith("minecraft:")) {
            if (var0 == null) {
               var0 = "";
            }

            String var2 = var0;
            int var3 = var0.indexOf(58);
            if (var3 >= 0) {
               var2 = var0.substring(var3 + 1);
            }

            int var4 = var2.indexOf(46);
            if (var4 >= 0) {
               var2 = var2.substring(0, var4);
            }
            return switch (var2) {
               case "ui" -> SoundSource.UI;
               case "block" -> SoundSource.BLOCKS;
               case "ambient", "weather", "music" -> SoundSource.AMBIENT;
               case "master" -> SoundSource.MASTER;
               default -> SoundSource.PLAYERS;
            };
         } else {
            return SoundSource.PLAYERS;
         }
      } else {
         return SoundSource.BLOCKS;
      }
   }

   private static float triggerVolume(String var0) {
      return switch (var0) {
         case "drop_item" -> 1.5F;
         case "hold_item", "tab_click" -> 0.6F;
         case "swap_slot" -> 0.5F;
         case "place_inventory_slot" -> 0.3F;
         case "inventory_split", "inventory_merge", "inventory_transfer_in", "inventory_transfer_out", "inventory_distribute", "inventory_collect", "inventory_machine_take" -> 0.45F;
         case "reject", "accept", "craft_denied", "swap_hand" -> 0.8F;
         case "default_select", "clock_select", "compass_select", "water_select", "lava_select", "shear_select", "pearl_select", "fireball_select", "flint_select", "bow_select", "fishing_rod_select", "potion_select", "redstone_select", "lever_select", "mace_select", "trident_select", "crossbow_select", "end_crystal_select", "paper_select", "spyglass_select", "brush_select", "elytra_select", "shield_select", "sword_select", "spear_select", "metal_tool_select", "wooden_tool_select" -> 0.75F;
         case "sneak", "stand", "levelup" -> 0.3F;
         case "player_jumpboost" -> 0.4F;
         case "run" -> 0.1F;
         case "armor_leather", "armor_chain", "armor_gold", "armor_iron", "armor_diamond", "armor_copper", "armor_netherite" -> 0.25F;
         case "water_crawl", "headhit", "bed_sleep", "boat_ride", "minecart_ride", "mob_ride" -> 0.8F;
         case "elytra_use" -> 0.9F;
         case "bow_shoot", "bow_power", "bow_flame", "arrow_shoot_underwater", "crossbow_piercing", "crossbow_multishoot", "crossbow_quick_charge" -> 0.65F;
         case "lunge_attack", "trident_throw", "underwater_trident_throw", "wind_charge_throw", "egg_throw", "snowball_throw", "xp_bottle_throw", "splash_potion_throw", "lingering_potion_throw" -> 0.5F;
         case "shield_use", "mace_windup", "firework_use", "firework_ready", "crossbow_piercing_ready", "end_crystal_place" -> 0.8F;
         case "tower" -> 0.7F;
         case "crystal_boom", "creeper_boom", "anchor_boom", "fireball_boom" -> 4.0F;
         case "trident_thunder_extra" -> 5.0F;
         default -> 1.0F;
      };
   }
}
