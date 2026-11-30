package com.soundify.mixin.client.inventory;

import com.soundify.feature.inventory.InventoryInteractionSounds;
import com.soundify.feature.inventory.InventorySoundHandler;
import com.soundify.feature.inventory.QuickCraftSoundFeedback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public class InventorySlotClickSoundMixin {
   @Unique
   private InventoryInteractionSounds.Snapshot soundify$beforeClick;

   @Inject(method = "handleContainerInput(IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V", at = @At("HEAD"))
   private void onClickSlotHead(int var1, int var2, int var3, ContainerInput var4, Player var5, CallbackInfo var6) {
      this.soundify$beforeClick = null;
      AbstractContainerMenu var7 = this.soundify$currentMenu(var1, var4);
      if (var7 != null) {
         this.soundify$beforeClick = InventoryInteractionSounds.capture(var7, var7, this.soundify$slot(var7, var2), var2, var5.getInventory());
      }
   }

   @Unique
   private AbstractContainerMenu soundify$currentMenu(int var1, ContainerInput var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.player != null && var2 != null && !(var3.gui.screen() instanceof CreativeModeInventoryScreen)) {
         AbstractContainerMenu var4 = var3.player.containerMenu;
         return var4.containerId == var1 ? var4 : null;
      } else {
         return null;
      }
   }

   @Unique
   private Slot soundify$slot(AbstractContainerMenu var1, int var2) {
      return var2 >= 0 && var2 < var1.slots.size() ? var1.slots.get(var2) : null;
   }

   @Inject(method = "handleContainerInput(IIILnet/minecraft/world/inventory/ContainerInput;Lnet/minecraft/world/entity/player/Player;)V", at = @At("RETURN"))
   private void onClickSlotReturn(int var1, int var2, int var3, ContainerInput var4, Player var5, CallbackInfo var6) {
      InventoryInteractionSounds.Snapshot var7 = this.soundify$beforeClick;
      this.soundify$beforeClick = null;
      AbstractContainerMenu var8 = this.soundify$currentMenu(var1, var4);
      if (var7 != null && var8 != null && var7.menu() == var8) {
         InventoryInteractionSounds.Snapshot var9 = InventoryInteractionSounds.capture(var8, var8, this.soundify$slot(var8, var2), var2, var5.getInventory());
         InventorySoundHandler.getInstance()
            .playInteraction(
               InventoryInteractionSounds.classify(
                  var4, var3, var7, var9, Minecraft.getInstance().gui.screen() instanceof QuickCraftSoundFeedback var10 && var10.soundify$hasDragPreview()
               )
            );
      }
   }
}
