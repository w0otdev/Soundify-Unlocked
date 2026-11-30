package com.soundify.feature.combat;

import com.soundify.config.SoundifyConfig;
import com.soundify.sound.trigger.SoundTriggers;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;

public final class KillstreakSoundHandler {
   private final KillstreakDuplicateGuard duplicateGuard;
   private final KillstreakCounter counter = new KillstreakCounter();
   private static final KillstreakSoundHandler INSTANCE = new KillstreakSoundHandler();
   private static final String SOUND_PREFIX = "killstreak_";
   private ClientLevel activeLevel;
   private static final long QUEUED_ORIGINAL_SOUND_TIMEOUT_MS = 2000L;
   private final Deque<KillstreakSoundHandler.QueuedOriginalSound> queuedOriginalSounds;

   public boolean consumeChatPlayerKillForCombat() {
      return this.duplicateGuard.consumeChatPlayerKillForCombatAt(System.currentTimeMillis());
   }

   private String consumeQueuedOriginalTrigger(String var1) {
      long var2 = System.currentTimeMillis();
      this.discardExpiredOriginalSounds(var2);
      KillstreakSoundHandler.QueuedOriginalSound var4 = this.queuedOriginalSounds.pollFirst();
      return var4 == null ? var1 : var4.triggerId();
   }

   public void markCombatPlayerKill() {
      this.duplicateGuard.markCombatPlayerKillAt(System.currentTimeMillis());
   }

   public boolean consumeCombatPlayerKillForChat() {
      return this.duplicateGuard.consumeCombatPlayerKillForChatAt(System.currentTimeMillis());
   }

   private KillstreakSoundHandler() {
      this.duplicateGuard = new KillstreakDuplicateGuard();
      this.queuedOriginalSounds = new ArrayDeque<>();
   }

   public static KillstreakSoundHandler getInstance() {
      return INSTANCE;
   }

   private void discardExpiredOriginalSounds(long var1) {
      while (!this.queuedOriginalSounds.isEmpty() && var1 - this.queuedOriginalSounds.peekFirst().queuedAtMs() > 2000L) {
         this.queuedOriginalSounds.removeFirst();
      }
   }

   public void markChatPlayerKill() {
      this.duplicateGuard.markChatPlayerKillAt(System.currentTimeMillis());
   }

   public void onClientTick(Minecraft var1) {
      ClientLevel var2 = var1 == null ? null : var1.level;
      if (!SoundifyConfig.get().killstreakEnabled() || var2 == null || var2 != this.activeLevel) {
         this.resetState();
      }

      this.activeLevel = var2;
   }

   private void resetState() {
      this.counter.reset();
      this.duplicateGuard.reset();
      this.clearQueuedOriginalSounds();
   }

   private void clearQueuedOriginalSounds() {
      this.queuedOriginalSounds.clear();
   }

   public KillstreakSoundHandler.KillSoundSelection selectKillSounds(String var1) {
      SoundifyConfig var2 = SoundifyConfig.get();
      if (!var2.killstreakEnabled()) {
         this.resetState();
         return new KillstreakSoundHandler.KillSoundSelection(SoundTriggers.get(var1), null);
      }

      ClientLevel var3 = Minecraft.getInstance().level;
      if (var3 != this.activeLevel) {
         this.resetState();
         this.activeLevel = var3;
      }

      String var4 = this.consumeQueuedOriginalTrigger(var1);
      long var5 = var2.killstreakTimeoutSeconds() * 1000L;
      int var7 = this.counter.recordKill(System.currentTimeMillis(), var5);
      SoundEvent var8 = SoundTriggers.get(var4);
      SoundEvent var9 = SoundTriggers.get("killstreak_" + var7);
      return new KillstreakSoundHandler.KillSoundSelection(var8, var9);
   }

   public void queueOriginalSoundForNextKill(String var1) {
      ClientLevel var2 = Minecraft.getInstance().level;
      if (var2 != this.activeLevel) {
         this.resetState();
         this.activeLevel = var2;
      }

      long var3 = System.currentTimeMillis();
      this.discardExpiredOriginalSounds(var3);
      this.queuedOriginalSounds.addLast(new KillstreakSoundHandler.QueuedOriginalSound(var1, var3));
   }

   public record KillSoundSelection(SoundEvent originalSound, SoundEvent killstreakSound) {
   }

   private record QueuedOriginalSound(String triggerId, long queuedAtMs) {
   }
}
