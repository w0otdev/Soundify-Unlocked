package com.soundify.feature.bedwars.chat;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class ChatSoundHandler {
   private final LocalPlayerChatSoundHandler localPlayerHandler;
   private final NormalChatSoundHandler normalChatHandler;
   private final Minecraft mc = Minecraft.getInstance();
   private static final ChatSoundHandler INSTANCE = new ChatSoundHandler();

   private ChatSoundHandler() {
      this.localPlayerHandler = new LocalPlayerChatSoundHandler();
      this.normalChatHandler = new NormalChatSoundHandler();
   }

   private String getClientName() {
      return this.mc.player != null ? this.mc.player.getName().getString() : this.mc.getUser().getName();
   }

   public static ChatSoundHandler getInstance() {
      return INSTANCE;
   }

   public void onChatMessage(Component var1) {
      String var2 = this.getClientName();
      if (!var2.isBlank()) {
         String var3 = var1.getString();
         this.localPlayerHandler.process(var3, var2);
         this.normalChatHandler.process(var3);
      }
   }
}
