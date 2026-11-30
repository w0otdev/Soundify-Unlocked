package com.soundify.mixin.client.inventory;

import com.soundify.feature.inventory.HotbarSelectSoundHandler;
import com.soundify.feature.item.bow.BowUseSoundState;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Inventory.class)
public abstract class HotbarSelectionSoundMixin {
   @Shadow
   public Player player;
   @Unique
   private int soundify$lastSlot = -1;

   @Shadow
   public abstract ItemStack getItem(int var1);

   @Unique
   private void soundify$playSlotChangeSound() {
      if (this.player instanceof LocalPlayer var1) {
         Inventory var5 = (Inventory)(Object)this;
         int var3 = var5.getSelectedSlot();
         if (var3 != this.soundify$lastSlot) {
            this.soundify$lastSlot = var3;
            ItemStack var4 = var5.getItem(var3);
            if (!var4.isEmpty()) {
               HotbarSelectSoundHandler.playItemSelectSound(var1, var4);
            }
         }
      }
   }

   @Shadow
   public abstract int getSelectedSlot();

   @Inject(method = "setSelectedSlot(I)V", at = @At("HEAD"))
   private void soundify$markBowUseCancelledBySlotSwitch(int var1, CallbackInfo var2) {
      if (this.player instanceof LocalPlayer var3
         && var1 != this.getSelectedSlot()
         && var3.isUsingItem()
         && var3.getUsedItemHand() == InteractionHand.MAIN_HAND
         && var3.getActiveItem().is(Items.BOW)) {
         BowUseSoundState.markHotbarSwapCancel();
      }
   }

   @Inject(method = "setItem", at = @At("HEAD"))
   private void onSetStack(int var1, ItemStack var2, CallbackInfo var3) {
      if (this.player instanceof LocalPlayer && var1 == this.getSelectedSlot()) {
         ItemStack var4 = this.getItem(var1);
         if (!var2.isEmpty() && !ItemStack.isSameItem(var4, var2)) {
            HotbarSelectSoundHandler.playItemSelectSound(this.player, var2);
         }
      }
   }

   @Inject(method = "setSelectedSlot(I)V", at = @At("TAIL"))
   private void onSetSelectedSlot(int var1, CallbackInfo var2) {
      this.soundify$playSlotChangeSound();
   }
}
