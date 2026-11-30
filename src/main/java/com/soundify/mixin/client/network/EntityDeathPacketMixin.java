package com.soundify.mixin.client.network;

import com.soundify.feature.combat.CombatSoundHandler;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class EntityDeathPacketMixin {
   @Shadow
   private ClientLevel level;
   private static final byte DEATH_EVENT_STATUS = 3;

   @Inject(
      method = "handleEntityEvent",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V",
         shift = Shift.AFTER
      )
   )
   private void soundify$onEntityDeathPacket(ClientboundEntityEventPacket var1, CallbackInfo var2) {
      if (this.level != null && var1.getEventId() == 3) {
         if (var1.getEntity(this.level) instanceof LivingEntity var4) {
            CombatSoundHandler.getInstance().onEntityDeathPacket(var4);
         }
      }
   }
}
