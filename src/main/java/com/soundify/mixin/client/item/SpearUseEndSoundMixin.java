package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.KineticWeapon;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class SpearUseEndSoundMixin {
   private boolean soundify$spearEndPlayed;

   @Inject(method = "tick", at = @At("TAIL"))
   private void soundify$playSpearEndSound(CallbackInfo var1) {
      LivingEntity var2 = (LivingEntity)(Object)this;
      if (var2 instanceof Player var3 && var2.level().isClientSide() && var3 == Minecraft.getInstance().player) {
         if (var3.isUsingItem() && var3.getUseItem().has(DataComponents.KINETIC_WEAPON)) {
            KineticWeapon var4 = var3.getUseItem().get(DataComponents.KINETIC_WEAPON);
            if (!this.soundify$spearEndPlayed && var4 != null && var3.getTicksUsingItem() >= var4.computeDamageUseDuration()) {
               SoundPlayback.playOnPlayerConfigured(var3, "spear_end", 1.0F);
               this.soundify$spearEndPlayed = true;
            }
         } else {
            this.soundify$spearEndPlayed = false;
         }
      }
   }
}
