package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public class CompactTowerSoundMixin {
   private long pendingTime;
   private BlockPos pendingChestPos = null;

   public CompactTowerSoundMixin() {
      this.pendingTime = 0L;
   }

   @Inject(method = "useItemOn", at = @At("RETURN"))
   private void afterInteractBlock(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      Minecraft var5 = Minecraft.getInstance();
      if (this.pendingChestPos != null && var5.level != null) {
         if (System.currentTimeMillis() - this.pendingTime > 100L) {
            this.pendingChestPos = null;
         } else {
            Block var6 = var5.level.getBlockState(this.pendingChestPos).getBlock();
            if ((var6 == Blocks.CHEST || var6 == Blocks.TRAPPED_CHEST) && var5.player != null) {
               SoundPlayback.playOnPlayerConfigured(var5.player, "tower", 0.7F);
            }

            this.pendingChestPos = null;
         }
      }
   }

   @Inject(method = "useItemOn", at = @At("HEAD"))
   private void onInteractBlock(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      Minecraft var5 = Minecraft.getInstance();
      if (var1 != null && var5.level != null) {
         ItemStack var6 = var1.getItemInHand(var2);
         if (!var6.isEmpty()) {
            Block var7 = Block.byItem(var6.getItem());
            if (var7 == Blocks.CHEST || var7 == Blocks.TRAPPED_CHEST) {
               String var8 = var6.getHoverName().getString().replaceAll("(?i)§.", "");
               if ("Compact Pop-up Tower".equals(var8)) {
                  BlockPos var9 = var3.getBlockPos().relative(var3.getDirection());
                  if (var5.level.getBlockState(var9).isAir()) {
                     this.pendingChestPos = var9;
                     this.pendingTime = System.currentTimeMillis();
                  }
               }
            }
         }
      }
   }
}
