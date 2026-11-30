package com.soundify.feature.item;

import com.soundify.sound.SoundPlayback;
import java.lang.ref.WeakReference;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.phys.Vec3;

public final class FishingCatchSoundTracker {
   private static FishingCatchSoundTracker.PendingCatch pending;
   private static WeakReference<FishingHook> bitingHook = new WeakReference<>(null);

   public static void onReel(Player var0) {
      FishingHook var1 = var0.fishing;
      if (pending == null || var1 == null || !pending.hookId().equals(var1.getUUID()) || expired(pending)) {
         pending = null;
         if (var1 != null && var1 == bitingHook.get() && !var1.isRemoved() && var1.getOwner() == var0) {
            pending = new FishingCatchSoundTracker.PendingCatch(var1.getUUID(), new WeakReference<>(var0), var1.position(), var0.position(), System.nanoTime());
         }
      }
   }

   private static boolean expired(FishingCatchSoundTracker.PendingCatch var0) {
      return System.nanoTime() - var0.startedAt() > 5000000000L;
   }

   public static void onLootSpawn(ClientboundAddEntityPacket var0) {
      if (pending != null) {
         Minecraft var1 = Minecraft.getInstance();
         if (var1.player == null || pending.player().get() != var1.player || var1.level != var1.player.level() || expired(pending)) {
            pending = null;
         } else if (var0.getType() == EntityTypes.ITEM) {
            Vec3 var2 = new Vec3(var0.getX(), var0.getY(), var0.getZ());
            if (!(var2.distanceToSqr(pending.position()) > 1.0)) {
               Vec3 var3 = pending.playerPosition().subtract(var2);
               Vec3 var4 = var3.scale(0.1).add(0.0, Math.sqrt(var3.length()) * 0.08, 0.0);
               if (!(var0.getMovement().distanceToSqr(var4) > 0.04)) {
                  pending = null;
                  bitingHook.clear();
                  SoundPlayback.playOnPlayerConfigured(var1.player, "fishing_reel_entity", 1.0F);
               }
            }
         }
      }
   }

   public static void onBiteUpdated(FishingHook var0, boolean var1) {
      if (var1) {
         bitingHook = new WeakReference<>(var0);
      } else if (bitingHook.get() == var0) {
         bitingHook.clear();
      }
   }

   private FishingCatchSoundTracker() {
   }

   private record PendingCatch(UUID hookId, WeakReference<Player> player, Vec3 position, Vec3 playerPosition, long startedAt) {
   }
}
