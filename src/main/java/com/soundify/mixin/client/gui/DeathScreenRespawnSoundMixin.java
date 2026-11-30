package com.soundify.mixin.client.gui;

import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.DeathScreen.TitleConfirmScreen;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public class DeathScreenRespawnSoundMixin {
   @Inject(method = "respawn", at = @At("HEAD"))
   private void soundify$playReviveOnDeathScreenRespawn(CallbackInfo var1) {
      Minecraft var2 = Minecraft.getInstance();
      Screen var3 = var2.gui.screen();
      if (this.soundify$isDeathScreenRespawn(var3)) {
         this.soundify$playReviveSound(var2);
      }
   }

   @Unique
   private void soundify$playReviveSound(Minecraft var1) {
      SoundPlayback.playUi(SoundTriggers.get("death_screen_respawn"), 1.0F, 1.0F);
   }

   @Unique
   private boolean soundify$isDeathScreenRespawn(Screen var1) {
      return var1 instanceof DeathScreen || var1 instanceof TitleConfirmScreen;
   }
}
