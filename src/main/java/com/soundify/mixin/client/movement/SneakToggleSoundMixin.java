package com.soundify.mixin.client.movement;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyMapping.class)
public abstract class SneakToggleSoundMixin {
   @Unique
   private static final SoundPitch soundify$standPitch = new SoundPitch("stand");
   @Unique
   private static final SoundPitch soundify$sneakPitch = new SoundPitch("sneak");

   @Unique
   private void soundify$playSneakSound(LocalPlayer var1, String var2) {
      SoundPitch var3 = "stand".equals(var2) ? soundify$standPitch : soundify$sneakPitch;
      float var4 = var3.next(var1.level().getRandom());
      SoundPlayback.playUiConfigured(var2, var4, 0.3F);
   }

   @Inject(method = "setDown", at = @At("HEAD"))
   private void soundify$playSneakToggleSound(boolean var1, CallbackInfo var2) {
      KeyMapping var3 = (KeyMapping)(Object)this;
      Minecraft var4 = Minecraft.getInstance();
      if (var4 != null && var4.options != null && var3 == var4.options.keyShift && var3.isDown() != var1) {
         LocalPlayer var5 = var4.player;
         if (var5 != null && var5.level() != null) {
            this.soundify$playSneakSound(var5, var1 ? "sneak" : "stand");
         }
      }
   }
}
