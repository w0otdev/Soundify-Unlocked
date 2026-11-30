package com.soundify.mixin.client.audio;

import com.soundify.sound.replacement.ReplacementEventRegistry;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundManager.class)
public abstract class CustomSoundReplacementMixin {
   @Inject(
      method = "prepare(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)Lnet/minecraft/client/sounds/SoundManager$Preparations;",
      at = @At("RETURN")
   )
   private void soundify$addCustomSoundReplacements(ResourceManager var1, ProfilerFiller var2, CallbackInfoReturnable<Object> var3) {
      SoundManagerPreparationsAccessor var4 = (SoundManagerPreparationsAccessor)var3.getReturnValue();
      ReplacementEventRegistry.applyTo(var4.soundify$getSoundCache(), var4::soundify$handleRegistration);
   }
}
