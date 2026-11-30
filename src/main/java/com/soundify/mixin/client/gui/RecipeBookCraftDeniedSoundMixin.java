package com.soundify.mixin.client.gui;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.world.item.crafting.display.RecipeDisplayId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RecipeBookComponent.class)
public abstract class RecipeBookCraftDeniedSoundMixin {
   @Inject(method = "tryPlaceRecipe", at = @At("HEAD"))
   private void soundify$playForMissingIngredients(RecipeCollection var1, RecipeDisplayId var2, boolean var3, CallbackInfoReturnable<Boolean> var4) {
      if (!var1.isCraftable(var2)) {
         SoundPlayback.playUiConfigured("craft_denied", SoundPlayback.applyConfiguredPitch("craft_denied", 1.0F), 0.8F);
      }
   }
}
