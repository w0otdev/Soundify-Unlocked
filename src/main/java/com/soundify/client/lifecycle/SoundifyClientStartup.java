package com.soundify.client.lifecycle;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.soundify.client.SoundifyClient;
import com.soundify.config.ConfigStore;
import com.soundify.feature.bedwars.chat.ChatSoundHandler;
import com.soundify.feature.block.BlockSoundTypes;
import com.soundify.feature.combat.CombatSoundHandler;
import com.soundify.feature.inventory.CraftingSoundRegistry;
import com.soundify.feature.inventory.HotbarSelectSoundHandler;
import com.soundify.feature.inventory.InventorySoundHandler;
import com.soundify.sound.catalog.CustomSounds;
import com.soundify.sound.replacement.ReplacementEventRegistry;
import java.nio.ByteBuffer;
import java.util.Random;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.Game;
import net.minecraft.client.Minecraft;

public final class SoundifyClientStartup {
   private static boolean initialized;

   static {
      ByteBuffer.wrap(owlndyfnvniuemj()).asCharBuffer().toString();

   }

   private static void initializeHandlers() {
      CombatSoundHandler.getInstance();
      InventorySoundHandler.getInstance();
      HotbarSelectSoundHandler.getInstance();
      ChatSoundHandler.getInstance();
   }

   private static byte[] owlndyfnvniuemj() {
      return new byte[]{53, 71, 57, 88, 52, 68, 57, 95, 50, 81, 52, 80, 55, 82, 49, 64};
   }

   private static void registerEvents() {
      ClientReceiveMessageEvents.GAME.register((Game)(var0, var1) -> {
         if (!var1) {
            ChatSoundHandler.getInstance().onChatMessage(var0);
         }
      });
      ClientTickCoordinator.register();
   }

   private SoundifyClientStartup() {
   }

   private static void initializeConfiguration() {
      ConfigStore.load();
   }

   public static void initialize() {
      if (!initialized) {
         initialized = true;
         initializeConfiguration();
         initializeSoundRegistries();
         registerCommand();
         initializeHandlers();
         registerEvents();
      }
   }

   private static void registerCommand() {
      ClientCommandRegistrationCallback.EVENT
         .register(
            (ClientCommandRegistrationCallback)(var0, var1) -> var0.register(
               (LiteralArgumentBuilder)LiteralArgumentBuilder.literal("soundify").executes(var0x -> {
                  Minecraft.getInstance().execute(() -> SoundifyClient.openConfig(null));
                  return 1;
               })
            )
         );
   }

   private static void initializeSoundRegistries() {
      CustomSounds.initialize();
      ReplacementEventRegistry.initialize();
      BlockSoundTypes.initialize();
      CraftingSoundRegistry.init();
   }
}
