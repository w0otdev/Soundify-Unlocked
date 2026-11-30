package com.soundify.feature.movement;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;

public final class ArmorEquipment {
   public static SoundEvent equipSound(ItemStack var0) {
      Equippable var1 = equippable(var0);
      if (var1 == null) {
         return null;
      }

      Holder var2 = var1.equipSound();
      return var2 != null ? (SoundEvent)var2.value() : null;
   }

   private static Equippable equippable(ItemStack var0) {
      return var0 != null && !var0.isEmpty() ? var0.get(DataComponents.EQUIPPABLE) : null;
   }

   public static boolean isWearingBoots(Player var0) {
      ItemStack var1 = boots(var0);
      if (var1.isEmpty()) {
         return false;
      }

      Equippable var2 = equippable(var1);
      return var2 != null && var2.slot() == EquipmentSlot.FEET;
   }

   public static boolean isWearingArmor(Player var0) {
      for (EquipmentSlot var4 : new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD}) {
         ItemStack var5 = var0.getItemBySlot(var4);
         if (!var5.isEmpty() && equippable(var5) != null) {
            return true;
         }
      }

      return false;
   }

   public static ItemStack primaryArmor(Player var0) {
      for (EquipmentSlot var4 : new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD}) {
         ItemStack var5 = var0.getItemBySlot(var4);
         if (!var5.isEmpty() && equippable(var5) != null) {
            return var5;
         }
      }

      return ItemStack.EMPTY;
   }

   public static ItemStack boots(Player var0) {
      return var0.getItemBySlot(EquipmentSlot.FEET);
   }

   private ArmorEquipment() {
   }
}
