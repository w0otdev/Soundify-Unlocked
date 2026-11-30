package com.soundify.mixin.client.network;

import com.soundify.feature.item.FishingCatchSoundTracker;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class FishingCatchSoundMixin {
   @Inject(method = "handleAddEntity", at = @At("TAIL"))
   private void soundify$onFishingLoot(ClientboundAddEntityPacket var1, CallbackInfo var2) {
      FishingCatchSoundTracker.onLootSpawn(var1);
   }
}
