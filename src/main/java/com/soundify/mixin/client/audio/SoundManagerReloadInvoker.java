package com.soundify.mixin.client.audio;

import net.minecraft.client.sounds.SoundManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(SoundManager.class)
public interface SoundManagerReloadInvoker {
   @Invoker("apply")
   void soundify$apply(Object var1, ResourceManager var2, ProfilerFiller var3);

   @Invoker("prepare")
   Object soundify$prepare(ResourceManager var1, ProfilerFiller var2);
}
