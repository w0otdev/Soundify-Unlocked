package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class DrinkUseSoundMixin {
   @Inject(method = "finishUsingItem", at = @At("HEAD"))
   private void onDrinkFinish(ItemStack var1, Level var2, LivingEntity var3, CallbackInfoReturnable<ItemStack> var4) {
      if (var2.isClientSide() && var3 == Minecraft.getInstance().player) {
         Item var5 = (Item)(Object)this;
         String var6 = var5.getDescriptionId();
         if (var5 instanceof PotionItem || var6.contains("milk_bucket") || var6.contains("ominous_bottle")) {
            var3.playSound(SoundTriggers.get("drink_finish"), 1.0F, 1.0F);
         }
      }
   }

   @Inject(method = "use", at = @At("RETURN"))
   private void onDrinkStart(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<Object> var4) {
      if (var1.isClientSide() && var2 == Minecraft.getInstance().player) {
         Item var5 = (Item)(Object)this;
         String var6 = var5.getDescriptionId();
         if ((var5 instanceof PotionItem || var6.contains("ominous_bottle") || var6.contains("honey_bottle")) && var2.isUsingItem()) {
            SoundPlayback.playOnPlayerConfigured(var2, "potion_open", 1.0F);
         }
      }
   }
}
