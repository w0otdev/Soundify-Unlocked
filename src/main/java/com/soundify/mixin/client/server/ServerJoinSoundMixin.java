package com.soundify.mixin.client.server;

import com.soundify.feature.gui.hud.JoinHintHandler;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class ServerJoinSoundMixin {
   @Inject(method = "handleLogin", at = @At("TAIL"))
   private void soundify$onServerJoin(ClientboundLoginPacket var1, CallbackInfo var2) {
      JoinHintHandler.schedule();
   }
}
