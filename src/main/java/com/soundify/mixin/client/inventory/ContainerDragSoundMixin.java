package com.soundify.mixin.client.inventory;

import com.soundify.feature.inventory.InventoryInteractionSounds;
import com.soundify.feature.inventory.InventorySoundHandler;
import com.soundify.feature.inventory.QuickCraftSoundFeedback;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractContainerScreen.class)
public abstract class ContainerDragSoundMixin implements QuickCraftSoundFeedback {
   @Shadow
   protected boolean isQuickCrafting;
   @Final
   @Shadow
   protected AbstractContainerMenu menu;
   @Unique
   private boolean soundify$dragPreview;
   @Shadow
   private int quickCraftingType;

   @Inject(method = "mouseReleased(Lnet/minecraft/client/input/MouseButtonEvent;)Z", at = @At("RETURN"))
   private void soundify$finishDrag(MouseButtonEvent var1, CallbackInfoReturnable<Boolean> var2) {
      this.soundify$dragPreview = false;
   }

   @Inject(method = "mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z", at = @At("HEAD"))
   private void soundify$startClick(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      this.soundify$dragPreview = false;
   }

   @Invoker("getHoveredSlot")
   protected abstract Slot soundify$getHoveredSlot(double var1, double var3);

   @Inject(
      method = "mouseDragged(Lnet/minecraft/client/input/MouseButtonEvent;DD)Z",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;recalculateQuickCraftRemaining()V",
         shift = Shift.AFTER
      )
   )
   private void soundify$onSlotAdded(MouseButtonEvent var1, double var2, double var4, CallbackInfoReturnable<Boolean> var6) {
      if (this.isQuickCrafting && (this.quickCraftingType == 0 || this.quickCraftingType == 1)) {
         Slot var7 = this.soundify$getHoveredSlot(var1.x(), var1.y());
         if (var7 == null || var7.getItem().getCount() >= var7.getMaxStackSize(this.menu.getCarried())) {
            return;
         }

         this.soundify$dragPreview = true;
         InventorySoundHandler.getInstance().playInteraction(InventoryInteractionSounds.Sound.DISTRIBUTE);
      }
   }

   @Inject(method = "removed", at = @At("HEAD"))
   private void soundify$closeScreen(CallbackInfo var1) {
      this.soundify$dragPreview = false;
   }

   @Override
   public boolean soundify$hasDragPreview() {
      return this.soundify$dragPreview;
   }
}
