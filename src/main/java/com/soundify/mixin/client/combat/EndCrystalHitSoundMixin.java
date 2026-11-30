package com.soundify.mixin.client.combat;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public class EndCrystalHitSoundMixin {
   @Inject(method = "attackVisualEffects", at = @At("HEAD"))
   private void soundify$playCrystalHitSound(Entity var1, boolean var2, boolean var3, boolean var4, boolean var5, float var6, CallbackInfo var7) {
      Player var8 = (Player)(Object)this;
      if (var8 == Minecraft.getInstance().player && var8.level() instanceof ClientLevel var9 && var1 instanceof EndCrystal) {
         SoundPlayback.playLocalConfigured(var9, var1.getX(), var1.getY(), var1.getZ(), "end_crystal_hit", SoundSource.PLAYERS, 1.0F, false);
      }
   }
}
