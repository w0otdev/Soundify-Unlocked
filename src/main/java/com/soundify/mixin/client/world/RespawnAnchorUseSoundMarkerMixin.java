package com.soundify.mixin.client.world;

import com.soundify.feature.block.RespawnAnchorExplosionTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RespawnAnchorBlock.class)
public class RespawnAnchorUseSoundMarkerMixin {
   @Inject(method = "useWithoutItem", at = @At("HEAD"))
   private void soundify$markPotentialExplosion(
      BlockState var1, Level var2, BlockPos var3, Player var4, BlockHitResult var5, CallbackInfoReturnable<InteractionResult> var6
   ) {
      if (var2.isClientSide() && var4 == Minecraft.getInstance().player && var1.getValue(RespawnAnchorBlock.CHARGE) != 0) {
         RespawnAnchorExplosionTracker.mark(var3);
      }
   }
}
