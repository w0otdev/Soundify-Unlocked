package com.soundify.mixin.client.combat;

import com.soundify.feature.combat.CombatSoundHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityHealthChangeMixin {
   @Shadow
   public abstract float getHealth();

   @Shadow
   public abstract float getAbsorptionAmount();

   @Inject(method = "setHealth", at = @At("HEAD"))
   private void soundify$onSetHealth(float var1, CallbackInfo var2) {
      LivingEntity var3 = (LivingEntity)(Object)this;
      if (this.soundify$shouldTrack(var3)) {
         float var4 = this.getHealth() - var1;
         if (var4 > 0.01F) {
            CombatSoundHandler.getInstance().onEntityHealthChanged(var3, var4, var1);
         }
      }
   }

   @Inject(method = "setAbsorptionAmount", at = @At("HEAD"))
   private void soundify$onSetAbsorptionAmount(float var1, CallbackInfo var2) {
      LivingEntity var3 = (LivingEntity)(Object)this;
      if (this.soundify$shouldTrack(var3)) {
         float var4 = this.getAbsorptionAmount() - var1;
         if (var4 > 0.01F) {
            CombatSoundHandler.getInstance().onEntityHealthChanged(var3, var4, var3.getHealth());
         }
      }
   }

   private boolean soundify$shouldTrack(LivingEntity var1) {
      if (var1 != null && var1.level() != null && var1.level().isClientSide()) {
         try {
            var1.getId();
         } catch (Throwable var3) {
            return false;
         }

         LocalPlayer var2 = Minecraft.getInstance().player;
         return var2 != null && var1 != var2;
      } else {
         return false;
      }
   }
}
