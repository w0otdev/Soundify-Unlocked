package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TridentItem.class)
public class TridentRiptideSoundMixin {
   @Inject(
      method = "releaseUsing",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;startAutoSpinAttack(IFLnet/minecraft/world/item/ItemStack;)V",
         shift = Shift.AFTER
      )
   )
   private void soundify$playRiptideUseSound(ItemStack var1, Level var2, LivingEntity var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      if (var2.isClientSide() && var3 instanceof Player var6 && var6 == Minecraft.getInstance().player) {
         SoundPlayback.playOnPlayerConfigured(var6, "riptide_use", 1.0F);
      }
   }
}
