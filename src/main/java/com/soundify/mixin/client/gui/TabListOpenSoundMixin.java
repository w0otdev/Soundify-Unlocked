package com.soundify.mixin.client.gui;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerTabOverlay.class)
public class TabListOpenSoundMixin {
   @Unique
   private static boolean soundify$soundPlayed = false;
   @Shadow
   private boolean visible;

   @Inject(method = "extractRenderState", at = @At("HEAD"))
   private void onRender(GuiGraphicsExtractor var1, int var2, Scoreboard var3, Objective var4, CallbackInfo var5) {
      if (!soundify$soundPlayed) {
         SoundPlayback.playInstance(
            new SimpleSoundInstance(
               Identifier.fromNamespaceAndPath("soundify-reborn", "tab_open"),
               SoundSource.UI,
               1.0F,
               1.0F,
               SoundInstance.createUnseededRandom(),
               false,
               0,
               Attenuation.NONE,
               0.0,
               0.0,
               0.0,
               true
            )
         );
         soundify$soundPlayed = true;
      }
   }

   @Inject(method = "setVisible", at = @At("HEAD"))
   private void onSetVisible(boolean var1, CallbackInfo var2) {
      if (!var1) {
         soundify$soundPlayed = false;
      }
   }
}
