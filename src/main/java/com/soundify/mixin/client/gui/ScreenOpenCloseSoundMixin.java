package com.soundify.mixin.client.gui;

import com.soundify.feature.gui.GuiSoundPlayback;
import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.ScreenSoundData;
import com.soundify.sound.trigger.ScreenSoundRegistry;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;
import net.minecraft.client.gui.screens.inventory.BookViewScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.inventory.LecternScreen;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class ScreenOpenCloseSoundMixin {
   private static final SoundPitch OPEN_PITCH = new SoundPitch(0.9F, 1.1F);
   @Shadow
   private Screen screen;

   @Inject(method = "setScreen", at = @At("HEAD"))
   private void onSetScreen(Screen var1, CallbackInfo var2) {
      Screen var3 = this.screen;
      if (var3 != var1) {
         boolean var4 = var3 instanceof ChatScreen;
         boolean var5 = var1 instanceof ChatScreen;
         boolean var6 = var1 instanceof AbstractContainerScreen;
         boolean var7 = var1 instanceof LecternScreen || var1 instanceof BookViewScreen || var1 instanceof BookEditScreen;
         boolean var8 = this.isPlayerInventoryScreen(var3);
         boolean var9 = this.isPlayerInventoryScreen(var1);
         if (var3 == null && var1 != null) {
            if (var5) {
               this.playOpenSound("chatopen");
            } else if (var9) {
               this.playSound("inventory_open");
            } else if (var7) {
               this.playScreenSpecificSound(MenuType.LECTERN, var1);
            } else if (var6) {
               this.playScreenSpecificSound((AbstractContainerScreen<?>)var1);
            }
         } else if (var3 != null && var1 == null) {
            if (var4) {
               this.playSound("chatclose");
            } else if (var8 && GuiSoundPlayback.isClosedByKey) {
               this.playSound("inventory_close");
            }
         } else if (var3 != null && var1 != null) {
            if (var4 && !var5) {
               this.playSound("chatclose");
            } else if (!var4 && var5) {
               this.playOpenSound("chatopen");
            }
         }

         GuiSoundPlayback.isClosedByKey = false;
      }
   }

   private void playSoundEvent(SoundEvent var1, float var2, float var3) {
      SoundPlayback.playUiConfigured(var1, OPEN_PITCH.applyForSound(var1.location().toString(), var2), var3);
   }

   private void playSound(String var1) {
      this.playSound(var1, 1.0F);
   }

   private void playOpenSound(String var1) {
      this.playSound(var1, OPEN_PITCH.next());
   }

   private boolean playScreenSpecificSound(MenuType<?> var1, Screen var2) {
      ScreenSoundData var3 = ScreenSoundRegistry.getSoundDataForScreen(var1);
      if (var3 != null) {
         this.playSoundEvent(var3.getSound(), OPEN_PITCH.next(), var3.getVolume());
         return true;
      } else {
         return false;
      }
   }

   private void playSound(String var1, float var2) {
      SoundEvent var3 = SoundTriggers.get(var1);
      SoundPlayback.playUiConfigured(var3, OPEN_PITCH.applyForSound(var3.location().toString(), var2), 1.0F);
   }

   private boolean playScreenSpecificSound(AbstractContainerScreen<?> var1) {
      try {
         AbstractContainerMenu var2 = var1.getMenu();
         if (var2 == null) {
            return false;
         } else {
            MenuType var3 = var2.getType();
            if (var3 == null) {
               return false;
            } else {
               ScreenSoundData var4 = ScreenSoundRegistry.getSoundDataForScreen(var3);
               if (var4 != null) {
                  this.playSoundEvent(var4.getSound(), OPEN_PITCH.next(), var4.getVolume());
                  return true;
               } else {
                  return false;
               }
            }
         }
      } catch (Exception var5) {
         return false;
      }
   }

   private boolean isPlayerInventoryScreen(Screen var1) {
      return var1 instanceof InventoryScreen || var1 instanceof CreativeModeInventoryScreen;
   }
}
