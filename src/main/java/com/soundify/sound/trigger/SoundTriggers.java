package com.soundify.sound.trigger;

import com.soundify.sound.catalog.CustomSounds;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public final class SoundTriggers {
   private static final Map<String, String> TRIGGER_SOUND_IDS = createTriggerSoundIds();

   private static Map<String, String> createTriggerSoundIds() {
      LinkedHashMap var0 = new LinkedHashMap();
      var0.put("death_screen_respawn", "revive");
      var0.put("armor_run", "run");
      var0.put("keyboard_type", "type");
      var0.put("keyboard_backspace", "backtype");
      var0.put("inventory_pickup", "drop_item");
      var0.put("inventory_place", "place_inventory_slot");
      var0.put("inventory_hold", "hold_item");
      var0.put("inventory_swap", "swap_slot");
      return Collections.unmodifiableMap(var0);
   }

   public static SoundEvent byId(String var0) {
      String var1 = soundId(var0);
      return CustomSounds.byId(var1);
   }

   public static SoundEvent get(String var0) {
      String var1 = soundId(var0);
      return CustomSounds.get(var1);
   }

   public static SoundEvent resolve(String var0) {
      if (var0 != null && !var0.isBlank()) {
         SoundEvent var1 = byId(var0);
         if (var1 != null) {
            return var1;
         }

         Identifier var2 = Identifier.tryParse(soundId(var0));
         if (var2 == null) {
            return null;
         }

         SoundEvent var3 = BuiltInRegistries.SOUND_EVENT.getValue(var2);
         return var3 == null ? SoundEvent.createVariableRangeEvent(var2) : var3;
      } else {
         return null;
      }
   }

   private SoundTriggers() {
   }

   public static Map<String, String> triggerSoundIds() {
      return TRIGGER_SOUND_IDS;
   }

   public static String soundId(String var0) {
      return TRIGGER_SOUND_IDS.getOrDefault(var0, var0);
   }
}
