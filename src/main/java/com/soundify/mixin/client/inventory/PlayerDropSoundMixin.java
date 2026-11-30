package com.soundify.mixin.client.inventory;

import com.soundify.feature.inventory.InventorySoundHandler;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public abstract class PlayerDropSoundMixin {
   @Inject(method = "dropItem", at = @At("HEAD"))
   private void onDropSelectedItem(LocalPlayer var1, boolean var2, CallbackInfo var3) {
      ItemStack var4 = var1.getMainHandItem();
      if (!var4.isEmpty()) {
         InventorySoundHandler.getInstance().playDropItemSound();
      }
   }
}
