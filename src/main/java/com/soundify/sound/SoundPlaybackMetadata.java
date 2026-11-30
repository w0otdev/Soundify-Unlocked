package com.soundify.sound;

import com.soundify.sound.catalog.CustomSounds;
import com.soundify.sound.replacement.CustomSoundReplacements;
import net.minecraft.resources.Identifier;

public final class SoundPlaybackMetadata {
   public static boolean isNonDirectional(Identifier var0) {
      CustomSounds.SoundEntry var1 = entry(var0);
      return var1 != null && !var1.vanilla() && !var1.direction();
   }

   public static CustomSounds.SoundEntry entry(Identifier var0) {
      return var0 == null ? null : CustomSounds.entry(CustomSoundReplacements.volumeSoundId(var0));
   }

   private SoundPlaybackMetadata() {
   }
}
