package com.soundify.client;

import com.soundify.SoundifyReborn;
import com.soundify.client.performance.SoundifyPerformanceMetrics;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/** Tick scheduler. Queue mutations share one lock; callbacks run outside it. */
public final class SoundifyClientScheduler {
    private static long currentTick;
    private static long nextSequence;
    private static final PriorityQueue<ScheduledTask> TASKS = new PriorityQueue<>(
        Comparator.comparingLong((ScheduledTask task) -> task.dueTick)
            .thenComparingLong(task -> task.sequence));
    private static final Map<String, ScheduledTask> KEYED_TASKS = new HashMap<>();

    private SoundifyClientScheduler() {}

    static void clearForTests() {
        synchronized (TASKS) {
            TASKS.clear();
            KEYED_TASKS.clear();
            currentTick = 0;
            nextSequence = 0;
        }
    }

    public static void schedule(int delay, Runnable callback) {
        schedule(null, delay, callback);
    }

    public static void schedule(String key, int delay, Runnable callback) {
        if (callback == null) return;
        synchronized (TASKS) {
            if (key != null) {
                ScheduledTask previous = KEYED_TASKS.remove(key);
                if (previous != null) TASKS.remove(previous);
            }
            ScheduledTask task = new ScheduledTask(key, currentTick + Math.max(1, delay), nextSequence++, callback);
            TASKS.add(task);
            if (key != null) KEYED_TASKS.put(key, task);
        }
    }

    public static void cancel(String key) {
        if (key == null) return;
        synchronized (TASKS) {
            ScheduledTask previous = KEYED_TASKS.remove(key);
            if (previous != null) TASKS.remove(previous);
        }
    }

    public static void onClientTick() {
        ArrayList<Runnable> ready = null;
        synchronized (TASKS) {
            currentTick++;
            SoundifyPerformanceMetrics.recordQueueSize("scheduler.tasks", TASKS.size());
            while (!TASKS.isEmpty() && TASKS.peek().dueTick <= currentTick) {
                ScheduledTask task = TASKS.poll();
                if (task.key != null) {
                    if (KEYED_TASKS.get(task.key) != task) continue;
                    KEYED_TASKS.remove(task.key);
                }
                if (ready == null) ready = new ArrayList<>();
                ready.add(task.task);
            }
        }
        if (ready == null) return;
        for (Runnable callback : ready) {
            try {
                callback.run();
            } catch (RuntimeException failure) {
                SoundifyReborn.LOGGER.warn("Scheduled Soundify task failed", failure);
            }
        }
    }

    private static final class ScheduledTask {
        private final String key;
        private final long dueTick;
        private final long sequence;
        private final Runnable task;

        private ScheduledTask(String key, long dueTick, long sequence, Runnable task) {
            this.key = key;
            this.dueTick = dueTick;
            this.sequence = sequence;
            this.task = task;
        }
    }
}
