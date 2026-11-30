package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class ShieldRaiseSoundMixin {
   @Unique
   private static final SoundPitch soundify$shieldPitch = new SoundPitch("shield_use");

   @Inject(method = "startUsingItem", at = @At("HEAD"))
   private void soundify$playShieldRaiseSound(InteractionHand var1, CallbackInfo var2) {
      LivingEntity var3 = (LivingEntity)(Object)this;
      Minecraft var4 = Minecraft.getInstance();
      if (var3 instanceof Player var5 && var5 == var4.player && var3.level().isClientSide() && !var3.isUsingItem()) {
         ItemStack var6 = var3.getItemInHand(var1);
         if (!var6.isEmpty() && var6.getItem() instanceof ShieldItem) {
            float var7 = soundify$shieldPitch.next();
            SoundPlayback.playOnPlayerConfigured(var5, SoundTriggers.get("shield_use"), 0.8F, var7);
         }
      }
   }
}
