package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BowItem.class)
public class BowPullSoundMixin {
   @Inject(
      method = "use",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;startUsingItem(Lnet/minecraft/world/InteractionHand;)V")
   )
   private void soundify$playBowPullSound(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (var1.isClientSide() && var2 == Minecraft.getInstance().player && !var2.isUsingItem()) {
         SoundPlayback.playOnPlayerConfigured(var2, "bow_pull", 1.0F);
      }
   }
}
