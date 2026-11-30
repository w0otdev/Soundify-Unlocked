package com.soundify.mixin.client.gui;

import com.soundify.feature.inventory.RejectSoundHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.EnchantmentScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.inventory.EnchantmentMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantmentScreen.class)
public class EnchantmentRejectSoundMixin {
   @Unique
   private boolean soundify$wasAccepting;
   @Unique
   private boolean soundify$suppressRejectUntilNeutral;
   private static final int soundify$ENCHANTMENT_IMAGE_WIDTH = 176;
   @Unique
   private int soundify$rejectFrames;
   private static final int soundify$REJECT_STABLE_FRAMES = 3;
   private static final int soundify$ENCHANTMENT_IMAGE_HEIGHT = 166;
   @Unique
   private boolean soundify$rejectSoundPlayed;

   private boolean soundify$isOverAnyEnchantOption(EnchantmentScreen var1, MouseButtonEvent var2) {
      int var3 = (var1.width - 176) / 2;
      int var4 = (var1.height - 166) / 2;

      for (int var5 = 0; var5 < 3; var5++) {
         double var6 = var2.x() - (var3 + 60);
         double var8 = var2.y() - (var4 + 14 + 19 * var5);
         if (var6 >= 0.0 && var8 >= 0.0 && var6 < 108.0 && var8 < 19.0) {
            return true;
         }
      }

      return false;
   }

   @Inject(method = "extractBackground", at = @At("RETURN"))
   private void soundify$playEnchantStateSound(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      EnchantmentScreen var6 = (EnchantmentScreen)(Object)this;
      EnchantmentMenu var7 = var6.getMenu();
      if (RejectSoundHandler.isEnchantmentPending(var7)) {
         this.soundify$resetRejectState();
      } else {
         boolean var8 = RejectSoundHandler.isEnchantmentAccepted(var7);
         if (var8 && !this.soundify$wasAccepting) {
            RejectSoundHandler.playAccept();
         }

         this.soundify$wasAccepting = var8;
         if (var8) {
            this.soundify$suppressRejectUntilNeutral = true;
            this.soundify$resetRejectState();
         } else {
            boolean var9 = RejectSoundHandler.isEnchantmentRejected(var7);
            if (!var9) {
               this.soundify$suppressRejectUntilNeutral = false;
               this.soundify$resetRejectState();
            } else if (this.soundify$suppressRejectUntilNeutral) {
               this.soundify$resetRejectState();
            } else {
               this.soundify$rejectFrames++;
               if (this.soundify$rejectFrames >= 3 && !this.soundify$rejectSoundPlayed) {
                  RejectSoundHandler.play();
                  this.soundify$rejectSoundPlayed = true;
               }
            }
         }
      }
   }

   @Unique
   private void soundify$resetRejectState() {
      this.soundify$rejectFrames = 0;
      this.soundify$rejectSoundPlayed = false;
   }

   @Inject(method = "mouseClicked", at = @At("HEAD"))
   private void soundify$playRejectForDisabledEnchantOptions(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      EnchantmentScreen var4 = (EnchantmentScreen)(Object)this;
      EnchantmentMenu var5 = var4.getMenu();
      if (this.soundify$isOverAnyEnchantOption(var4, var1)) {
         if (RejectSoundHandler.isEnchantmentRejected(var5)) {
            RejectSoundHandler.play();
         }
      }
   }
}
