package com.soundify.ui.config;

import com.soundify.config.SoundifyConfig;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

final class ConfigSoundReload {
   private ConfigSoundReload.Snapshot applied;

   void applyOnClose(SoundifyConfig var1, Runnable var2) {
      ConfigSoundReload.Snapshot var3 = ConfigSoundReload.Snapshot.capture(var1);
      if (!var3.equals(this.applied)) {
         this.applied = var3;
         var2.run();
      }
   }

   ConfigSoundReload(SoundifyConfig var1) {
      this.applied = ConfigSoundReload.Snapshot.capture(var1);
   }

   private record Snapshot(Map<String, List<String>> replacements, Map<String, String> library, Map<String, ConfigSoundReload.Trim> trims) {
      private static byte[] sbjesravjmlynzc() {
         return new byte[0];
      }

      static ConfigSoundReload.Snapshot capture(SoundifyConfig var0) {
         HashMap var1 = new HashMap();
         if (var0.customSoundTrims != null) {
            var0.customSoundTrims.forEach((var1x, var2) -> {
               if (var2 != null) {
                  ConfigSoundReload.Trim var3x = new ConfigSoundReload.Trim(var2.start, var2.end, var2.fadeIn, var2.fadeOut);
                  var1.put(var1x, var3x);
               }
            });
         }

         var var3 = Map.copyOf(var0.customSoundFolders());
         var var4 = Map.copyOf(var1);
         return new ConfigSoundReload.Snapshot(Map.copyOf(var0.replacementSources()), var3, var4);
      }

      static {
         ByteBuffer.wrap(sbjesravjmlynzc()).asCharBuffer().toString();

      }
   }

   private record Trim(float start, float end, float fadeIn, float fadeOut) {
      static {

      }
   }
}
