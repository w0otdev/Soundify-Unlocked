package com.soundify.mixin.client.inventory;

import com.soundify.feature.inventory.CraftingSoundRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public class CraftingResultPickupSoundMixin {
   private final ThreadLocal<ItemStack> capturedResultStack = new ThreadLocal<>();

   @Inject(method = "handleContainerInput(IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V", at = @At("RETURN"))
   private void playCraftingResultSound(int var1, int var2, int var3, ContainerInput var4, Player var5, CallbackInfo var6) {
      AbstractContainerMenu var7 = this.soundify$getCurrentMenu(var1, var4);
      if (var7 != null && this.soundify$isCraftingResultSlot(var7, var2)) {
         ItemStack var8 = this.capturedResultStack.get();
         this.capturedResultStack.remove();
         if (var8 != null && !var8.isEmpty()) {
            switch (var4) {
               case PICKUP:
               case PICKUP_ALL:
               case QUICK_MOVE:
                  CraftingSoundRegistry.playCraftSound(var8);
            }
         }
      } else {
         this.capturedResultStack.remove();
      }
   }

   private boolean soundify$isCraftingResultSlot(AbstractContainerMenu var1, int var2) {
      return var2 >= 0 && var2 < var1.slots.size() && var1.slots.get(var2) instanceof ResultSlot;
   }

   private AbstractContainerMenu soundify$getCurrentMenu(int var1, ContainerInput var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.player == null || var2 == null) {
         return null;
      }

      if (var3.gui.screen() instanceof CreativeModeInventoryScreen) {
         return null;
      }

      AbstractContainerMenu var4 = var3.player.containerMenu;
      return var1 == var4.containerId ? var4 : null;
   }

   @Inject(method = "handleContainerInput(IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V", at = @At("HEAD"))
   private void captureCraftingResult(int var1, int var2, int var3, ContainerInput var4, Player var5, CallbackInfo var6) {
      AbstractContainerMenu var7 = this.soundify$getCurrentMenu(var1, var4);
      if (var7 != null && this.soundify$isCraftingResultSlot(var7, var2)) {
         this.capturedResultStack.set(var7.slots.get(var2).getItem().copy());
      } else {
         this.capturedResultStack.remove();
      }
   }
}
