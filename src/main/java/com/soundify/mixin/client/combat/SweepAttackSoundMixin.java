package com.soundify.mixin.client.combat;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.AttackSweepParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AttackSweepParticle.class)
public class SweepAttackSoundMixin {
   @Unique
   private static final double soundify$MIN_SWEEP_LOOK_DOT = 0.15;
   @Unique
   private static final double soundify$MAX_SWEEP_OWNER_DISTANCE_SQ = 9.0;
   @Unique
   private static final SoundPitch soundify$sweepPitch = new SoundPitch("sweep_attack");

   @Inject(method = "<init>", at = @At("RETURN"), cancellable = false)
   private void onSweepParticleCreated(ClientLevel var1, double var2, double var4, double var6, double var8, SpriteSet var10, CallbackInfo var11) {
      try {
         Minecraft var12 = Minecraft.getInstance();
         if (var12.player != null && var1 != null) {
            AbstractClientPlayer var13 = soundify$findSweepOwner(var1, var2, var4, var6);
            if (var13 != null && var13.getMainHandItem().is(Items.WOODEN_SWORD)) {
               return;
            }

            double var14 = var12.player.distanceToSqr(var2, var4, var6);
            var14 = Math.sqrt(var14);
            float var16 = 16.0F;
            float var17 = 0.8F;
            float var18 = var17 * Math.max(0.1F, 1.0F - (float)(var14 / var16));
            float var19 = soundify$sweepPitch.next(var1.getRandom());
            SoundPlayback.playLocalConfigured(var1, var2, var4, var6, SoundTriggers.get("sweep_attack"), SoundSource.PLAYERS, var18, var19, false);
         }
      } catch (Exception var20) {
      }
   }

   @Unique
   private static AbstractClientPlayer soundify$findSweepOwner(ClientLevel var0, double var1, double var3, double var5) {
      AbstractClientPlayer var7 = null;
      double var8 = 9.0;

      for (AbstractClientPlayer var11 : var0.players()) {
         double var12 = var11.distanceToSqr(var1, var3, var5);
         if (!(var12 > var8)) {
            Vec3 var14 = var11.getLookAngle();
            double var15 = var1 - var11.getX();
            double var17 = var5 - var11.getZ();
            double var19 = Math.sqrt(var15 * var15 + var17 * var17);
            if (var19 > 0.001) {
               double var21 = var15 / var19 * var14.x + var17 / var19 * var14.z;
               if (var21 < 0.15) {
                  continue;
               }
            }

            var7 = var11;
            var8 = var12;
         }
      }

      return var7;
   }
}
