package com.soundify.mixin.client.item;

import com.soundify.feature.item.arrow.LocalArrowSoundPacketTracker;
import com.soundify.feature.item.bow.BowUseSoundState;
import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BowItem.class)
public class BowReleaseSoundMixin {
   private boolean soundify$isStillHoldingReleasedBow(Player var1, ItemStack var2) {
      return var2 == var1.getItemInHand(InteractionHand.MAIN_HAND) || var2 == var1.getItemInHand(InteractionHand.OFF_HAND);
   }

   @Inject(method = "releaseUsing", at = @At("RETURN"))
   private void onBowShoot(ItemStack var1, Level var2, LivingEntity var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      if ((Boolean)var5.getReturnValue()) {
         if (var2.isClientSide() && var3 instanceof Player var6 && var6 == Minecraft.getInstance().player) {
            if (BowUseSoundState.consumeRecentHotbarSwapCancel()) {
               return;
            }

            if (!this.soundify$isStillHoldingReleasedBow(var6, var1)) {
               return;
            }

            if (var6.isUnderWater()) {
               LocalArrowSoundPacketTracker.recordLocalShot(SoundEvents.ARROW_SHOOT, 1, var6.getX(), var6.getY(), var6.getZ());
               SoundPlayback.playOnPlayerConfigured(var6, "arrow_shoot_underwater", 0.65F);
               return;
            }

            int var7 = var1.getEnchantments().getLevel(var2.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.POWER));
            int var8 = var1.getEnchantments().getLevel(var2.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FLAME));
            boolean var9 = false;
            if (var7 > 0) {
               SoundPlayback.playOnPlayerConfigured(var6, "bow_power", 0.65F);
               var9 = true;
            }

            if (var8 > 0) {
               SoundPlayback.playOnPlayerConfigured(var6, "bow_flame", 0.65F);
               var9 = true;
            }

            if (!var9) {
               SoundPlayback.playOnPlayerConfigured(var6, "bow_shoot", 0.65F);
            }
         }
      }
   }

   @Redirect(
      method = "releaseUsing",
      require = 0,
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/Entity;DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"
      )
   )
   private void cancelVanillaSound(Level var1, Entity var2, double var3, double var5, double var7, SoundEvent var9, SoundSource var10, float var11, float var12) {
   }
}
