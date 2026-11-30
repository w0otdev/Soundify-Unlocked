package com.soundify.ui;

import com.mojang.blaze3d.platform.Window;
import com.soundify.config.SoundifyConfig;
import com.soundify.ui.config.ConfigScreens;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class UiScale {

   public static boolean refresh() {
      Minecraft var0 = Minecraft.getInstance();
      Window var1 = var0.getWindow();
      int var2 = var1.calculateScale(var0.options.guiScale().get(), var0.isEnforceUnicode());
      if (var1.getGuiScale() != resolve(var2)) {
         var0.resizeGui();
         return true;
      } else {
         return false;
      }
   }

   public static int resolve(int var0) {
      Minecraft var1 = Minecraft.getInstance();
      Screen var2 = var1.gui.screen();
      SoundifyConfig var3 = SoundifyConfig.get();
      if (!var3.followVanillaGuiScale() && ConfigScreens.isConfigScreen(var2)) {
         var0 = var1.getWindow().calculateScale(var3.guiScale(), false);
      }

      return var0;
   }

   private UiScale() {
   }
}
