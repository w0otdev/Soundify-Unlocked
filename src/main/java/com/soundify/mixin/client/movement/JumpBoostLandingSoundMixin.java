package com.soundify.mixin.client.movement;

import com.soundify.feature.movement.HeadHitSoundHandler;
import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class JumpBoostLandingSoundMixin {
   @Unique
   private static final SoundPitch soundify$jumpPitch = new SoundPitch("player_jumpboost");
   @Unique
   private static final int soundify$JOIN_EFFECT_GRACE_TICKS = 20;

   @Inject(method = "jumpFromGround", at = @At("HEAD"))
   private void soundify$onJump(CallbackInfo var1) {
      LivingEntity var2 = (LivingEntity)(Object)this;
      if (var2 instanceof Player var3) {
         if (var2.level().isClientSide() && var3 == Minecraft.getInstance().player) {
            if (var3.tickCount >= 20) {
               HeadHitSoundHandler.onJump(var3);
               if (var3.hasEffect(MobEffects.JUMP_BOOST)) {
                  float var4 = soundify$jumpPitch.next(var2.level().getRandom());
                  SoundPlayback.playOnPlayerConfigured(var3, SoundTriggers.get("player_jumpboost"), 0.4F, var4);
               }
            }
         }
      }
   }
}
