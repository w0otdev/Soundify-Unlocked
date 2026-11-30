package com.soundify.mixin.client.item;

import com.soundify.feature.item.projectile.ProjectileImpactSoundHandler;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Snowball.class)
public class SnowballImpactSoundMixin {
   @Inject(method = "handleEntityEvent", at = @At("HEAD"))
   private void soundify$playSnowballImpactSound(byte var1, CallbackInfo var2) {
      if (var1 == 3) {
         Snowball var3 = (Snowball)(Object)this;
         ProjectileImpactSoundHandler.onSnowballEntityEvent(var3);
      }
   }
}
