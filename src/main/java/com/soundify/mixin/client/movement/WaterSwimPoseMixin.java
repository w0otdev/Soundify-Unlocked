package com.soundify.mixin.client.movement;

import com.soundify.feature.movement.WaterSwimSoundHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class WaterSwimPoseMixin {
   @Unique
   private Pose soundify$previousPose;

   @Inject(method = "setPose", at = @At("TAIL"))
   private void soundify$playWaterSwimStartSound(Pose var1, CallbackInfo var2) {
      Entity var3 = (Entity)(Object)this;
      if (this.soundify$previousPose != Pose.SWIMMING
         && var1 == Pose.SWIMMING
         && var3 instanceof LocalPlayer var4
         && var4 == Minecraft.getInstance().player
         && var4.isInWater()) {
         WaterSwimSoundHandler.onWaterSwimmingStarted(var4);
      }

      this.soundify$previousPose = null;
   }

   @Inject(method = "setPose", at = @At("HEAD"))
   private void soundify$capturePreviousPose(Pose var1, CallbackInfo var2) {
      this.soundify$previousPose = ((Entity)(Object)this).getPose();
   }
}
