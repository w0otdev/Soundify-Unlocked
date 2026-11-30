package com.soundify.mixin.client.inventory;

import com.soundify.feature.inventory.RejectSoundHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public class AnvilRejectSoundMixin {
   @Inject(
      method = "slotClicked(Lnet/minecraft/world/inventory/Slot;ILnet/minecraft/client/input/MouseButtonEvent;Lnet/minecraft/world/inventory/ContainerInput;)V",
      at = @At("HEAD")
   )
   private void soundify$playRejectForAnvilResult(Slot var1, int var2, MouseButtonEvent var3, ContainerInput var4, CallbackInfo var5) {
      AbstractContainerScreen var6 = (AbstractContainerScreen)(Object)this;
      if ((Object)this instanceof AnvilScreen && var6.getMenu() instanceof AnvilMenu var8) {
         if ((var2 == 2 || var1 != null && var1.index == 2) && this.soundify$isResultPickup(var4)) {
            LocalPlayer var9 = Minecraft.getInstance().player;
            if (var9 != null && RejectSoundHandler.isAnvilRejected(var8)) {
               RejectSoundHandler.play();
            }
         }
      }
   }

   private boolean soundify$isResultPickup(ContainerInput var1) {
      return var1 == ContainerInput.PICKUP || var1 == ContainerInput.QUICK_MOVE;
   }
}
