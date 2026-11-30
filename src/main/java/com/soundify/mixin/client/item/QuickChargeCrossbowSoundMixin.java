package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CrossbowItem.class)
public class QuickChargeCrossbowSoundMixin {
   @Inject(
      method = "use",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;startUsingItem(Lnet/minecraft/world/InteractionHand;)V")
   )
   private void soundify$playQuickChargeSound(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      try {
         if (var1 == null || !var1.isClientSide() || var2 != Minecraft.getInstance().player) {
            return;
         }

         ItemStack var5 = var2.getItemInHand(var3);
         Registry var6 = var1.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
         Reference var7 = var6.getOrThrow(Enchantments.QUICK_CHARGE);
         int var8 = var5.getEnchantments().getLevel(var7);
         if (var8 > 0) {
            SoundPlayback.playOnPlayerConfigured(var2, "crossbow_quick_charge", 0.65F);
         }
      } catch (Throwable var9) {
      }
   }
}
