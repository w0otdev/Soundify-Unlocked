package com.soundify.sound.replacement;

import java.util.Map;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.Identifier;

final class PreparedSoundEventLookup {
   private volatile Map<Identifier, WeighedSoundEvents> events = Map.of();
   private volatile long generation;

   synchronized boolean publish(long var1, Map<Identifier, WeighedSoundEvents> var3) {
      if (var1 != this.generation) {
         return false;
      }

      this.events = Map.copyOf(var3);
      return true;
   }

   long generation() {
      return this.generation;
   }

   boolean isEmpty() {
      return this.events.isEmpty();
   }

   synchronized void invalidate() {
      this.generation++;
      this.events = Map.of();
   }

   WeighedSoundEvents get(Identifier var1) {
      return var1 == null ? null : this.events.get(var1);
   }
}
