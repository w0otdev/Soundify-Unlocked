package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({EggItem.class, SnowballItem.class, ExperienceBottleItem.class})
public class ProjectileThrowSoundMixin {
   private String soundId() {
      Object var1 = this;
      if (var1 instanceof EggItem) {
         return "egg_throw";
      } else {
         return var1 instanceof SnowballItem ? "snowball_throw" : "xp_bottle_throw";
      }
   }

   @Redirect(
      method = "use",
      require = 0,
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/Entity;DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"
      )
   )
   private void soundify$cancelVanillaProjectileThrow(
      Level var1, Entity var2, double var3, double var5, double var7, SoundEvent var9, SoundSource var10, float var11, float var12
   ) {
   }

   @Inject(method = "use", at = @At("HEAD"))
   private void soundify$playProjectileThrow(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<?> var4) {
      Minecraft var5 = Minecraft.getInstance();
      if (var1.isClientSide() && var2 == var5.player) {
         String var6 = this.soundId();
         SoundEvent var7 = SoundTriggers.get(var6);
         SoundPlayback.playOnEntityConfigured(var2, var7, SoundSource.PLAYERS, 0.5F, SoundPlayback.applyConfiguredPitch(var6, 1.0F));
      }
   }
}
