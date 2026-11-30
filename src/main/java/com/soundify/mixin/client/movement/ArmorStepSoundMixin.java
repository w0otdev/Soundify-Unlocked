package com.soundify.mixin.client.movement;

import com.soundify.feature.movement.ArmorStepSoundHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class ArmorStepSoundMixin {
   @Inject(method = "playCombinationStepSounds", at = @At("TAIL"))
   private void onPlayCombinationStepSounds(BlockState var1, BlockState var2, CallbackInfo var3) {
      Entity var4 = (Entity)(Object)this;
      if (var4 instanceof LivingEntity var5) {
         if (var4.level().isClientSide()) {
            ArmorStepSoundHandler.playMovementStepSounds(var5);
         }
      }
   }

   @Inject(method = "playStepSound", at = @At("TAIL"))
   private void onPlayStepSound(BlockPos var1, BlockState var2, CallbackInfo var3) {
      Entity var4 = (Entity)(Object)this;
      if (var4 instanceof LivingEntity var5) {
         if (var4.level().isClientSide()) {
            ArmorStepSoundHandler.playMovementStepSounds(var5);
         }
      }
   }
}
