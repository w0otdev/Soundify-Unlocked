package com.soundify.mixin.client.combat;

import com.soundify.config.SoundifyConfig;
import com.soundify.feature.combat.CombatSoundHandler;
import com.soundify.feature.item.arrow.ArrowPlayerHitSoundTracker;
import com.soundify.feature.item.arrow.LocalArrowSoundPacketTracker;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.arrow.SpectralArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractArrow.class)
public abstract class LocalArrowEntityHitSoundMixin {
   @Unique
   private boolean soundify$hitPlayer;

   @Unique
   private boolean soundify$isArrowHitSound(SoundEvent var1) {
      return var1 == SoundEvents.ARROW_HIT || var1 == SoundEvents.CROSSBOW_HIT;
   }

   @Redirect(
      method = "onHitEntity",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/arrow/AbstractArrow;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V")
   )
   private void soundify$replaceLocalArrowEntityHitSound(AbstractArrow var1, SoundEvent var2, float var3, float var4) {
      boolean var5 = this.soundify$hitPlayer;
      this.soundify$hitPlayer = false;
      if (!this.soundify$isArrowHitSound(var2) || !this.soundify$isLocalPlayerBowOrCrossbowArrow(var1)) {
         var1.playSound(var2, var3, var4);
      } else if (!var1.level().isClientSide()) {
         var1.playSound(var2, var3, var4);
      } else {
         if (var1.level().isClientSide()) {
            LocalArrowSoundPacketTracker.record(var2, var1.getX(), var1.getY(), var1.getZ());
         }

         if (!var5) {
            this.soundify$playLocalArrowImpactSound(var1, var3);
         }
      }
   }

   @Inject(method = "onHitEntity", at = @At("HEAD"))
   private void soundify$trackLocalArrowEntityHit(EntityHitResult var1, CallbackInfo var2) {
      AbstractArrow var3 = (AbstractArrow)(Object)this;
      this.soundify$hitPlayer = var1.getEntity() instanceof Player;
      if (var3.level().isClientSide()) {
         CombatSoundHandler.getInstance().onLocalArrowEntityHit(var3, var1.getEntity());
         if (this.soundify$hitPlayer && var3.level() instanceof ClientLevel var4 && this.soundify$isLocalPlayerBowOrCrossbowArrow(var3)) {
            ArrowPlayerHitSoundTracker.getInstance().recordLocalPlayerHit(var4, var3.getId(), var1.getEntity().getId());
         }
      }
   }

   @Unique
   private void soundify$playLocalArrowImpactSound(AbstractArrow var1, float var2) {
      String var3 = var1.isOnFire() ? "flame_hit" : "arrow_hit";
      float var4 = SoundifyConfig.get().sampleCodePitch(var3, var1.level().getRandom());
      SoundPlayback.playOnEntityConfigured(var1, SoundTriggers.get(var3), SoundSource.PLAYERS, var2, var4);
   }

   @Unique
   private boolean soundify$isLocalPlayerBowOrCrossbowArrow(AbstractArrow var1) {
      if (!(var1 instanceof Arrow) && !(var1 instanceof SpectralArrow)) {
         return false;
      } else {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player == null) {
            return false;
         } else {
            Entity var3 = var1.getOwner();
            if (var3 != null && var3.getUUID().equals(var2.player.getUUID())) {
               ItemStack var4 = var1.getWeaponItem();
               return var4 == null || var4.isEmpty() || var4.is(Items.BOW) || var4.is(Items.CROSSBOW);
            } else {
               return false;
            }
         }
      }
   }
}
