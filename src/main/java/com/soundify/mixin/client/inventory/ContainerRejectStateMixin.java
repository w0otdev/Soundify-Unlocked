package com.soundify.mixin.client.inventory;

import com.soundify.feature.inventory.RejectSoundHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerMenu.class)
public class ContainerRejectStateMixin {
   @Unique
   private boolean soundify$wasAccepting;
   @Unique
   private boolean soundify$wasRejecting;

   @Inject(method = "setData", at = @At("RETURN"))
   private void soundify$playRejectWhenDataRejects(int var1, int var2, CallbackInfo var3) {
      this.soundify$updateRejectState();
   }

   @Unique
   private boolean soundify$isRejecting(AbstractContainerMenu var1) {
      return var1 instanceof AnvilMenu var2 ? RejectSoundHandler.isAnvilRejected(var2) : false;
   }

   @Unique
   private void soundify$updateRejectState() {
      AbstractContainerMenu var1 = (AbstractContainerMenu)(Object)this;
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player != null && var2.player.containerMenu == var1) {
         boolean var3 = this.soundify$isRejecting(var1);
         if (var3 && !this.soundify$wasRejecting) {
            RejectSoundHandler.play();
         }

         boolean var4 = this.soundify$isAccepting(var1);
         if (var4 && !this.soundify$wasAccepting) {
            RejectSoundHandler.playAccept();
         }

         this.soundify$wasRejecting = var3;
         this.soundify$wasAccepting = var4;
      } else {
         this.soundify$wasRejecting = false;
         this.soundify$wasAccepting = false;
      }
   }

   @Inject(method = "setItem", at = @At("RETURN"))
   private void soundify$playRejectWhenSlotRejects(int var1, int var2, ItemStack var3, CallbackInfo var4) {
      this.soundify$updateRejectState();
   }

   @Unique
   private boolean soundify$isAccepting(AbstractContainerMenu var1) {
      return var1 instanceof AnvilMenu var2 ? RejectSoundHandler.isAnvilAccepted(var2) : false;
   }
}
