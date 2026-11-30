package com.soundify.feature.item.elytra;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.player.LocalPlayer;

public final class ElytraFlightSoundHandler {
   private static final SoundPitch ELYTRA_OPEN_PITCH = new SoundPitch("elytra_use");

   private ElytraFlightSoundHandler() {
   }

   public static void onFallFlyingStarted(LocalPlayer var0) {
      if (var0 != null && var0.level() != null) {
         float var1 = ELYTRA_OPEN_PITCH.next(var0.level().getRandom());
         SoundPlayback.playOnPlayerConfigured(var0, SoundTriggers.get("elytra_use"), 0.9F, var1);
      }
   }
}
