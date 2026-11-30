package com.soundify.feature.movement;

import com.soundify.client.SoundifyClientScheduler;
import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;

public final class HeadHitSoundHandler {
   private static final double UPWARD_VELOCITY_EPSILON = 0.02;
   private static boolean tickScheduled;
   private static final int SOUND_COOLDOWN_TICKS = 4;
   private static int ticksSinceJump = 1000;
   private static LocalPlayer trackedPlayer;
   private static final int NO_RECENT_JUMP = 1000;
   private static int cooldownTicks;
   private static final SoundPitch HEAD_HIT_PITCH = new SoundPitch("headhit");
   private static final int JUMP_WINDOW_TICKS = 12;
   private static boolean roseAfterJump;

   private HeadHitSoundHandler() {
   }

   private static void scheduleTick() {
      if (!tickScheduled) {
         tickScheduled = true;
         SoundifyClientScheduler.schedule(1, HeadHitSoundHandler::onScheduledTick);
      }
   }

   private static void onScheduledTick() {
      tickScheduled = false;
      Minecraft var0 = Minecraft.getInstance();
      LocalPlayer var1 = var0.player;
      if (var1 == null || var1.level() == null) {
         reset();
      } else if (var1 != trackedPlayer) {
         trackedPlayer = var1;
         ticksSinceJump = 1000;
         cooldownTicks = 0;
         roseAfterJump = false;
      } else {
         if (cooldownTicks > 0) {
            cooldownTicks--;
         }

         double var2 = var1.getDeltaMovement().y;
         if (var2 > 0.02) {
            roseAfterJump = true;
         }

         if (shouldPlayHeadHit(var1, var2)) {
            float var4 = HEAD_HIT_PITCH.next(var1.level().getRandom());
            SoundPlayback.playOnPlayerConfigured(var1, SoundTriggers.get("headhit"), 0.8F, var4);
            cooldownTicks = 4;
            ticksSinceJump = 1000;
            roseAfterJump = false;
         } else {
            if (ticksSinceJump < 1000) {
               ticksSinceJump++;
               if (ticksSinceJump > 12 || var1.onGround()) {
                  ticksSinceJump = 1000;
                  roseAfterJump = false;
                  return;
               }
            }

            if (ticksSinceJump < 1000 || cooldownTicks > 0) {
               scheduleTick();
            }
         }
      }
   }

   public static void onJump(Player var0) {
      LocalPlayer var1 = Minecraft.getInstance().player;
      if (var0 == var1 && var1 != null) {
         trackedPlayer = var1;
         ticksSinceJump = 0;
         cooldownTicks = 0;
         roseAfterJump = true;
         scheduleTick();
      }
   }

   private static boolean shouldPlayHeadHit(LocalPlayer var0, double var1) {
      return cooldownTicks == 0
         && ticksSinceJump <= 12
         && roseAfterJump
         && var0.verticalCollision
         && !var0.onGround()
         && var1 <= 0.0
         && !var0.isInWater()
         && !var0.isInLava()
         && !var0.isFallFlying()
         && !var0.isPassenger()
         && !var0.isSpectator();
   }

   private static void reset() {
      trackedPlayer = null;
      ticksSinceJump = 1000;
      cooldownTicks = 0;
      roseAfterJump = false;
      tickScheduled = false;
   }
}
