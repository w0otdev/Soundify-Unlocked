package com.soundify.feature.inventory;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.inventory.MerchantMenu;

public final class RejectSoundHandler {
   private static final SoundPitch REJECT_PITCH = new SoundPitch("reject");
   private static final int MERCHANT_RESULT_SLOT = 2;
   private static final SoundPitch ACCEPT_PITCH = new SoundPitch("accept");

   public static void play() {
      play("reject", REJECT_PITCH);
   }

   public static boolean isAnvilRejected(AnvilMenu var0) {
      Minecraft var1 = Minecraft.getInstance();
      return var1.player != null && !var1.player.hasInfiniteMaterials() && var0.getSlot(0).hasItem() && var0.getCost() > var1.player.experienceLevel;
   }

   public static void playAccept() {
      play("accept", ACCEPT_PITCH);
   }

   public static boolean isAnvilAccepted(AnvilMenu var0) {
      Minecraft var1 = Minecraft.getInstance();
      return var1.player != null
         && var0.getSlot(2).hasItem()
         && var0.getCost() > 0
         && (var1.player.hasInfiniteMaterials() || var0.getCost() <= var1.player.experienceLevel);
   }

   private RejectSoundHandler() {
   }

   public static boolean hasEnabledEnchantmentOption(EnchantmentMenu var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player == null) {
         return false;
      }

      LocalPlayer var2 = var1.player;

      for (int var3 = 0; var3 < var0.costs.length; var3++) {
         if (isEnchantmentOptionEnabled(var0, var3, var2)) {
            return true;
         }
      }

      return false;
   }

   private static boolean hasVisibleEnchantmentOption(EnchantmentMenu var0) {
      for (int var4 : var0.costs) {
         if (var4 > 0) {
            return true;
         }
      }

      return false;
   }

   public static boolean isMerchantAutoFillAccepted(MerchantMenu var0) {
      return var0.getSlot(2).hasItem();
   }

   public static boolean isEnchantmentPending(EnchantmentMenu var0) {
      return var0.getSlot(0).hasItem() && hasEnchantmentMaterial(var0) && var0.getSlot(0).getItem().isEnchantable() && !hasVisibleEnchantmentOption(var0);
   }

   private static void play(String var0, SoundPitch var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player != null && var2.level != null) {
         SoundPlayback.playUiConfigured(var0, var1.next(var2.level.getRandom()), 0.8F);
      }
   }

   public static boolean isEnchantmentRejected(EnchantmentMenu var0) {
      return var0.getSlot(0).hasItem() && hasEnchantmentMaterial(var0) && !isEnchantmentPending(var0) && !hasEnabledEnchantmentOption(var0);
   }

   private static boolean hasEnchantmentMaterial(EnchantmentMenu var0) {
      Minecraft var1 = Minecraft.getInstance();
      return var0.getSlot(1).hasItem() || var1.player != null && var1.player.hasInfiniteMaterials();
   }

   public static boolean isMerchantAutoFillRejected(MerchantMenu var0) {
      return !var0.getSlot(2).hasItem();
   }

   public static boolean isEnchantmentAccepted(EnchantmentMenu var0) {
      return var0.getSlot(0).hasItem() && hasEnchantmentMaterial(var0) && hasEnabledEnchantmentOption(var0);
   }

   private static boolean isEnchantmentOptionEnabled(EnchantmentMenu var0, int var1, Player var2) {
      int var3 = var0.costs[var1];
      return var3 <= 0 ? false : var2.hasInfiniteMaterials() || var0.getGoldCount() >= var1 + 1 && var2.experienceLevel >= var3;
   }
}
