package com.soundify.sound;

import com.soundify.mixin.client.audio.SoundManagerReloadInvoker;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Util;
import net.minecraft.util.profiling.InactiveProfiler;

public final class SoundReloader {
   private static CompletableFuture<Void> current = CompletableFuture.completedFuture(null);

   private SoundReloader() {
   }

   public static CompletableFuture<Void> reloadSounds() {
      Minecraft var0 = Minecraft.getInstance();
      if (var0.gui.overlay() instanceof LoadingOverlay) {
         return var0.reloadResourcePacks();
      }

      current = current.<Object>handle((var0x, var1) -> null).thenComposeAsync(var1 -> startReload(var0), var0);
      return current;
   }

   private static CompletableFuture<Void> startReload(Minecraft var0) {
      ResourceManager var1 = var0.getResourceManager();
      SoundManagerReloadInvoker var2 = (SoundManagerReloadInvoker)var0.getSoundManager();
      return CompletableFuture.<Object>supplyAsync(() -> var2.soundify$prepare(var1, InactiveProfiler.INSTANCE), Util.backgroundExecutor())
         .thenAcceptAsync(var2x -> var2.soundify$apply(var2x, var1, InactiveProfiler.INSTANCE), var0);
   }
}
