package com.soundify.config;

import com.soundify.ui.config.ConfigScreens;
import net.minecraft.client.gui.screens.Screen;

@Deprecated(forRemoval = false)
public final class ConfigView {
   private ConfigView() {
   }

   public static boolean isConfigScreen(Screen var0) {
      return ConfigScreens.isConfigScreen(var0);
   }

   public static Screen create(Screen var0) {
      return ConfigScreens.create(var0);
   }
}
