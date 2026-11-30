package com.soundify.mixin.client.audio;

import com.soundify.sound.DirectionalSoundInstance;
import com.soundify.sound.SoundPlaybackMetadata;
import com.soundify.sound.catalog.CustomSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(AbstractSoundInstance.class)
public abstract class SoundDirectionMixin implements DirectionalSoundInstance {
   @Shadow
   @Final
   protected Identifier identifier;
   @Shadow
   protected double x;
   @Shadow
   protected Attenuation attenuation;
   @Shadow
   protected double y;
   @Shadow
   protected boolean relative;
   @Shadow
   protected double z;

   @Override
   public void soundify$applyDirection() {
      CustomSounds.SoundEntry var1 = SoundPlaybackMetadata.entry(this.identifier);
      if (var1 != null && !var1.vanilla()) {
         if (!var1.direction()) {
            this.relative = true;
            this.attenuation = Attenuation.NONE;
            this.x = this.y = this.z = 0.0;
         } else {
            if (this.relative) {
               Vec3 var2 = Minecraft.getInstance().gameRenderer.mainCamera().position();
               this.x = var2.x;
               this.y = var2.y;
               this.z = var2.z;
            }

            this.relative = false;
            this.attenuation = Attenuation.LINEAR;
         }
      }
   }
}
