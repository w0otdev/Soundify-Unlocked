package com.soundify.mixin.client.network;

import com.soundify.feature.combat.CombatSoundHandler;
import com.soundify.feature.item.projectile.EnderPearlImpactSound;
import com.soundify.feature.item.projectile.ProjectileImpactSoundHandler;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class ProjectileRemoveImpactSoundMixin {
   @Shadow
   private ClientLevel level;

   @Inject(
      method = "handleRemoveEntities",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V",
         shift = Shift.AFTER
      )
   )
   private void soundify$playProjectileImpactOnRemove(ClientboundRemoveEntitiesPacket var1, CallbackInfo var2) {
      if (this.level != null) {
         ArrayList<Entity> var3 = new ArrayList<>();
         IntListIterator var4 = var1.entityIds().iterator();

         while (var4.hasNext()) {
            int var5 = (Integer)var4.next();
            Entity var6 = this.level.getEntity(var5);
            if (var6 != null) {
               var3.add(var6);
            }
         }

         Runnable var7 = () -> {
            for (Entity var2x : var3) {
               if (var2x instanceof EnderPearlImpactSound var3x) {
                  var3x.soundify$onServerRemoval();
               }

               if (var2x instanceof AbstractArrow var4x) {
                  CombatSoundHandler.getInstance().onLocalProjectileImpact(var4x);
               }

               ProjectileImpactSoundHandler.onEntityRemoved(var2x);
            }
         };
         Minecraft var8 = Minecraft.getInstance();
         if (var8.isSameThread()) {
            var7.run();
         } else {
            var8.execute(var7);
         }
      }
   }
}
