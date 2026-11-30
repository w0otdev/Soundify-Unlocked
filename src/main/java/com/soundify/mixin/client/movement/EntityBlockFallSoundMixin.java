package com.soundify.mixin.client.movement;

import com.soundify.feature.block.BlockSoundTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class EntityBlockFallSoundMixin {
   @Inject(method = "playBlockFallSound", at = @At("HEAD"), cancellable = true)
   private void soundify$playConfiguredBlockFallSound(CallbackInfo var1) {
      LivingEntity var2 = (LivingEntity)(Object)this;
      if (var2.level().isClientSide() && !var2.isSilent()) {
         BlockPos var3 = BlockPos.containing(var2.getX(), var2.getY() - 0.2, var2.getZ());
         BlockState var4 = var2.level().getBlockState(var3);
         if (!var4.isAir()) {
            SoundEvent var5 = BlockSoundTypes.customFallSound(var4);
            if (var5 != null) {
               SoundType var6 = var4.getSoundType();
               var2.playSound(var5, var6.getVolume() * 0.5F, var6.getPitch() * 0.75F);
               var1.cancel();
            }
         }
      }
   }
}
