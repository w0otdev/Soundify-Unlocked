package com.soundify.mixin.client.network;

import com.soundify.feature.block.RespawnAnchorExplosionTracker;
import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ExplosionSoundReplacementMixin {
   @Unique
   private static final float CRYSTAL_SOUND_DISTANCE_PER_VOLUME = 16.0F;
   @Unique
   private static final SoundEvent ANCHOR_BOOM = SoundTriggers.get("anchor_boom");
   @Unique
   private static final SoundPitch CRYSTAL_PITCH = new SoundPitch("crystal_boom");
   @Unique
   private static final SoundEvent CREEPER_BOOM = SoundTriggers.get("creeper_boom");
   @Shadow
   private ClientLevel level;
   @Unique
   private static final float EXPLOSION_SEARCH_RADIUS = 3.0F;
   @Unique
   private float soundify$currentExplosionRadius = 0.0F;
   @Unique
   private static final SoundEvent CRYSTAL_BOOM = SoundTriggers.get("crystal_boom");
   @Unique
   private static final double EXPLOSION_CENTER_MAX_DISTANCE = 0.5;
   @Unique
   private static final float MIN_AUDIBLE_CRYSTAL_VOLUME = 0.02F;

   @Unique
   private static SoundEvent soundify$getCustomExplosionSound(ClientLevel var0, double var1, double var3, double var5, float var7) {
      if (RespawnAnchorExplosionTracker.consumeIfMatches(var1, var3, var5)) {
         return ANCHOR_BOOM;
      }

      Vec3 var8 = new Vec3(var1, var3, var5);
      AABB var9 = new AABB(var1 - 3.0, var3 - 3.0, var5 - 3.0, var1 + 3.0, var3 + 3.0, var5 + 3.0);
      var var10 = var0.getEntities(null, var9);

      for (Entity var12 : var10) {
         if (var12 instanceof LargeFireball && var12.isAlive() && !var12.isRemoved() && var12.distanceToSqr(var8) <= 1.0) {
            return SoundTriggers.get("fireball_boom");
         }
      }

      for (Entity var19 : var10) {
         if (!var19.isRemoved() && var19.isAlive()) {
            double var13 = var19.distanceToSqr(var8);
            if (var19 instanceof Creeper var15) {
               double var16 = Math.sqrt(var13);
               if (var16 > 0.5) {
                  continue;
               }

               if (var15.getSwellDir() > 0 || var15.isIgnited()) {
                  return CREEPER_BOOM;
               }
            }

            if (var19 instanceof EndCrystal && var13 <= 9.0) {
               return CRYSTAL_BOOM;
            }
         }
      }

      return var7 >= 5.9F && var7 <= 6.1F ? CRYSTAL_BOOM : null;
   }

   @Unique
   private static float soundify$crystalVolumeFromPacketPosition(double var0, double var2, double var4, float var6) {
      Minecraft var7 = Minecraft.getInstance();
      LocalPlayer var8 = var7.player;
      if (var8 == null) {
         return var6;
      }

      float var9 = Math.max(0.0F, var6);
      float var10 = Math.max(16.0F, 16.0F * var9);
      double var11 = Math.sqrt(var8.distanceToSqr(var0, var2, var4));
      if (var11 >= var10) {
         return 0.0F;
      }

      float var13 = 1.0F - (float)(var11 / var10);
      return var9 * var13;
   }

   @Inject(method = "handleExplosion", at = @At("HEAD"))
   private void soundify$captureExplosionRadius(ClientboundExplodePacket var1, CallbackInfo var2) {
      this.soundify$currentExplosionRadius = var1.radius();
   }

   @Redirect(
      method = "handleExplosion",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;playLocalSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V"
      )
   )
   private void soundify$redirectExplosionSound(
      ClientLevel var1, double var2, double var4, double var6, SoundEvent var8, SoundSource var9, float var10, float var11, boolean var12
   ) {
      SoundEvent var13 = var8.location().equals(SoundEvents.GENERIC_EXPLODE.value().location())
         ? soundify$getCustomExplosionSound(var1, var2, var4, var6, this.soundify$currentExplosionRadius)
         : null;
      if (var13 != null) {
         float var15 = var10;
         float var14;
         if (var13 == CRYSTAL_BOOM) {
            var14 = CRYSTAL_PITCH.next();
            var15 = soundify$crystalVolumeFromPacketPosition(var2, var4, var6, var10);
            if (var15 <= 0.02F) {
               return;
            }
         } else {
            var14 = SoundPlayback.applyConfiguredPitch(var13, var11);
         }

         SoundPlayback.playLocalConfigured(var1, var2, var4, var6, var13, var9, var15, var14, var12);
      } else {
         var1.playLocalSound(var2, var4, var6, var8, var9, var10, var11, var12);
      }
   }
}
