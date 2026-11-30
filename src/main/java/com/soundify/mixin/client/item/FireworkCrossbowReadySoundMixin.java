package com.soundify.mixin.client.item;

import com.soundify.feature.item.crossbow.FireworkCrossbowSoundTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CrossbowItem.class)
public class FireworkCrossbowReadySoundMixin {
   @Inject(
      method = "use",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;startUsingItem(Lnet/minecraft/world/InteractionHand;)V")
   )
   private void soundify$trackFireworkLoad(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      try {
         if (var1 == null || !var1.isClientSide() || var2 != Minecraft.getInstance().player) {
            return;
         }

         ItemStack var5 = var2.getItemInHand(var3);
         ItemStack var6 = var2.getProjectile(var5);
         if (var6 != null && var6.is(Items.FIREWORK_ROCKET)) {
            FireworkCrossbowSoundTracker.recordLoadingFirework();
         }
      } catch (Throwable var7) {
      }
   }

   @Inject(method = "performShooting", at = @At("HEAD"))
   private void soundify$trackFireworkShot(
      Level var1, LivingEntity var2, InteractionHand var3, ItemStack var4, float var5, float var6, LivingEntity var7, CallbackInfo var8
   ) {
      try {
         if (var1 == null || !var1.isClientSide() || var2 != Minecraft.getInstance().player) {
            return;
         }

         if (var4 == null) {
            return;
         }

         ChargedProjectiles var9 = var4.getOrDefault(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY);
         if (var9 != null && var9.contains(Items.FIREWORK_ROCKET)) {
            FireworkCrossbowSoundTracker.recordFireworkShot();
         }
      } catch (Throwable var10) {
      }
   }
}
