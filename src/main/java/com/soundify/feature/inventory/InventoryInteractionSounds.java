package com.soundify.feature.inventory;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.FurnaceResultSlot;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class InventoryInteractionSounds {
   private static boolean mergedInto(ItemStack var0, ItemStack var1, ItemStack var2) {
      return same(var1, var0) && same(var1, var2) && var2.getCount() > var1.getCount();
   }

   public static InventoryInteractionSounds.Sound classify(
      ContainerInput var0, int var1, InventoryInteractionSounds.Snapshot var2, InventoryInteractionSounds.Snapshot var3, boolean var4
   ) {
      if (var0 != null && var2 != null && var3 != null && var2.menu() == var3.menu() && var2.slots().size() == var3.slots().size() && !var2.craftingResult()) {
         int var5 = 0;
         boolean var6 = false;
         boolean var7 = false;

         for (int var8 = 0; var8 < var2.slots().size(); var8++) {
            InventoryInteractionSounds.SlotState var9 = var2.slots().get(var8);
            InventoryInteractionSounds.SlotState var10 = var3.slots().get(var8);
            if (!ItemStack.matches(var9.stack(), var10.stack())) {
               var5++;
               var6 |= var9.machineResult() && removed(var9.stack(), var10.stack());
               var7 |= mergedInto(var2.cursor(), var9.stack(), var10.stack());
            }
         }

         boolean var11 = !ItemStack.matches(var2.cursor(), var3.cursor());
         boolean var12 = !ItemStack.matches(var2.clicked(), var3.clicked());
         if (var0 == ContainerInput.QUICK_CRAFT) {
            int var13 = AbstractContainerMenu.getQuickcraftType(var1);
            if (var4 && (var13 == 0 || var13 == 1)) {
               return InventoryInteractionSounds.Sound.NONE;
            } else if (AbstractContainerMenu.getQuickcraftHeader(var1) != 2 || var5 == 0) {
               return InventoryInteractionSounds.Sound.NONE;
            } else if (var5 > 1) {
               return InventoryInteractionSounds.Sound.DISTRIBUTE;
            } else {
               return var7 && removed(var2.cursor(), var3.cursor()) ? InventoryInteractionSounds.Sound.MERGE : InventoryInteractionSounds.Sound.PLACE;
            }
         } else {
            if (!var11 && !var12 && var5 == 0) {
               return InventoryInteractionSounds.Sound.NONE;
            }

            if (!var6 || var0 != ContainerInput.PICKUP && var0 != ContainerInput.PICKUP_ALL && var0 != ContainerInput.QUICK_MOVE && var0 != ContainerInput.SWAP
               )
             {
               return switch (var0) {
                  case PICKUP -> pickup(var1, var2, var3, var11, var12);
                  case PICKUP_ALL -> same(var2.cursor(), var3.cursor()) && var3.cursor().getCount() > var2.cursor().getCount() && var5 > 0
                     ? InventoryInteractionSounds.Sound.COLLECT
                     : InventoryInteractionSounds.Sound.NONE;
                  case QUICK_MOVE -> quickMove(var2, var3, var12);
                  case SWAP -> var12
                     ? (var1 == 40 ? InventoryInteractionSounds.Sound.OFFHAND_SWAP : InventoryInteractionSounds.Sound.SWAP)
                     : InventoryInteractionSounds.Sound.NONE;
                  case THROW -> !var2.clicked().isEmpty() && var12 ? InventoryInteractionSounds.Sound.DROP : InventoryInteractionSounds.Sound.NONE;
                  case CLONE -> var11 && !var3.cursor().isEmpty() ? InventoryInteractionSounds.Sound.HOLD : InventoryInteractionSounds.Sound.NONE;
                  default -> InventoryInteractionSounds.Sound.NONE;
               };
            } else {
               return InventoryInteractionSounds.Sound.MACHINE_TAKE;
            }
         }
      } else {
         return InventoryInteractionSounds.Sound.NONE;
      }
   }

   private InventoryInteractionSounds() {
   }

   public static InventoryInteractionSounds.Snapshot capture(AbstractContainerMenu var0, AbstractContainerMenu var1, Slot var2, int var3, Inventory var4) {
      ArrayList var5 = new ArrayList(var1.slots.size());

      for (Slot var7 : var1.slots) {
         var5.add(
            new InventoryInteractionSounds.SlotState(var7.getItem(), var1 instanceof InventoryMenu || var7.container == var4, var7 instanceof FurnaceResultSlot)
         );
      }

      return new InventoryInteractionSounds.Snapshot(
         var0, var0.getCarried(), var2 == null ? ItemStack.EMPTY : var2.getItem(), var2 == null && var3 == -999, var2 instanceof ResultSlot, var5
      );
   }

   public static InventoryInteractionSounds.Sound classify(
      ContainerInput var0, int var1, InventoryInteractionSounds.Snapshot var2, InventoryInteractionSounds.Snapshot var3
   ) {
      return classify(var0, var1, var2, var3, false);
   }

   private static InventoryInteractionSounds.Sound quickMove(InventoryInteractionSounds.Snapshot var0, InventoryInteractionSounds.Snapshot var1, boolean var2) {
      if (var2 && !var0.clicked().isEmpty()) {
         int var3 = delta(var0, var1, true);
         int var4 = delta(var0, var1, false);
         if (var3 < 0 && var4 > 0) {
            return InventoryInteractionSounds.Sound.TRANSFER_IN;
         } else {
            return var3 > 0 && var4 < 0 ? InventoryInteractionSounds.Sound.TRANSFER_OUT : InventoryInteractionSounds.Sound.SWAP;
         }
      } else {
         return InventoryInteractionSounds.Sound.NONE;
      }
   }

   private static InventoryInteractionSounds.Sound pickup(
      int var0, InventoryInteractionSounds.Snapshot var1, InventoryInteractionSounds.Snapshot var2, boolean var3, boolean var4
   ) {
      if (var1.outside()) {
         return var3 && removed(var1.cursor(), var2.cursor()) ? InventoryInteractionSounds.Sound.DROP : InventoryInteractionSounds.Sound.NONE;
      }

      if (var1.cursor().isEmpty()) {
         if (var3 && !var2.cursor().isEmpty()) {
            return var0 == 1
                  && same(var1.clicked(), var2.clicked())
                  && same(var1.clicked(), var2.cursor())
                  && var2.clicked().getCount() < var1.clicked().getCount()
               ? InventoryInteractionSounds.Sound.SPLIT
               : InventoryInteractionSounds.Sound.HOLD;
         } else {
            return InventoryInteractionSounds.Sound.NONE;
         }
      } else if (var4 && mergedInto(var1.cursor(), var1.clicked(), var2.clicked()) && removed(var1.cursor(), var2.cursor())) {
         return InventoryInteractionSounds.Sound.MERGE;
      } else {
         return !var4 && !var3 ? InventoryInteractionSounds.Sound.NONE : InventoryInteractionSounds.Sound.PLACE;
      }
   }

   private static int countMatching(ItemStack var0, ItemStack var1) {
      return same(var0, var1) ? var1.getCount() : 0;
   }

   private static int delta(InventoryInteractionSounds.Snapshot var0, InventoryInteractionSounds.Snapshot var1, boolean var2) {
      int var3 = 0;

      for (int var4 = 0; var4 < var0.slots().size(); var4++) {
         InventoryInteractionSounds.SlotState var5 = var0.slots().get(var4);
         if (var5.player() == var2) {
            ItemStack var6 = var1.slots().get(var4).stack();
            var3 += countMatching(var0.clicked(), var6) - countMatching(var0.clicked(), var5.stack());
         }
      }

      return var3;
   }

   private static boolean same(ItemStack var0, ItemStack var1) {
      return !var0.isEmpty() && !var1.isEmpty() && ItemStack.isSameItemSameComponents(var0, var1);
   }

   private static boolean removed(ItemStack var0, ItemStack var1) {
      return !var0.isEmpty() && (var1.isEmpty() || same(var0, var1) && var1.getCount() < var0.getCount());
   }

   public record SlotState(ItemStack stack, boolean player, boolean machineResult) {
      public SlotState(ItemStack stack, boolean player, boolean machineResult) {
         stack = stack.copy();
         this.stack = stack;
         this.player = player;
         this.machineResult = machineResult;
      }
   }

   public record Snapshot(
      Object menu, ItemStack cursor, ItemStack clicked, boolean outside, boolean craftingResult, List<InventoryInteractionSounds.SlotState> slots
   ) {
      public Snapshot(
         Object menu, ItemStack cursor, ItemStack clicked, boolean outside, boolean craftingResult, List<InventoryInteractionSounds.SlotState> slots
      ) {
         cursor = cursor.copy();
         clicked = clicked.copy();
         slots = List.copyOf(slots);
         this.menu = menu;
         this.cursor = cursor;
         this.clicked = clicked;
         this.outside = outside;
         this.craftingResult = craftingResult;
         this.slots = slots;
      }
   }

   public enum Sound {
      MACHINE_TAKE("inventory_machine_take"),
      DISTRIBUTE("inventory_distribute"),
      TRANSFER_OUT("inventory_transfer_out"),
      OFFHAND_SWAP(null),
      HOLD(null),
      MERGE("inventory_merge"),
      TRANSFER_IN("inventory_transfer_in"),
      SPLIT("inventory_split"),
      DROP(null),
      COLLECT("inventory_collect"),
      NONE(null),
      SWAP(null),
      PLACE(null);

      private final String triggerId;

      Sound(String nullxx) {
         this.triggerId = nullxx;
      }

      public String triggerId() {
         return this.triggerId;
      }
   }
}
