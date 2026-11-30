package com.soundify.mixin.client.server;

import com.soundify.feature.bedwars.BedwarsSoundConditions;
import com.soundify.sound.SoundPlayback;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.PrimedTnt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(ClientLevel.class)
public class BedwarsTntTimerSoundMixin {
   @Unique
   private static final double MAX_TNT_DISTANCE_SQ = 256.0;

   @Inject(method = "addEntity", at = @At("RETURN"))
   private void soundify$playTimerOnTntSpawn(Entity var1, CallbackInfo var2) {
      if (var1 instanceof PrimedTnt var3) {
         ClientLevel var4 = (ClientLevel)(Object)this;
         LocalPlayer var5 = Minecraft.getInstance().player;
         if (BedwarsSoundConditions.canPlayBedwarsSounds(var5, var4)) {
            if (!(var5.distanceToSqr(var3) > 256.0)) {
               SoundPlayback.playLocalConfigured(var4, var3.getX(), var3.getY(), var3.getZ(), "timer", SoundSource.BLOCKS, 1.0F, false);
            }
         }
      }
   }
}
