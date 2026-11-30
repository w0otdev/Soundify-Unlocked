package com.soundify.feature.inventory;

import com.soundify.config.SoundifyConfig;
import com.soundify.sound.SoundPlayback;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class CraftingSoundRegistry {
   private static boolean initialized;
   private static Map<Item, List<CraftingSoundMappings.ResolvedAction>> itemSounds = Map.of();
   private static long lastPlayTime;
   private static final long COOLDOWN_MILLIS = 45L;

   private CraftingSoundRegistry() {
   }

   public static void init() {
      if (!initialized) {
         itemSounds = CraftingSoundMappings.resolve(CraftingSoundMappings.load());
         initialized = true;
      }
   }

   static boolean claimPlayback(long var0) {
      if (var0 - lastPlayTime < 45L) {
         return false;
      }

      lastPlayTime = var0;
      return true;
   }

   public static void playCraftSound(ItemStack var0) {
      if (SoundifyConfig.get().craftingSoundsEnabled() && var0 != null && !var0.isEmpty()) {
         long var1 = System.currentTimeMillis();
         if (claimPlayback(var1)) {
            var var3 = itemSounds.get(var0.getItem());
            if (var3 != null) {
               Minecraft var4 = Minecraft.getInstance();
               LocalPlayer var5 = var4.player;
               if (var5 != null) {
                  for (CraftingSoundMappings.ResolvedAction var7 : var3) {
                     SoundPlayback.playOnPlayerConfigured(var5, var7.sound(), var7.volume(), SoundPlayback.applyConfiguredPitch(var7.sound(), var7.pitch()));
                  }
               }
            }
         }
      }
   }
}
