package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.LingeringPotionItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({SplashPotionItem.class, LingeringPotionItem.class})
public class PotionThrowSoundMixin {
   private static final SoundPitch THROW_PITCH = new SoundPitch(0.8F, 1.2F);

   @Redirect(
      method = "use",
      require = 0,
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/Entity;DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"
      )
   )
   private void soundify$cancelVanillaPotionThrow(
      Level var1, Entity var2, double var3, double var5, double var7, SoundEvent var9, SoundSource var10, float var11, float var12
   ) {
   }

   @Inject(method = "use", at = @At("HEAD"))
   private void soundify$playPotionThrow(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      Minecraft var5 = Minecraft.getInstance();
      if (var1.isClientSide() && var2 == var5.player) {
         boolean var6 = (Object)this instanceof LingeringPotionItem;
         String var7 = var6 ? "lingering_potion_throw" : "splash_potion_throw";
         SoundEvent var8 = SoundTriggers.get(var7);
         float var9 = THROW_PITCH.applyForSound(var7, THROW_PITCH.next(var1.getRandom()));
         SoundPlayback.playOnEntityConfigured(var2, var8, var6 ? SoundSource.NEUTRAL : SoundSource.PLAYERS, 0.5F, var9);
      }
   }
}
