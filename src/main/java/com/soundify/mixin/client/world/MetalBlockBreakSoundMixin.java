package com.soundify.mixin.client.world;

import com.soundify.feature.block.MetalBlockBreakSoundTargets;
import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelEventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(LevelEventHandler.class)
public class MetalBlockBreakSoundMixin {
   @Unique
   private static final SoundPitch soundify$metalDigPitch = new SoundPitch("metal_dig");

   @Redirect(
      method = "levelEvent",
      slice = @Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/Block;stateById(I)Lnet/minecraft/world/level/block/state/BlockState;",
            ordinal = 0
         ),
         to = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/multiplayer/ClientLevel;addDestroyBlockEffect(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V"
         )
      ),
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;playLocalSound(Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V"
      )
   )
   private void soundify$replaceMetalBlockBreakSound(
      ClientLevel var1, BlockPos var2, SoundEvent var3, SoundSource var4, float var5, float var6, boolean var7, int var8, BlockPos var9, int var10
   ) {
      if (var8 != 2001) {
         var1.playLocalSound(var2, var3, var4, var5, var6, var7);
      } else {
         BlockState var11 = Block.stateById(var10);
         if (MetalBlockBreakSoundTargets.isTargetBlock(var11)) {
            float var12 = soundify$metalDigPitch.next(var1.getRandom());
            SoundPlayback.playLocalConfigured(var1, var2.getX(), var2.getY(), var2.getZ(), SoundTriggers.get("metal_dig"), var4, var5, var12, var7);
         } else {
            var1.playLocalSound(var2, var3, var4, var5, var6, var7);
         }
      }
   }
}
