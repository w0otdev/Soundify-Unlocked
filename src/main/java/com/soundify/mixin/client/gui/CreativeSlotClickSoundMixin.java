package com.soundify.mixin.client.gui;

import com.soundify.feature.inventory.InventoryInteractionSounds;
import com.soundify.feature.inventory.InventorySoundHandler;
import com.soundify.feature.inventory.QuickCraftSoundFeedback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeSlotClickSoundMixin {
   @Unique
   private boolean soundify$capturedPaletteSlot;
   @Unique
   private InventoryInteractionSounds.Snapshot soundify$beforeClick;
   @Unique
   private ItemStack soundify$capturedCursorStack;
   @Unique
   private ItemStack soundify$capturedSlotStack = ItemStack.EMPTY;
   @Shadow
   private Slot destroyItemSlot;
   @Shadow
   private static CreativeModeTab selectedTab;

   @Invoker("isCreativeSlot")
   protected abstract boolean soundify$isCreativeSlot(Slot var1);

   @Unique
   private boolean soundify$cursorStackWasPlaced(ItemStack var1) {
      return this.soundify$cursorStackWasRemoved(var1);
   }

   @Inject(method = "slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V", at = @At("RETURN"))
   private void soundify$playSlotClickSound(Slot var1, int var2, int var3, ContainerInput var4, CallbackInfo var5) {
      if (var4 == null) {
         this.soundify$clearCapturedClickState();
      } else {
         CreativeModeInventoryScreen var6 = (CreativeModeInventoryScreen)(Object)this;
         ItemStack var7 = var6.getMenu().getCarried();
         ItemStack var8 = var1 != null ? var1.getItem() : ItemStack.EMPTY;
         boolean var9 = !ItemStack.matches(this.soundify$capturedCursorStack, var7);
         boolean var10 = !ItemStack.matches(this.soundify$capturedSlotStack, var8);
         InventorySoundHandler var11 = InventorySoundHandler.getInstance();
         if (var4 != ContainerInput.QUICK_CRAFT && this.soundify$playCursorDropSound(var11, var1, var2, var7, var9)) {
            this.soundify$clearCapturedClickState();
         } else if (this.soundify$playPaletteSlotSound(var11, var4, var3, var7, var9)) {
            this.soundify$clearCapturedClickState();
         } else if (this.soundify$beforeClick != null && Minecraft.getInstance().player != null) {
            InventoryInteractionSounds.Snapshot var12 = InventoryInteractionSounds.capture(
               var6.getMenu(), Minecraft.getInstance().player.inventoryMenu, var1, var2, Minecraft.getInstance().player.getInventory()
            );
            var11.playInteraction(
               InventoryInteractionSounds.classify(
                  var4, var3, this.soundify$beforeClick, var12, var6 instanceof QuickCraftSoundFeedback var13 && var13.soundify$hasDragPreview()
               )
            );
            this.soundify$clearCapturedClickState();
         } else {
            switch (var4) {
               case PICKUP:
                  if (var1 != null) {
                     if (this.soundify$capturedCursorStack.isEmpty() || !var10 && !var9) {
                        if (this.soundify$capturedCursorStack.isEmpty() && var9 && !var7.isEmpty()) {
                           var11.playHoldSound();
                        }
                     } else {
                        var11.playDropSound();
                     }
                  } else if (!this.soundify$capturedCursorStack.isEmpty() && var9 && var2 == -999) {
                     var11.playDropItemSound();
                  } else if (!this.soundify$capturedCursorStack.isEmpty() && var9) {
                     var11.playDropSound();
                  }
                  break;
               case QUICK_MOVE:
               case SWAP:
                  if (var10) {
                     var11.playSwapSound();
                  }
                  break;
               case CLONE:
                  if (var9) {
                     var11.playHoldSound();
                  }
                  break;
               case QUICK_CRAFT:
                  if (var3 == 2 || var3 == 6 || var3 == 10) {
                     var11.playDropSound();
                  }
                  break;
               case THROW:
                  if (!this.soundify$capturedSlotStack.isEmpty() && var10) {
                     var11.playDropItemSound();
                  }
            }

            this.soundify$clearCapturedClickState();
         }
      }
   }

   @Unique
   private boolean soundify$shouldSuppressDropItemDuringSlotPlacement(Slot var1, ContainerInput var2) {
      return var1 != null
         && var1 != this.destroyItemSlot
         && !this.soundify$capturedCursorStack.isEmpty()
         && (var2 == ContainerInput.PICKUP || var2 == ContainerInput.PICKUP_ALL || var2 == ContainerInput.QUICK_CRAFT);
   }

   @Unique
   private boolean soundify$playCursorDropSound(InventorySoundHandler var1, Slot var2, int var3, ItemStack var4, boolean var5) {
      boolean var6 = var2 == null && var3 == -999;
      boolean var7 = var2 != null && var2 == this.destroyItemSlot;
      if (!var6 && !var7) {
         return false;
      } else if (!this.soundify$capturedCursorStack.isEmpty() && var5 && this.soundify$cursorStackWasRemoved(var4)) {
         var1.playDropItemSound();
         return true;
      } else {
         return false;
      }
   }

   @Unique
   private boolean soundify$isPaletteSlot(Slot var1) {
      return var1 != null && selectedTab != null && selectedTab.getType() != Type.INVENTORY && this.soundify$isCreativeSlot(var1);
   }

   public CreativeSlotClickSoundMixin() {
      this.soundify$capturedCursorStack = ItemStack.EMPTY;
      this.soundify$capturedPaletteSlot = false;
   }

   @Unique
   private void soundify$clearCapturedClickState() {
      this.soundify$beforeClick = null;
      this.soundify$capturedSlotStack = ItemStack.EMPTY;
      this.soundify$capturedCursorStack = ItemStack.EMPTY;
      this.soundify$capturedPaletteSlot = false;
   }

   @Inject(method = "slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V", at = @At("HEAD"))
   private void soundify$captureClickState(Slot var1, int var2, int var3, ContainerInput var4, CallbackInfo var5) {
      if (var4 == null) {
         this.soundify$clearCapturedClickState();
      } else {
         CreativeModeInventoryScreen var6 = (CreativeModeInventoryScreen)(Object)this;
         this.soundify$capturedCursorStack = var6.getMenu().getCarried().copy();
         this.soundify$capturedSlotStack = var1 != null && var1.hasItem() ? var1.getItem().copy() : ItemStack.EMPTY;
         this.soundify$capturedPaletteSlot = this.soundify$isPaletteSlot(var1);
         this.soundify$beforeClick = !this.soundify$capturedPaletteSlot
               && (var1 == null || var1 != this.destroyItemSlot)
               && Minecraft.getInstance().player != null
            ? InventoryInteractionSounds.capture(
               var6.getMenu(), Minecraft.getInstance().player.inventoryMenu, var1, var2, Minecraft.getInstance().player.getInventory()
            )
            : null;
         if (this.soundify$shouldSuppressDropItemDuringSlotPlacement(var1, var4)) {
            InventorySoundHandler.getInstance().suppressDropItemSoundOnce();
         }
      }
   }

   @Unique
   private boolean soundify$cursorStackWasRemoved(ItemStack var1) {
      if (var1.isEmpty()) {
         return true;
      } else {
         return !ItemStack.isSameItemSameComponents(this.soundify$capturedCursorStack, var1)
            ? true
            : var1.getCount() < this.soundify$capturedCursorStack.getCount();
      }
   }

   @Unique
   private boolean soundify$playPaletteSlotSound(InventorySoundHandler var1, ContainerInput var2, int var3, ItemStack var4, boolean var5) {
      if (!this.soundify$capturedPaletteSlot) {
         return false;
      }

      switch (var2) {
         case PICKUP:
         case QUICK_MOVE:
         case PICKUP_ALL:
            if (!this.soundify$capturedCursorStack.isEmpty() && var5) {
               if (this.soundify$cursorStackWasPlaced(var4)) {
                  var1.playDropSound();
               } else {
                  var1.playHoldSound();
               }
            } else if (this.soundify$capturedCursorStack.isEmpty() && var5 && !var4.isEmpty()) {
               var1.playHoldSound();
            }

            return true;
         case SWAP:
            if (!this.soundify$capturedSlotStack.isEmpty() && var3 >= 0) {
               var1.playSwapSound();
            }

            return true;
         case CLONE:
            if (var5 && !var4.isEmpty()) {
               var1.playHoldSound();
            }

            return true;
         case QUICK_CRAFT:
            if (var3 == 2 || var3 == 6 || var3 == 10) {
               var1.playDropSound();
            }

            return true;
         case THROW:
            if (!this.soundify$capturedSlotStack.isEmpty()) {
               var1.playDropItemSound();
            }

            return true;
         default:
            return true;
      }
   }
}
