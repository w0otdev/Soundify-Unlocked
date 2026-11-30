package com.soundify.feature.movement;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.player.LocalPlayer;

public final class WaterSwimSoundHandler {
   private static final SoundPitch WATER_SWIM_PITCH = new SoundPitch("water_crawl");

   private WaterSwimSoundHandler() {
   }

   public static void onWaterSwimmingStarted(LocalPlayer var0) {
      if (var0 != null && var0.level() != null) {
         float var1 = WATER_SWIM_PITCH.next(var0.level().getRandom());
         SoundPlayback.playOnPlayerConfigured(var0, SoundTriggers.get("water_crawl"), 0.8F, var1);
      }
   }
}
