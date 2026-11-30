package com.soundify.sound.trigger;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.inventory.MenuType;

public class ScreenSoundRegistry {
   private static final Map<MenuType<?>, ScreenSoundData> SCREEN_SOUNDS = new HashMap<>();

   public static ScreenSoundData getSoundDataForScreen(MenuType<?> var0) {
      return SCREEN_SOUNDS.get(var0);
   }

   private static void register(MenuType<?> var0, ScreenSoundData var1) {
      SCREEN_SOUNDS.put(var0, var1);
   }

   public static boolean hasCustomSound(MenuType<?> var0) {
      return SCREEN_SOUNDS.containsKey(var0);
   }

   static {
      register(MenuType.ANVIL, new ScreenSoundData(SoundTriggers.get("anvil_open")));
      register(MenuType.BEACON, new ScreenSoundData(SoundTriggers.get("beacon_open")));
      register(MenuType.BREWING_STAND, new ScreenSoundData(SoundTriggers.get("brewing_stand_open")));
      register(MenuType.CARTOGRAPHY_TABLE, new ScreenSoundData(SoundTriggers.get("cartography_table_open")));
      register(MenuType.CRAFTING, new ScreenSoundData(SoundTriggers.get("crafting_table_open")));
      register(MenuType.CRAFTER_3x3, new ScreenSoundData(SoundTriggers.get("crafter_open")));
      register(MenuType.ENCHANTMENT, new ScreenSoundData(SoundTriggers.get("enchanting_table_open")));
      register(MenuType.FURNACE, new ScreenSoundData(SoundTriggers.get("furnace_open")));
      register(MenuType.BLAST_FURNACE, new ScreenSoundData(SoundTriggers.get("blast_furnace_open")));
      register(MenuType.GRINDSTONE, new ScreenSoundData(SoundTriggers.get("grindstone_open")));
      register(MenuType.LECTERN, new ScreenSoundData(SoundTriggers.get("lectern_open")));
      register(MenuType.LOOM, new ScreenSoundData(SoundTriggers.get("loom_open")));
      register(MenuType.GENERIC_3x3, new ScreenSoundData(SoundTriggers.get("container_open")));
      register(MenuType.HOPPER, new ScreenSoundData(SoundTriggers.get("hopper_open")));
      register(MenuType.SMITHING, new ScreenSoundData(SoundTriggers.get("smithing_table_open")));
      register(MenuType.SMOKER, new ScreenSoundData(SoundTriggers.get("smoker_open")));
      register(MenuType.STONECUTTER, new ScreenSoundData(SoundTriggers.get("stonecutter_open")));
   }

   public static SoundEvent getSoundForScreen(MenuType<?> var0) {
      ScreenSoundData var1 = SCREEN_SOUNDS.get(var0);
      return var1 != null ? var1.getSound() : null;
   }
}
