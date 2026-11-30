package com.soundify.mixin.client.network;

import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class FireballSpawnSoundMixin {
   @Inject(method = "handleAddEntity", at = @At("TAIL"))
   private void onSpawnPacket(ClientboundAddEntityPacket var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.level != null && var3.player != null) {
         double var4 = var1.getX();
         double var6 = var1.getY();
         double var8 = var1.getZ();
         EntityType var10 = var1.getType();
         String var11 = EntityType.getKey(var10).getPath();
         if ("fireball".equals(var11)) {
            double var12 = Math.sqrt(var3.player.distanceToSqr(var4, var6, var8));
            float var14 = 16.0F;
            float var15 = Math.max(0.1F, 1.0F - (float)(var12 / var14));
            var3.level
               .playSound(
                  var3.player,
                  var4,
                  var6,
                  var8,
                  BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundTriggers.get("fireball_spawn")),
                  SoundSource.HOSTILE,
                  var15,
                  1.0F
               );
         }
      }
   }
}
