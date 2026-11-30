package com.soundify.mixin.client.movement;

import com.soundify.feature.block.BlockSoundTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Entity.class)
public abstract class EntityBlockStepSoundMixin {
   @ModifyArg(
      method = {"playStepSound", "playCombinationStepSounds", "playMuffledStepSound"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"),
      index = 0
   )
   private SoundEvent soundify$blockStepSound(SoundEvent var1) {
      Entity var2 = (Entity)(Object)this;
      return !var2.level().isClientSide() ? var1 : BlockSoundTypes.stepSound(var1, var2.isSprinting());
   }
}
