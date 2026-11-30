package com.soundify.mixin.client.combat;

import com.soundify.feature.combat.CombatSoundHandler;
import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public class LungeAttackSoundMixin {
   private static final int MIN_LUNGE_FOOD_LEVEL = 7;

   @Inject(method = "piercingAttack", at = @At("HEAD"))
   private void onSpearJabWithLunge(SwingAnimation var1, PiercingWeapon var2, CallbackInfo var3) {
      Minecraft var4 = Minecraft.getInstance();
      if (var4.player != null && var4.level != null && !var4.player.isPassenger()) {
         ItemStack var5 = var4.player.getMainHandItem();
         int var6 = var5.isEmpty()
            ? 0
            : var5.getEnchantments().getLevel(var4.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LUNGE));
         boolean var7 = var6 > 0 && (var4.player.isCreative() || var4.player.getFoodData().getFoodLevel() >= 7);
         CombatSoundHandler.getInstance().onSpearAttack();
         if (var7) {
            SoundPlayback.playOnPlayerConfigured(var4.player, "lunge_attack", 0.5F);
         }
      }
   }

   @Inject(method = "useItem", at = @At("HEAD"))
   private void onSpearChargeStart(Player var1, InteractionHand var2, CallbackInfoReturnable<InteractionResult> var3) {
      Minecraft var4 = Minecraft.getInstance();
      if (var1 == var4.player && var2 == InteractionHand.MAIN_HAND) {
         if (var1.getItemInHand(var2).has(DataComponents.KINETIC_WEAPON)) {
            CombatSoundHandler.getInstance().onSpearChargeStart();
         }
      }
   }
}
