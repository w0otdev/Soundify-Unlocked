package com.soundify.mixin.client.gui;

import com.soundify.ui.UiScale;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Minecraft.class)
public abstract class SoundifyGuiScaleMixin {
   @ModifyArg(method = "resizeGui", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/platform/Window;setGuiScale(I)V"), index = 0)
   private int soundify$useScreenGuiScale(int var1) {
      return UiScale.resolve(var1);
   }
}
