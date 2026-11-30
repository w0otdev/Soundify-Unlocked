package com.soundify.mixin.client.combat;

import com.soundify.feature.combat.CombatSoundHandler;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public class PlayerAttackSoundMixin {
   @Inject(method = "attack", at = @At("HEAD"))
   private void onAttackEntity(Player var1, Entity var2, CallbackInfo var3) {
      if (var2 != null) {
         CombatSoundHandler.getInstance().onAttackEntity(var1, var2);
      }
   }
}
