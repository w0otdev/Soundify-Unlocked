package com.soundify.mixin.client.combat;

import com.soundify.feature.combat.CombatSoundHandler;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class PlayerSwingSoundMixin {
   @Inject(
      method = "startAttack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;resetAttackStrengthTicker()V", shift = Shift.BEFORE)
   )
   private void soundify$onAirAttack(CallbackInfoReturnable<Boolean> var1) {
      this.soundify$onLocalPlayerSwing();
   }

   private void soundify$onLocalPlayerSwing() {
      CombatSoundHandler.getInstance().onLocalPlayerSwing();
   }

   @Inject(
      method = "startAttack",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;attack(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/Entity;)V",
         shift = Shift.BEFORE
      )
   )
   private void soundify$onEntityAttack(CallbackInfoReturnable<Boolean> var1) {
      this.soundify$onLocalPlayerSwing();
   }
}
