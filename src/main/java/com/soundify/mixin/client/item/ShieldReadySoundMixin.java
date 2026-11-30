package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemCooldowns.class)
public class ShieldReadySoundMixin {
   @Unique
   private final Set<Identifier> soundify$shieldCooldowns = new HashSet<>();

   @Unique
   private boolean soundify$isShieldGroup(ItemStack var1, Identifier var2) {
      return var1.getItem() instanceof ShieldItem && ((ItemCooldowns)(Object)this).getCooldownGroup(var1).equals(var2);
   }

   @Inject(method = "onCooldownEnded", at = @At("TAIL"))
   private void soundify$onShieldReady(Identifier var1, CallbackInfo var2) {
      if (this.soundify$shieldCooldowns.remove(var1)) {
         LocalPlayer var3 = Minecraft.getInstance().player;
         if (var3 != null && var3.getCooldowns() == (Object)this && var3.isAlive() && !var3.isSpectator()) {
            SoundPlayback.playOnPlayerConfigured(var3, "shield_ready", 1.0F);
         }
      }
   }

   @Inject(method = "onCooldownStarted", at = @At("TAIL"))
   private void soundify$onShieldDisabled(Identifier var1, int var2, CallbackInfo var3) {
      LocalPlayer var4 = Minecraft.getInstance().player;
      if (var4 != null && var4.getCooldowns() == (Object)this && var2 > 0) {
         if (var1.equals(Identifier.withDefaultNamespace("shield"))
            || this.soundify$isShieldGroup(var4.getMainHandItem(), var1)
            || this.soundify$isShieldGroup(var4.getOffhandItem(), var1)) {
            this.soundify$shieldCooldowns.add(var1);
         }
      }
   }
}
