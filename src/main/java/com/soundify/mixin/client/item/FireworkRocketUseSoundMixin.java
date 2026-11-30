package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FireworkRocketItem.class)
public class FireworkRocketUseSoundMixin {
   @Unique
   private static void soundify$playForLocalPlayer(Level var0, Player var1) {
      if (var0.isClientSide() && var1 == Minecraft.getInstance().player) {
         SoundPlayback.playOnPlayerConfigured(var1, "firework_use", 0.8F);
      }
   }

   @Inject(method = "use", at = @At("RETURN"))
   private void soundify$playElytraBoostSound(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (var4.getReturnValue() == InteractionResult.SUCCESS) {
         soundify$playForLocalPlayer(var1, var2);
      }
   }

   @Inject(method = "useOn", at = @At("RETURN"))
   private void soundify$playLaunchSound(UseOnContext var1, CallbackInfoReturnable<InteractionResult> var2) {
      Player var3 = var1.getPlayer();
      if (var2.getReturnValue() == InteractionResult.SUCCESS && var3 != null) {
         soundify$playForLocalPlayer(var1.getLevel(), var3);
      }
   }
}
