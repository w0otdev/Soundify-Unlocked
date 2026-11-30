package com.soundify.mixin.client.gui;

import com.soundify.feature.inventory.RejectSoundHandler;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.world.inventory.MerchantMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MerchantScreen.class)
public class MerchantRejectSoundMixin {
   @Inject(
      method = "postButtonClick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/MerchantMenu;tryMoveItems(I)V", shift = Shift.AFTER)
   )
   private void soundify$playRejectWhenTradeCannotAutoFill(CallbackInfo var1) {
      MerchantScreen var2 = (MerchantScreen)(Object)this;
      MerchantMenu var3 = var2.getMenu();
      if (RejectSoundHandler.isMerchantAutoFillAccepted(var3)) {
         RejectSoundHandler.playAccept();
      } else if (RejectSoundHandler.isMerchantAutoFillRejected(var3)) {
         RejectSoundHandler.play();
      }
   }
}
