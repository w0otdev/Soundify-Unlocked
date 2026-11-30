package com.soundify.mixin.client.item;

import com.soundify.feature.item.projectile.EnderPearlImpactSound;
import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThrownEnderpearl.class)
public class EnderPearlImpactSoundMixin implements EnderPearlImpactSound {
   @Unique
   private boolean soundify$playedImpact;
   @Unique
   private HitResult soundify$firstImpact;

   @Inject(method = "onHit", at = @At("HEAD"))
   private void soundify$onPearlImpact(HitResult var1, CallbackInfo var2) {
      ThrownEnderpearl var3 = (ThrownEnderpearl)(Object)this;
      if (var3.level().isClientSide() && this.soundify$firstImpact == null && var1.getType() != Type.MISS) {
         this.soundify$firstImpact = var1;
      }
   }

   @Unique
   @Override
   public void soundify$onServerRemoval() {
      ThrownEnderpearl var1 = (ThrownEnderpearl)(Object)this;
      LocalPlayer var2 = Minecraft.getInstance().player;
      if (var1.level() instanceof ClientLevel var3 && !this.soundify$playedImpact && var2 != null && var1.getOwner() == var2) {
         HitResult var6 = this.soundify$firstImpact;
         if (var6 == null) {
            var6 = ProjectileUtil.getHitResultOnMoveVector(var1, var1x -> var1x.isPickable() && !var1x.isSpectator() && var1x != var1.getOwner());
         }

         if (var6.getType() != Type.MISS) {
            this.soundify$playedImpact = true;
            Vec3 var5 = var6.getLocation();
            SoundPlayback.playLocalConfigured(var3, var5.x(), var5.y(), var5.z(), "pearl_break", SoundSource.PLAYERS, 1.0F, false);
         }
      }
   }
}
