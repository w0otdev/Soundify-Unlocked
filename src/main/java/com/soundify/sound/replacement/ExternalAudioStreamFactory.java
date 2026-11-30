package com.soundify.sound.replacement;

import java.io.IOException;
import java.nio.file.Path;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.resources.Identifier;

public final class ExternalAudioStreamFactory {
   public static boolean hasSource(Identifier var0) {
      return CustomSoundReplacements.hasExternalStream(var0);
   }

   private ExternalAudioStreamFactory() {
   }

   public static Path sourcePath(Identifier var0) {
      return CustomSoundReplacements.externalStreamPath(var0);
   }

   public static boolean shouldStream(Identifier var0) {
      return CustomSoundReplacements.shouldStream(var0);
   }

   public static AudioStream open(Identifier var0, boolean var1) throws IOException {
      return CustomSoundReplacements.openExternalStream(var0, var1);
   }
}
