package com.soundify.mixin.client.combat;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class MaceWindBurstSoundMixin {
   @Shadow
   private ClientLevel level;

   @Inject(method = "handleExplosion", at = @At("TAIL"))
   private void soundify$onWindBurst(ClientboundExplodePacket var1, CallbackInfo var2) {
      if (this.level != null
         && var1.playSound()
         && Float.compare(var1.radius(), 3.5F) == 0
         && var1.explosionSound().value().location().equals(SoundEvents.WIND_CHARGE_BURST.value().location())) {
         Vec3 var3 = var1.center();
         SoundPlayback.playLocalConfigured(this.level, var3.x(), var3.y(), var3.z(), "mace_wind_burst", SoundSource.PLAYERS, 1.0F, false);
      }
   }
}
