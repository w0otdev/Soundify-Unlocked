package com.soundify.mixin.client.audio;

import java.util.Map;
import net.minecraft.client.resources.sounds.SoundEventRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(targets = "net.minecraft.client.sounds.SoundManager$Preparations")
public interface SoundManagerPreparationsAccessor {
   @Accessor("soundCache")
   Map<Identifier, Resource> soundify$getSoundCache();

   @Invoker("handleRegistration")
   void soundify$handleRegistration(Identifier var1, SoundEventRegistration var2);
}
