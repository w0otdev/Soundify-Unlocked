package com.soundify.client.performance;

import com.soundify.SoundifyReborn;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import org.slf4j.Logger;

public final class SoundifyPerformanceMetrics {
   private static long reverbTraceNanos;
   public static final String QUEUE_KEYBOARD_DELETE = "keyboard.pendingDeleteCharacters";
   public static final String QUEUE_ARROW_RECORDED_IMPACTS = "arrow.recordedImpacts";
   private static final boolean PROPERTY_ENABLED = Boolean.getBoolean("soundify.debug.metrics");
   private static final long LOG_INTERVAL_TICKS = 20L;
   private static long tick;
   private static long entityLookupNanos;
   public static final String QUEUE_ARROW_ENTITY_IMPACTS = "arrow.entityImpacts";
   public static final String QUEUE_ARROW_PENDING_SOUNDS = "arrow.pendingSounds";
   public static final String QUEUE_ARROW_SOUND_PACKETS = "arrow.recentSoundPackets";
   private static volatile boolean enabled = PROPERTY_ENABLED;
   private static int soundInstances;
   private static volatile SoundifyPerformanceMetrics.Snapshot lastSnapshot = SoundifyPerformanceMetrics.Snapshot.empty();
   public static final String QUEUE_SCHEDULER_TASKS = "scheduler.tasks";
   private static final Map<String, Integer> queueSizes;
   private static long soundEngineTickNanos;
   public static final String QUEUE_ARROW_TRACKED_HITS = "arrow.trackedHits";
   public static final String QUEUE_ARROW_PLAYER_KILLS = "arrow.recentPlayerKills";

   public static void beginClientTick() {
      if (enabled) {
         tick++;
         soundInstances = 0;
         soundEngineTickNanos = 0L;
         entityLookupNanos = 0L;
         reverbTraceNanos = 0L;
         queueSizes.clear();
      }
   }

   private static long nanosToMicros(long var0) {
      return var0 / 1000L;
   }

   public static void endClientTick() {
      if (enabled) {
         lastSnapshot = snapshotNow();
         if (tick % 20L == 0L) {
            Logger var0 = SoundifyReborn.LOGGER;
            Object[] var1 = new Object[6];
            var1[0] = lastSnapshot.tick();
            SoundifyPerformanceMetrics.Snapshot var2 = lastSnapshot;
            var1[1] = var2.soundInstances();
            SoundifyPerformanceMetrics.Snapshot var3 = lastSnapshot;
            var1[2] = var3.queueSizes();
            SoundifyPerformanceMetrics.Snapshot var4 = lastSnapshot;
            var1[3] = nanosToMicros(var4.soundEngineTickNanos());
            SoundifyPerformanceMetrics.Snapshot var5 = lastSnapshot;
            var1[4] = nanosToMicros(var5.entityLookupNanos());
            SoundifyPerformanceMetrics.Snapshot var6 = lastSnapshot;
            var1[5] = nanosToMicros(var6.reverbTraceNanos());
            var0.debug("Soundify metrics tick={} instances={} queues={} soundEngine={}us entityLookup={}us reverbTrace={}us", var1);
         }
      }
   }

   private static SoundifyPerformanceMetrics.Snapshot snapshotNow() {
      long var1 = tick;
      int var3 = soundInstances;
      long var4 = soundEngineTickNanos;
      long var6 = entityLookupNanos;
      long var8 = reverbTraceNanos;
      LinkedHashMap var10 = new LinkedHashMap<>(queueSizes);
      return new SoundifyPerformanceMetrics.Snapshot(var1, var3, var4, var6, var8, Collections.unmodifiableMap(var10));
   }

   public static SoundifyPerformanceMetrics.Snapshot snapshot() {
      return lastSnapshot;
   }

   public static void setEnabled(boolean var0) {
      enabled = var0;
      if (!var0) {
         reset();
      }
   }

   public static long startTimer() {
      long var0;
      if (enabled) {
         var0 = System.nanoTime();
      } else {
         var0 = 0L;
      }

      return var0;
   }

   public static void recordEntityLookup(long var0) {
      if (enabled && var0 != 0L) {
         entityLookupNanos = entityLookupNanos + elapsedSince(var0);
      }
   }

   public static void recordSoundEngineTick(long var0) {
      if (enabled && var0 != 0L) {
         soundEngineTickNanos = soundEngineTickNanos + elapsedSince(var0);
      }
   }

   static {

      LinkedHashMap var0 = new LinkedHashMap();
      queueSizes = var0;
   }

   public static void recordReverbTrace(long var0) {
      if (enabled && var0 != 0L) {
         reverbTraceNanos = reverbTraceNanos + elapsedSince(var0);
      }
   }

   static void reset() {
      tick = 0L;
      soundInstances = 0;
      soundEngineTickNanos = 0L;
      entityLookupNanos = 0L;
      reverbTraceNanos = 0L;
      queueSizes.clear();
      lastSnapshot = SoundifyPerformanceMetrics.Snapshot.empty();
   }

   public static void recordQueueSize(String var0, int var1) {
      if (enabled && var0 != null) {
         queueSizes.merge(var0, Math.max(0, var1), Math::max);
      }
   }

   public static boolean isEnabled() {
      return enabled;
   }

   public static void recordSoundInstance() {
      if (enabled) {
         soundInstances++;
      }
   }

   private SoundifyPerformanceMetrics() {
   }

   private static long elapsedSince(long var0) {
      return Math.max(0L, System.nanoTime() - var0);
   }

   public record Snapshot(
      long tick, int soundInstances, long soundEngineTickNanos, long entityLookupNanos, long reverbTraceNanos, Map<String, Integer> queueSizes
   ) {
      private static SoundifyPerformanceMetrics.Snapshot empty() {
         return new SoundifyPerformanceMetrics.Snapshot(0L, 0, 0L, 0L, 0L, Map.of());
      }

      static {

      }
   }
}
