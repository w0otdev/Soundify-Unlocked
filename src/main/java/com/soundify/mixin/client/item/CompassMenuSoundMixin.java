package com.soundify.mixin.client.item;

import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class CompassMenuSoundMixin {
   @Unique
   private static final long DELAY = 100000000L;
   @Unique
   private boolean soundify$hasPlayed;
   @Unique
   private long soundify$lastPlayTime = 0L;

   @Unique
   private void playCompassSound() {
      Minecraft var1 = Minecraft.getInstance();
      SoundPlayback.playInstance(
         new SimpleSoundInstance(SoundTriggers.get("compass_use"), SoundSource.PLAYERS, 1.0F, 1.0F, RandomSource.create(), 0.0, 0.0, 0.0)
      );
   }

   public CompassMenuSoundMixin() {
      this.soundify$hasPlayed = false;
   }

   @Inject(method = "setScreen", at = @At("TAIL"))
   private void onCompassGuiOpen(Screen var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.player != null && var3.level != null) {
         if (var1 == null) {
            this.soundify$hasPlayed = false;
         } else if (!(var1 instanceof InventoryScreen) && !(var1 instanceof CreativeModeInventoryScreen) && !(var1 instanceof MerchantScreen)) {
            if (var1 instanceof AbstractContainerScreen) {
               ItemStack var4 = var3.player.getMainHandItem();
               if (!var4.isEmpty() && (var4.getItem() == Items.COMPASS || var4.getItem() == Items.RECOVERY_COMPASS) && !this.soundify$hasPlayed) {
                  long var5 = System.nanoTime();
                  if (var5 - this.soundify$lastPlayTime >= 100000000L) {
                     this.playCompassSound();
                     this.soundify$lastPlayTime = var5;
                     this.soundify$hasPlayed = true;
                  }
               }
            }
         }
      }
   }
}
