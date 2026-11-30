package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.context.UseOnContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EndCrystalItem.class)
public class EndCrystalPlaceSoundMixin {
   @Inject(method = "useOn", at = @At("RETURN"))
   private void soundify$playEndCrystalPlaceSound(UseOnContext var1, CallbackInfoReturnable<InteractionResult> var2) {
      Player var3 = var1.getPlayer();
      if (var2.getReturnValue() == InteractionResult.SUCCESS && var3 != null && var1.getLevel().isClientSide() && var3 == Minecraft.getInstance().player) {
         SoundPlayback.playOnPlayerConfigured(var3, "end_crystal_place", 0.8F);
      }
   }
}
