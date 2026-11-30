package com.soundify.client;

import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import com.soundify.client.lifecycle.SoundifyClientStartup;
import com.soundify.feature.gui.hud.JoinHintHandler;
import com.soundify.ui.config.ConfigScreens;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class SoundifyClient implements ClientModInitializer {
   private static final String OPEN_CONFIG_KEY_LABEL = "Open Soundify Config";
   private static final Category SOUNDIFY_CATEGORY = Category.register(Identifier.fromNamespaceAndPath("soundify-reborn", "soundify_reborn"));
   private static final KeyMapping OPEN_CONFIG_KEY = KeyMappingHelper.registerKeyMapping(
      new KeyMapping("key.soundify.config", resolveKeyType(), 14, SOUNDIFY_CATEGORY)
   );

   private static Type resolveKeyType() {
      try {
         return (Type)Type.class.getField("KEYSYM").get(null);
      } catch (Throwable var1) {
         try {
            return (Type)Type.class.getField("KEYBOARD").get(null);
         } catch (Throwable var0) {
            return Type.values()[0];
         }
      }
   }

   public void onInitializeClient() {
      SoundifyClientStartup.initialize();
   }

   public static void setOpenConfigKey(Key var0) {
      OPEN_CONFIG_KEY.setKey(var0);
      KeyMapping.resetMapping();
      Minecraft.getInstance().options.save();
   }

   public static boolean consumeOpenConfigKey() {
      return OPEN_CONFIG_KEY.consumeClick();
   }

   public static Component openConfigKeyLabel() {
      return OPEN_CONFIG_KEY.getTranslatedKeyMessage();
   }

   public static void openConfig(Screen var0) {
      JoinHintHandler.markConfigOpened();
      Minecraft.getInstance().gui.setScreen(ConfigScreens.create(var0));
   }
}
