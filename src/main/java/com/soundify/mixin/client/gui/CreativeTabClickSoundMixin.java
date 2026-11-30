package com.soundify.mixin.client.gui;

import com.soundify.feature.gui.CreativeTabSoundState;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeInventoryScreen.class)
public class CreativeTabClickSoundMixin {
   @Shadow
   private static CreativeModeTab selectedTab;

   @Inject(method = "selectTab", at = @At("HEAD"))
   private void soundify$onSelectTab(CreativeModeTab var1, CallbackInfo var2) {
      if (CreativeTabSoundState.isMouseDownInCreative() && selectedTab != var1) {
         CreativeTabSoundState.markPendingReleaseSound();
      }
   }
}
