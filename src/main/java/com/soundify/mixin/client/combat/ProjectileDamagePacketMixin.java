package com.soundify.mixin.client.combat;

import com.soundify.feature.combat.CombatSoundHandler;
import com.soundify.feature.item.arrow.LocalArrowEntityImpactTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class ProjectileDamagePacketMixin {
   @Inject(
      method = "handleDamageEvent",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V",
         shift = Shift.AFTER
      )
   )
   private void soundify$confirmLocalProjectileDamage(ClientboundDamageEventPacket var1, CallbackInfo var2) {
      CombatSoundHandler.getInstance().onLocalProjectileDamageConfirmed(var1.sourceDirectId(), var1.entityId());
      Minecraft var3 = Minecraft.getInstance();
      if (var3.level != null) {
         CombatSoundHandler.getInstance().onSpearDamageConfirmed(var1.entityId(), var1.sourceDirectId(), var1.getSource(var3.level));
         Entity var4 = var3.level.getEntity(var1.sourceDirectId());
         Entity var5 = var3.level.getEntity(var1.entityId());
         if (var4 instanceof AbstractArrow var6 && var5 != null) {
            LocalArrowEntityImpactTracker.record(var6, var5);
         }
      }
   }
}
