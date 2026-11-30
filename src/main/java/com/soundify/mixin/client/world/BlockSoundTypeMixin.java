package com.soundify.mixin.client.world;

import com.soundify.feature.block.BlockSoundTypes;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockStateBase.class)
public class BlockSoundTypeMixin {
   @Inject(method = "getSoundType", at = @At("HEAD"), cancellable = true)
   private void soundify$useCustomBlockSoundType(CallbackInfoReturnable<SoundType> var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2 != null && var2.isSameThread()) {
         SoundType var3 = BlockSoundTypes.forState((BlockState)(Object)this);
         if (var3 != null) {
            var1.setReturnValue(var3);
         }
      }
   }
}
