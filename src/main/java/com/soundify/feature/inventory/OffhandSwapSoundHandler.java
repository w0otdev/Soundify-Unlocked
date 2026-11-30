package com.soundify.feature.inventory;

import net.minecraft.client.Minecraft;

public final class OffhandSwapSoundHandler {
   private static boolean keyWasDown;

   private OffhandSwapSoundHandler() {
   }

   public static void onClientTick(Minecraft var0) {
      boolean var1 = var0.options.keySwapOffhand.isDown();
      if (var1
         && !keyWasDown
         && var0.player != null
         && var0.level != null
         && var0.gui.screen() == null
         && (!var0.player.getMainHandItem().isEmpty() || !var0.player.getOffhandItem().isEmpty())) {
         InventorySoundHandler.getInstance().playOffhandSwapSound();
      }

      keyWasDown = var1;
   }
}
