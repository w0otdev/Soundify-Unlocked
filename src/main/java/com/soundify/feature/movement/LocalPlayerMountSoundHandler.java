package com.soundify.feature.movement;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;

public final class LocalPlayerMountSoundHandler {
   private static final String BOAT_RIDE_SOUND = "boat_ride";
   private static boolean wasSleeping;
   private static final float VOLUME = 0.8F;
   private static final String BED_SLEEP_SOUND = "bed_sleep";
   private static LocalPlayer trackedPlayer;
   private static Entity previousVehicle;
   private static final String MOB_RIDE_SOUND = "mob_ride";
   private static final String MINECART_RIDE_SOUND = "minecart_ride";

   private static String rideSoundId(Entity var0) {
      if (var0 instanceof AbstractBoat) {
         return "boat_ride";
      } else if (var0 instanceof AbstractMinecart) {
         return "minecart_ride";
      } else {
         return var0 instanceof LivingEntity ? "mob_ride" : null;
      }
   }

   private static void play(LocalPlayer var0, String var1) {
      SoundPlayback.playOnPlayerConfigured(var0, var1, 0.8F);
   }

   public static void onClientTick(Minecraft var0) {
      LocalPlayer var1 = var0 == null ? null : var0.player;
      if (var1 == null || var1.level() == null) {
         reset();
      } else if (var1 != trackedPlayer) {
         trackedPlayer = var1;
         previousVehicle = var1.getVehicle();
         wasSleeping = var1.isSleeping();
      } else {
         boolean var2 = var1.isSleeping();
         if (!wasSleeping && var2) {
            play(var1, "bed_sleep");
         }

         Entity var3 = var1.getVehicle();
         if (var3 != previousVehicle && var3 != null) {
            String var4 = rideSoundId(var3);
            if (var4 != null) {
               play(var1, var4);
            }
         }

         wasSleeping = var2;
         previousVehicle = var3;
      }
   }

   private LocalPlayerMountSoundHandler() {
   }

   private static void reset() {
      trackedPlayer = null;
      previousVehicle = null;
      wasSleeping = false;
   }
}
