package com.soundify.mixin.client.combat;

import com.soundify.feature.item.crossbow.FireworkCrossbowSoundTracker;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FireworkRocketEntity.class)
public class FireworkRocketExplosionMarkerMixin {
   @Inject(method = "handleEntityEvent", at = @At("HEAD"))
   private void soundify$markCrossbowFireworkExplosion(byte var1, CallbackInfo var2) {
      if (var1 == 17) {
         FireworkCrossbowSoundTracker.markFireworkExplosion((FireworkRocketEntity)(Object)this);
      }
   }
}
