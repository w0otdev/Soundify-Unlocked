package com.soundify.feature.item.projectile;

import com.soundify.sound.trigger.SoundTriggers;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import net.minecraft.world.level.Level;

public final class ProjectileImpactSoundHandler {
   private static final long EVENT_DEDUPE_TICKS = 20L;
   private static final double REMOVE_FALLBACK_MAX_DISTANCE_SQ = 4096.0;
   private static final double SNOWBALL_IMPACT_SOUND_MAX_DISTANCE_SQ = 256.0;
   private static final Map<Integer, Long> RECENT_ENTITY_EVENTS = new HashMap<>();

   private ProjectileImpactSoundHandler() {
   }

   private static void playEggImpact(ThrownEgg var0) {
      if (var0.level().isClientSide()) {
         var0.level().playLocalSound(var0.getX(), var0.getY(), var0.getZ(), SoundTriggers.get("egg_break"), SoundSource.AMBIENT, 0.5F, 2.0F, false);
      }
   }

   private static boolean shouldPlayRemoveFallback(Entity var0) {
      if ((var0 instanceof Snowball || var0 instanceof ThrownEgg) && var0.level().isClientSide()) {
         cleanup(var0.level());
         Long var1 = RECENT_ENTITY_EVENTS.remove(var0.getId());
         if (var1 != null && var0.level().getGameTime() - var1 <= 20L) {
            return false;
         }

         Minecraft var2 = Minecraft.getInstance();
         return var2.player != null && var2.player.distanceToSqr(var0) <= 4096.0 && var0.tickCount > 1;
      } else {
         return false;
      }
   }

   private static void playSnowballImpact(Snowball var0) {
      if (var0.level().isClientSide()) {
         Minecraft var1 = Minecraft.getInstance();
         if (var1.player != null && !(var1.player.distanceToSqr(var0) > 256.0)) {
            var0.level().playLocalSound(var0.getX(), var0.getY(), var0.getZ(), SoundTriggers.get("snowball_break"), SoundSource.AMBIENT, 1.0F, 1.0F, false);
         }
      }
   }

   private static void markEntityEvent(Entity var0) {
      RECENT_ENTITY_EVENTS.put(var0.getId(), var0.level().getGameTime());
      cleanup(var0.level());
   }

   public static void onEggEntityEvent(ThrownEgg var0) {
      markEntityEvent(var0);
      playEggImpact(var0);
   }

   public static void onEntityRemoved(Entity var0) {
      if (shouldPlayRemoveFallback(var0)) {
         if (var0 instanceof Snowball var1) {
            playSnowballImpact(var1);
         } else if (var0 instanceof ThrownEgg var2) {
            playEggImpact(var2);
         }
      }
   }

   private static void cleanup(Level var0) {
      long var1 = var0.getGameTime();
      RECENT_ENTITY_EVENTS.entrySet().removeIf(var2 -> var1 - var2.getValue() > 20L);
   }

   public static void onSnowballEntityEvent(Snowball var0) {
      markEntityEvent(var0);
      playSnowballImpact(var0);
   }
}
