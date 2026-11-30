package com.soundify.feature.bedwars;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.Scoreboard;

public final class BedwarsContext {
   private static String normalize(String var0) {
      return var0 == null ? "" : var0.replaceAll("§.", "").toLowerCase();
   }

   private BedwarsContext() {
   }

   public static boolean hasMatchingLeatherArmor(Player var0) {
      ItemStack var1 = var0.getItemBySlot(EquipmentSlot.HEAD);
      ItemStack var2 = var0.getItemBySlot(EquipmentSlot.CHEST);
      if (!var1.isEmpty() && !var2.isEmpty()) {
         if (var1.getItem() == Items.LEATHER_HELMET && var2.getItem() == Items.LEATHER_CHESTPLATE) {
            int var3 = DyedItemColor.getOrDefault(var1, -6265536);
            int var4 = DyedItemColor.getOrDefault(var2, -6265536);
            return var3 == var4;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean hasBedwarsScoreboard(ClientLevel var0) {
      if (var0 == null) {
         return false;
      }

      try {
         Scoreboard var1 = var0.getScoreboard();
         if (var1 == null) {
            return false;
         }

         Objective var2 = var1.getDisplayObjective(DisplaySlot.SIDEBAR);
         if (var2 == null) {
            return false;
         }

         String var3 = normalize(var2.getDisplayName().getString());
         if (var3.contains("bed wars") || var3.contains("bedwars") || var3.contains("bed war")) {
            return true;
         }

         for (PlayerScoreEntry var5 : var1.listPlayerScores(var2)) {
            String var6 = normalize(var5.ownerName().getString());
            if (isBedStatusLine(var6) || var6.contains("final kill")) {
               return true;
            }
         }
      } catch (RuntimeException var7) {
      }

      return false;
   }

   private static boolean isBedStatusLine(String var0) {
      return var0.contains("bed") && (var0.contains("x") || var0.contains("✓") || var0.contains("✗") || var0.contains("❌") || var0.contains("✔"));
   }
}
