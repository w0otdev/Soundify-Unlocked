package com.soundify.feature.gui.hud;

import com.soundify.client.SoundifyClient;
import com.soundify.client.SoundifyClientScheduler;
import com.soundify.config.SoundifyConfig;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.replacement.ReplacementPackResources;
import com.soundify.sound.trigger.SoundTriggers;
import com.soundify.ui.config.ConfigI18n;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;

public final class JoinHintHandler {
   private static boolean pendingHint;
   private static final int SHOW_RETRY_LIMIT_TICKS = 600;
   private static ClientLevel scheduledLevel;
   private static int scheduleVersion;
   private static boolean pendingWorldJoinSound;

   public static void schedule() {
      pendingHint = SoundifyConfig.get().showJoinSuggestion();
      pendingWorldJoinSound = true;
      scheduledLevel = null;
      int var0 = ++scheduleVersion;
      SoundifyClientScheduler.schedule(1, () -> showWhenReady(Minecraft.getInstance(), var0, 600));
   }

   private static void showWhenReady(Minecraft var0, int var1, int var2) {
      if (var1 == scheduleVersion && (pendingHint || pendingWorldJoinSound)) {
         ClientLevel var3 = var0.level;
         boolean var4 = var0.player != null && var3 != null;
         if (!var4) {
            retry(var0, var1, var2);
         } else {
            if (scheduledLevel == null) {
               scheduledLevel = var3;
            } else if (var3 != scheduledLevel) {
               schedule();
               return;
            }

            if (pendingWorldJoinSound) {
               pendingWorldJoinSound = false;
               if (ReplacementPackResources.resourceGateOpen()) {
                  SoundPlayback.playUi(SoundTriggers.get("world_join"), 1.0F, 1.0F);
               }
            }

            if (pendingHint && SoundifyConfig.get().showJoinSuggestion()) {
               pendingHint = false;
               var0.gui.hud.getChat().addClientSystemMessage(hintMessage());
            } else {
               pendingHint = false;
            }
         }
      }
   }

   private JoinHintHandler() {
   }

   private static Component hintMessage() {
      return !ConfigI18n.vietnamese()
         ? Component.literal("[Soundify] ")
            .withStyle(ChatFormatting.GOLD)
            .append(Component.literal("Want to customize your sounds? ").withStyle(ChatFormatting.YELLOW))
            .append(Component.literal("/soundify").withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD))
            .append(Component.literal(" or press ").withStyle(ChatFormatting.YELLOW))
            .append(SoundifyClient.openConfigKeyLabel().copy().withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD))
            .append(Component.literal(" to open the config!").withStyle(ChatFormatting.YELLOW))
         : Component.literal("[Soundify] ")
            .withStyle(ChatFormatting.GOLD)
            .append(Component.literal("Bạn muốn điều chỉnh âm thanh theo ý mình? ").withStyle(ChatFormatting.YELLOW))
            .append(Component.literal("/soundify").withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD))
            .append(Component.literal(" hoặc nhấn ").withStyle(ChatFormatting.YELLOW))
            .append(SoundifyClient.openConfigKeyLabel().copy().withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD))
            .append(Component.literal(" để thực hiện!").withStyle(ChatFormatting.YELLOW));
   }

   public static void markConfigOpened() {
      pendingHint = false;
   }

   private static void retry(Minecraft var0, int var1, int var2) {
      if (var2 <= 0) {
         pendingHint = false;
         pendingWorldJoinSound = false;
      } else {
         SoundifyClientScheduler.schedule(1, () -> showWhenReady(var0, var1, var2 - 1));
      }
   }
}
