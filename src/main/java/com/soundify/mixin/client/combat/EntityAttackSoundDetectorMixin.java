package com.soundify.mixin.client.combat;

import com.soundify.feature.combat.CombatSoundHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class EntityAttackSoundDetectorMixin {
   @Inject(method = "playSound(Lnet/minecraft/sounds/SoundEvent;FF)V", at = @At("HEAD"), require = 0)
   private void onPlaySound(SoundEvent var1, float var2, float var3, CallbackInfo var4) {
      Entity var5 = (Entity)(Object)this;
      if (var5.level().isClientSide() && var1 != null) {
         Minecraft var6 = Minecraft.getInstance();
         if (var6.level != null && var6.player != null) {
            String var7 = var1.location().toString();
            CombatSoundHandler.getInstance().onEntityHurtSound(var5.getId(), var7);
         }
      }
   }
}
