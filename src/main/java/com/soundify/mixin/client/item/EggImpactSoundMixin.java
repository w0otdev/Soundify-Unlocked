package com.soundify.mixin.client.item;

import com.soundify.feature.item.projectile.ProjectileImpactSoundHandler;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThrownEgg.class)
public class EggImpactSoundMixin {
   @Inject(method = "handleEntityEvent", at = @At("HEAD"))
   private void soundify$playEggImpactSound(byte var1, CallbackInfo var2) {
      if (var1 == 3) {
         ThrownEgg var3 = (ThrownEgg)(Object)this;
         ProjectileImpactSoundHandler.onEggEntityEvent(var3);
      }
   }
}
