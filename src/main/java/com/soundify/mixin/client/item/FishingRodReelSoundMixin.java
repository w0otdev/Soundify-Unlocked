package com.soundify.mixin.client.item;

import com.soundify.feature.item.FishingCatchSoundTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FishingRodItem.class)
public class FishingRodReelSoundMixin {
   @Inject(method = "use", at = @At("HEAD"))
   private void soundify$recordReel(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (var1.isClientSide() && var2 == Minecraft.getInstance().player) {
         FishingCatchSoundTracker.onReel(var2);
      }
   }
}
