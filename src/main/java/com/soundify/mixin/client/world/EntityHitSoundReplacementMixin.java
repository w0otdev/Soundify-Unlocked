package com.soundify.mixin.client.world;

import com.soundify.client.performance.SoundifyPerformanceMetrics;
import com.soundify.feature.combat.CombatSoundHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public class EntityHitSoundReplacementMixin {
   @Unique
   private static final double ENTITY_LOOKUP_RADIUS = 1.5;
   @Unique
   private boolean soundify$isPlayingReplacement = false;
   @Unique
   private static final Logger LOGGER = LoggerFactory.getLogger("EntityHitSoundReplacementMixin");

   @Inject(
      method = "playSeededSound(Lnet/minecraft/world/entity/Entity;DDDLnet/minecraft/core/Holder;Lnet/minecraft/sounds/SoundSource;FFJ)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void onPlaySound(
      Entity var1, double var2, double var4, double var6, Holder<SoundEvent> var8, SoundSource var9, float var10, float var11, long var12, CallbackInfo var14
   ) {
      if (!this.soundify$isPlayingReplacement) {
         if (var8 != null && var8.value() != null) {
            String var15 = ((SoundEvent)var8.value()).location().toString();
            if (isCombatSound(var15)) {
               if (var1 != null) {
                  CombatSoundHandler.getInstance().onEntityHurtSound(var1.getId(), var15);
               } else {
                  Minecraft var16 = Minecraft.getInstance();
                  if (var16.level != null) {
                     AABB var17 = new AABB(var2 - 1.5, var4 - 1.5, var6 - 1.5, var2 + 1.5, var4 + 1.5, var6 + 1.5);
                     Entity var18 = null;
                     double var19 = 2.25;
                     long var21 = SoundifyPerformanceMetrics.startTimer();

                     try {
                        for (Entity var24 : var16.level.getEntities(null, var17)) {
                           double var25 = var24.getX() - var2;
                           double var27 = var24.getY() - var4;
                           double var29 = var24.getZ() - var6;
                           double var31 = var25 * var25 + var27 * var27 + var29 * var29;
                           if (var31 < var19) {
                              var19 = var31;
                              var18 = var24;
                           }
                        }
                     } finally {
                        SoundifyPerformanceMetrics.recordEntityLookup(var21);
                     }

                     if (var18 != null) {
                        CombatSoundHandler.getInstance().onEntityHurtSound(var18.getId(), var15);
                     }
                  }
               }
            }
         }
      }
   }

   @Unique
   private static boolean containsIgnoreCase(String var0, String var1) {
      int var2 = var1.length();
      int var3 = var0.length() - var2;

      for (int var4 = 0; var4 <= var3; var4++) {
         if (var0.regionMatches(true, var4, var1, 0, var2)) {
            return true;
         }
      }

      return false;
   }

   @Inject(
      method = "playSeededSound(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/Holder;Lnet/minecraft/sounds/SoundSource;FFJ)V",
      at = @At("HEAD")
   )
   private void onPlaySoundFromEntity(Entity var1, Entity var2, Holder<SoundEvent> var3, SoundSource var4, float var5, float var6, long var7, CallbackInfo var9) {
      if (var3 != null && var3.value() != null && var2 != null) {
         String var10 = ((SoundEvent)var3.value()).location().toString();
         if (isCombatSound(var10)) {
            CombatSoundHandler.getInstance().onEntityHurtSound(var2.getId(), var10);
         }
      }
   }

   @Unique
   private static boolean isCombatSound(String var0) {
      return var0 != null && !var0.isEmpty() ? containsIgnoreCase(var0, "hurt") || containsIgnoreCase(var0, "hit") || containsIgnoreCase(var0, "death") : false;
   }
}
