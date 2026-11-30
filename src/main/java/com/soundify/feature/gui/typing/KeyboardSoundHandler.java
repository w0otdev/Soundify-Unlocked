package com.soundify.feature.gui.typing;

import com.mojang.blaze3d.platform.InputConstants;
import com.soundify.client.performance.SoundifyPerformanceMetrics;
import com.soundify.config.SoundifyConfig;
import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;

public final class KeyboardSoundHandler {
   private static final float DELETE_MIN_PITCH = 0.5F;
   private static boolean deleteKeyDown;
   private static final SoundPitch BACKTYPE_PITCH = new SoundPitch("backtype");
   private static final float DELETE_MAX_PITCH = 2.0F;
   private static final SoundPitch TYPE_PITCH = new SoundPitch("type");
   private static boolean deleteKeyHeld;
   private static boolean deleteWordKeyDown;
   private static final IntervalGate TYPE_SOUND_GATE = new IntervalGate(8000000L);
   private static final int MAX_PENDING_DELETE_CHARACTERS = 4096;
   private static boolean resetDeleteStateAfterPending;
   private static final float DELETE_PITCH_STEP = 0.1F;
   private static int deletedCharactersInHold;
   private static int pendingDeletedCharacters;
   private static boolean pendingWordDeleteSound;
   static final int MAX_DELETE_SOUNDS_PER_FLUSH = 8;

   public static void queueDeleteSound(int var0) {
      if (var0 > 0 && deleteKeyDown) {
         if (deleteWordKeyDown) {
            pendingWordDeleteSound = true;
         } else {
            pendingDeletedCharacters = Math.min(4096, pendingDeletedCharacters + Math.min(var0, 4096));
         }
      }
   }

   public static void pressDeleteKey(boolean var0) {
      deleteKeyDown = true;
      deleteWordKeyDown = var0;
      resetDeleteStateAfterPending = false;
      deleteKeyHeld = false;
      deletedCharactersInHold = 0;
   }

   private KeyboardSoundHandler() {
   }

   public static void playTypeSound(boolean var0) {
      if (var0) {
         playDeleteSound(1);
      } else if (TYPE_SOUND_GATE.tryAcquire()) {
         SoundEvent var1 = SoundTriggers.get("type");
         SoundPlayback.playUiConfigured(var1, TYPE_PITCH.next(), 1.0F);
      }
   }

   public static void repeatDeleteKey(boolean var0) {
      deleteKeyDown = true;
      deleteWordKeyDown = var0;
      resetDeleteStateAfterPending = false;
   }

   private static void playQueuedDeleteSound(int var0) {
      int var1 = deleteSoundCountFor(var0);
      if (!deleteKeyHeld) {
         deleteKeyHeld = true;
         deletedCharactersInHold = 1;
         var1--;
         playBackspaceSound();
      }

      for (int var2 = 0; var2 < var1; var2++) {
         deletedCharactersInHold++;
         SoundEvent var3 = SoundTriggers.get("keyboard_delete");
         SoundPlayback.playUiConfigured(var3, SoundifyConfig.get().mapCodePitchOverride(var3.location().toString(), deletePitch(), 0.5F, 2.0F), 1.0F);
      }

      deletedCharactersInHold = deletedCharactersInHold + Math.max(0, var0 - var1);
      if (resetDeleteStateAfterPending) {
         resetDeleteState();
      }
   }

   public static void flushQueuedSounds() {
      SoundifyPerformanceMetrics.recordQueueSize("keyboard.pendingDeleteCharacters", pendingDeletedCharacters);
      if (pendingWordDeleteSound) {
         pendingWordDeleteSound = false;
         playBackspaceSound();
      }

      if (pendingDeletedCharacters > 0) {
         int var0 = pendingDeletedCharacters;
         pendingDeletedCharacters = 0;
         playQueuedDeleteSound(var0);
      }

      if (resetDeleteStateAfterPending && pendingDeletedCharacters == 0 && !pendingWordDeleteSound) {
         resetDeleteState();
      }
   }

   public static void cancelQueuedDeleteSound() {
      pendingDeletedCharacters = 0;
      pendingWordDeleteSound = false;
      if (!isDeleteKeyPhysicallyDown()) {
         resetDeleteState();
      }
   }

   public static void releaseDeleteKey() {
      deleteKeyDown = false;
      if (pendingDeletedCharacters <= 0 && !pendingWordDeleteSound) {
         resetDeleteState();
      } else {
         resetDeleteStateAfterPending = true;
      }
   }

   private static boolean isDeleteKeyPhysicallyDown() {
      Minecraft var0 = Minecraft.getInstance();
      return var0.getWindow() == null ? false : InputConstants.isKeyDown(42) || InputConstants.isKeyDown(76);
   }

   private static void resetDeleteState() {
      deleteKeyDown = false;
      deleteWordKeyDown = false;
      deleteKeyHeld = false;
      deletedCharactersInHold = 0;
      resetDeleteStateAfterPending = false;
   }

   private static void playBackspaceSound() {
      SoundEvent var0 = SoundTriggers.get("backtype");
      SoundPlayback.playUiConfigured(var0, BACKTYPE_PITCH.next(), 1.0F);
   }

   private static float deletePitch() {
      float var0 = 0.5F + Math.max(0, deletedCharactersInHold - 2) * 0.1F;
      return Math.max(0.5F, Math.min(2.0F, var0));
   }

   public static void playDeleteSound(int var0) {
      queueDeleteSound(var0);
   }

   static int deleteSoundCountFor(int var0) {
      return Math.min(Math.max(0, var0), 8);
   }
}
