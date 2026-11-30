package com.soundify.sound.catalog;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public final class SoundEventRegistry {
   public static final String MOD_ID = "soundify-reborn";
   private static final Map<String, SoundEvent> MOD_EVENTS = new LinkedHashMap<>();

   public static SoundEvent vanilla(Holder<SoundEvent> var0) {
      return (SoundEvent)var0.value();
   }

   public static SoundEvent register(String var0) {
      Identifier var1 = id(var0);
      SoundEvent var2 = BuiltInRegistries.SOUND_EVENT.getValue(var1);
      if (var2 != null) {
         MOD_EVENTS.put(var0, var2);
         return var2;
      } else {
         SoundEvent var3 = SoundEvent.createVariableRangeEvent(var1);
         SoundEvent var4 = Registry.register(BuiltInRegistries.SOUND_EVENT, var1, var3);
         MOD_EVENTS.put(var0, var4);
         return var4;
      }
   }

   private SoundEventRegistry() {
   }

   public static Identifier id(String var0) {
      return Identifier.fromNamespaceAndPath("soundify-reborn", var0);
   }

   public static Collection<String> ids() {
      return Collections.unmodifiableSet(MOD_EVENTS.keySet());
   }

   public static SoundEvent get(String var0) {
      return MOD_EVENTS.get(var0);
   }
}
