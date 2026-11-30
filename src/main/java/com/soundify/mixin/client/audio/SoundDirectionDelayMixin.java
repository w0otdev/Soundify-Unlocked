package com.soundify.mixin.client.audio;

import com.soundify.sound.SoundPlaybackMetadata;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ClientLevel.class)
public abstract class SoundDirectionDelayMixin {
   @ModifyVariable(
      method = "playSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZJ)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private boolean soundify$useDistance(
      boolean var1, double var2, double var4, double var6, SoundEvent var8, SoundSource var9, float var10, float var11, boolean var12, long var13
   ) {
      return var1 && !SoundPlaybackMetadata.isNonDirectional(var8.location());
   }
}
