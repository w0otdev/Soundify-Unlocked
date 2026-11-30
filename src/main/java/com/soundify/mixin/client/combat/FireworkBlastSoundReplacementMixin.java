package com.soundify.mixin.client.combat;

import com.soundify.feature.item.crossbow.FireworkCrossbowSoundTracker;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.FireworkParticles.Starter;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Starter.class)
public class FireworkBlastSoundReplacementMixin {
   @Unique
   private boolean soundify$isFireworkBlastSound(SoundEvent var1) {
      return var1 == SoundEvents.FIREWORK_ROCKET_BLAST
         || var1 == SoundEvents.FIREWORK_ROCKET_BLAST_FAR
         || var1 == SoundEvents.FIREWORK_ROCKET_LARGE_BLAST
         || var1 == SoundEvents.FIREWORK_ROCKET_LARGE_BLAST_FAR;
   }

   @Redirect(
      method = "tick",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;playLocalSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V"
      )
   )
   private void soundify$replaceCrossbowFireworkBlast(
      ClientLevel var1, double var2, double var4, double var6, SoundEvent var8, SoundSource var9, float var10, float var11, boolean var12
   ) {
      if (this.soundify$isFireworkBlastSound(var8) && FireworkCrossbowSoundTracker.consumeFireworkBlast(Minecraft.getInstance(), var2, var4, var6)) {
         SoundPlayback.playLocalConfigured(
            var1, var2, var4, var6, SoundTriggers.get("firework_impact"), var9, var10, SoundPlayback.applyConfiguredPitch("firework_impact", var11), var12
         );
      } else {
         var1.playLocalSound(var2, var4, var6, var8, var9, var10, var11, var12);
      }
   }
}
