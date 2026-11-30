package com.soundify.sound;

import com.soundify.config.SoundifyConfig;
import com.soundify.sound.replacement.CustomSoundReplacements;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class SoundPlayback {
   public static boolean playOnPlayerConfigured(Player var0, SoundEvent var1, float var2, float var3) {
      return playOnEntityConfigured(var0, var1, SoundSource.PLAYERS, var2, var3);
   }

   public static boolean playUi(SoundEvent var0, float var1, float var2) {
      return var0 == null ? false : playInstance(SimpleSoundInstance.forUI(var0, var1, var2));
   }

   public static boolean playLocalConfigured(
      ClientLevel var0, double var1, double var3, double var5, SoundEvent var7, SoundSource var8, float var9, float var10, boolean var11
   ) {
      if (var0 != null && var7 != null) {
         Minecraft var12 = Minecraft.getInstance();
         ConfiguredPitchSoundInstance var13 = new ConfiguredPitchSoundInstance(var7, var8, var9, var10, var0.getRandom(), var1, var3, var5);
         if (var11 && !SoundPlaybackMetadata.isNonDirectional(var7.location())) {
            double var14 = var12.gameRenderer.mainCamera().position().distanceToSqr(var1, var3, var5);
            if (var14 > 100.0) {
               playInstanceDelayed(var13, (int)(Math.sqrt(var14) / 40.0 * 20.0));
            } else {
               playInstance(var13);
            }

            return true;
         } else {
            playInstance(var13);
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean stopInstance(SoundInstance var0) {
      if (var0 == null) {
         return false;
      }

      Minecraft.getInstance().getSoundManager().stop(var0);
      return true;
   }

   public static boolean playInstance(SoundInstance var0) {
      if (var0 == null) {
         return false;
      }

      Minecraft.getInstance().getSoundManager().play(var0);
      return true;
   }

   public static float applyConfiguredPitch(String var0, float var1) {
      return SoundifyConfig.get().applyPitchOverride(var0, var1);
   }

   public static boolean playLocalConfigured(ClientLevel var0, double var1, double var3, double var5, String var7, SoundSource var8, float var9, boolean var10) {
      SoundEvent var11 = SoundTriggers.get(var7);
      float var12 = applyConfiguredPitch(SoundTriggers.soundId(var7), 1.0F);
      return playLocalConfigured(var0, var1, var3, var5, var11, var8, var9, var12, var10);
   }

   public static boolean playAtPlayer(SoundEvent var0, SoundSource var1, float var2, float var3) {
      Minecraft var4 = Minecraft.getInstance();
      return playAtPlayer(var4, var0, var1, var2, var3);
   }

   public static boolean playAtPlayerConfigured(String var0, SoundSource var1, float var2, float var3) {
      Minecraft var4 = Minecraft.getInstance();
      return playOnEntityConfigured(var4.player, SoundTriggers.get(var0), var1, var2, var3);
   }

   public static boolean playAtPlayer(Minecraft var0, SoundEvent var1, SoundSource var2, float var3, float var4) {
      return var0 != null && var0.player != null && var0.level != null && var1 != null
         ? playInstance(new SimpleSoundInstance(var1, var2, var3, var4, var0.level.getRandom(), var0.player.getX(), var0.player.getY(), var0.player.getZ()))
         : false;
   }

   public static boolean playUi(String var0, float var1, float var2) {
      return playUi(SoundTriggers.get(var0), var1, var2);
   }

   public static boolean playAtPlayer(String var0, SoundSource var1, float var2, float var3) {
      return playAtPlayer(SoundTriggers.get(var0), var1, var2, var3);
   }

   public static boolean playUiConfigured(String var0, float var1, float var2) {
      return playUiConfigured(SoundTriggers.get(var0), var1, var2);
   }

   private SoundPlayback() {
   }

   public static float applyConfiguredPitch(SoundEvent var0, float var1) {
      return var0 != null && var0.location() != null ? applyConfiguredPitch(CustomSoundReplacements.volumeSoundId(var0.location()), var1) : var1;
   }

   public static boolean playUiConfigured(SoundEvent var0, float var1, float var2) {
      return var0 == null ? false : playInstance(ConfiguredPitchSoundInstance.forConfiguredUi(var0, var1, var2));
   }

   public static boolean playOnPlayer(Player var0, SoundEvent var1, float var2, float var3) {
      if (var0 != null && var1 != null) {
         var0.playSound(var1, var2, var3);
         return true;
      } else {
         return false;
      }
   }

   public static boolean playOnPlayerConfigured(Player var0, String var1, float var2) {
      SoundEvent var3 = SoundTriggers.get(var1);
      float var4 = applyConfiguredPitch(SoundTriggers.soundId(var1), 1.0F);
      return playOnPlayerConfigured(var0, var3, var2, var4);
   }

   public static boolean playInstanceDelayed(SoundInstance var0, int var1) {
      if (var0 == null) {
         return false;
      }

      Minecraft.getInstance().getSoundManager().playDelayed(var0, Math.max(0, var1));
      return true;
   }

   public static boolean playOnEntityConfigured(Entity var0, SoundEvent var1, SoundSource var2, float var3, float var4) {
      return var0 != null && var0.level() instanceof ClientLevel var5
         ? playLocalConfigured(var5, var0.getX(), var0.getY(), var0.getZ(), var1, var2, var3, var4, false)
         : false;
   }
}
