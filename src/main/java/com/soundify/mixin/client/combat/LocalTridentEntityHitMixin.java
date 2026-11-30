package com.soundify.mixin.client.combat;

import com.soundify.feature.combat.CombatSoundHandler;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThrownTrident.class)
public class LocalTridentEntityHitMixin {
   @Inject(method = "onHitEntity", at = @At("HEAD"))
   private void soundify$trackLocalTridentPlayerHit(EntityHitResult var1, CallbackInfo var2) {
      ThrownTrident var3 = (ThrownTrident)(Object)this;
      if (var3.level().isClientSide() && var1.getEntity() instanceof Player var4) {
         CombatSoundHandler.getInstance().onLocalTridentPlayerHit(var3, var4);
      }
   }
}
