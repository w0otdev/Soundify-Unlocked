package com.soundify.ui.config;

import com.soundify.sound.SoundPlayback;
import java.util.Random;
import net.minecraft.client.gui.screens.Screen;

public final class ConfigScreens {

   public static boolean isConfigScreen(Screen var0) {
      return var0 instanceof ConfigScreen
         || var0 instanceof ConfigGuideScreen
         || var0 instanceof ReverbSettingsScreen
         || var0 instanceof CustomSoundEditScreen
         || var0 instanceof SoundFolderPickerScreen;
   }

   public static Screen create(Screen var0) {
      SoundPlayback.playUiConfigured("config_open", 1.0F, 1.0F);
      return new ConfigScreen(var0);
   }

   private ConfigScreens() {
   }
}
