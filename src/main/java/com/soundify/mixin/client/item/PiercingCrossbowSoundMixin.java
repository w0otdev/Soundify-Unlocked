package com.soundify.mixin.client.item;

import com.soundify.feature.item.arrow.LocalArrowSoundPacketTracker;
import com.soundify.feature.item.crossbow.CrossbowReadySoundTracker;
import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CrossbowItem.class)
public class PiercingCrossbowSoundMixin {
   @Inject(
      method = "use",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;startUsingItem(Lnet/minecraft/world/InteractionHand;)V")
   )
   private void soundify$trackPiercingCrossbowLoad(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      try {
         if (var1 == null || !var1.isClientSide() || var2 != Minecraft.getInstance().player) {
            return;
         }

         ItemStack var5 = var2.getItemInHand(var3);
         ItemStack var6 = var2.getProjectile(var5);
         if (var6 != null && var6.is(Items.FIREWORK_ROCKET)) {
            return;
         }

         Registry var7 = var1.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
         Reference var8 = var7.getOrThrow(Enchantments.PIERCING);
         int var9 = var5.getEnchantments().getLevel(var8);
         if (var9 > 0) {
            CrossbowReadySoundTracker.recordPiercingLoad();
         }
      } catch (Throwable var10) {
      }
   }

   @Inject(method = "performShooting", at = @At("HEAD"))
   private void onCrossbowShoot(
      Level var1, LivingEntity var2, InteractionHand var3, ItemStack var4, float var5, float var6, @Nullable LivingEntity var7, CallbackInfo var8
   ) {
      try {
         if (var1 == null || !var1.isClientSide() || !(var2 instanceof Player) || var2 != Minecraft.getInstance().player) {
            return;
         }

         Player var9 = (Player)var2;
         if (var4 == null) {
            return;
         }

         ChargedProjectiles var10 = var4.getOrDefault(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY);
         int var11 = 0;
         if (var10 != null && !var10.isEmpty()) {
            for (ItemStackTemplate var13 : var10.items()) {
               if (var13 != null && !var13.is(Items.FIREWORK_ROCKET)) {
                  var11++;
               }
            }
         }

         if (var9.isUnderWater() && var11 > 0) {
            LocalArrowSoundPacketTracker.recordLocalShot(SoundEvents.CROSSBOW_SHOOT, var11, var9.getX(), var9.getY(), var9.getZ());

            for (int var20 = 0; var20 < var11; var20++) {
               SoundPlayback.playOnPlayerConfigured(var9, "arrow_shoot_underwater", 0.65F);
            }

            return;
         }

         Registry var19 = var1.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
         int var21 = 0;
         int var14 = 0;

         try {
            Reference var15 = var19.getOrThrow(Enchantments.PIERCING);
            var21 = var4.getEnchantments().getLevel(var15);
         } catch (Throwable var17) {
         }

         try {
            Reference var22 = var19.getOrThrow(Enchantments.MULTISHOT);
            var14 = var4.getEnchantments().getLevel(var22);
         } catch (Throwable var16) {
         }

         if (var21 > 0) {
            SoundPlayback.playOnPlayerConfigured(var9, "crossbow_piercing", 0.65F);
         }

         if (var14 > 0) {
            SoundPlayback.playOnPlayerConfigured(var9, "crossbow_multishoot", 0.65F);
         }
      } catch (Throwable var18) {
      }
   }
}
