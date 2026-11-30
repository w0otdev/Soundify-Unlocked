package com.soundify.sound.replacement;

import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.client.resources.sounds.SoundEventRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;

public final class ReplacementEventRegistry {
   public static boolean resourceGateOpen() {
      return CustomSoundReplacements.resourceGateOpen();
   }

   public static void initialize() {
      CustomSoundReplacements.initialize();
   }

   private ReplacementEventRegistry() {
   }

   public static void applyTo(Map<Identifier, Resource> var0, BiConsumer<Identifier, SoundEventRegistration> var1) {
      CustomSoundReplacements.applyTo(var0, var1);
   }
}
