package com.soundify.mixin.client.audio;

import com.soundify.sound.replacement.ExternalAudioStreamFactory;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundBufferLibrary.class)
public abstract class CustomAudioStreamMixin {
   @Inject(method = "getStream", at = @At("HEAD"), cancellable = true)
   private void soundify$openCustomAudioStream(Identifier var1, boolean var2, CallbackInfoReturnable<CompletableFuture<AudioStream>> var3) {
      if (ExternalAudioStreamFactory.hasSource(var1)) {
         var3.setReturnValue(CompletableFuture.supplyAsync(() -> {
            try {
               return ExternalAudioStreamFactory.open(var1, var2);
            } catch (IOException var3x) {
               throw new CompletionException(var3x);
            }
         }));
      }
   }
}
