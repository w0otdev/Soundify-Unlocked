package com.soundify.mixin.client.combat;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class EntityExplosionDeathSoundMixin {
   @Unique
   private boolean soundify$playedExplosionDeath;

   @Inject(method = "handleEntityEvent", at = @At("HEAD"))
   private void soundify$onExplosionDeath(byte var1, CallbackInfo var2) {
      LivingEntity var3 = (LivingEntity)(Object)this;
      if (var1 == 3 && !this.soundify$playedExplosionDeath && var3.level() instanceof ClientLevel var4) {
         DamageSource var6 = var3.getLastDamageSource();
         if (var6 != null && var6.is(DamageTypeTags.IS_EXPLOSION)) {
            this.soundify$playedExplosionDeath = true;
            SoundPlayback.playLocalConfigured(var4, var3.getX(), var3.getY(), var3.getZ(), "entity_explosion_death", var3.getSoundSource(), 1.0F, false);
         }
      }
   }
}
