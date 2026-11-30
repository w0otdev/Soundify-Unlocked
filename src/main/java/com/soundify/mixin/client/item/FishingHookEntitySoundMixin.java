package com.soundify.mixin.client.item;

import com.soundify.feature.item.FishingCatchSoundTracker;
import com.soundify.sound.SoundPlayback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.projectile.FishingHook;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FishingHook.class)
public class FishingHookEntitySoundMixin {
   @Final
   @Shadow
   private static EntityDataAccessor<Boolean> DATA_BITING;
   @Final
   @Shadow
   private static EntityDataAccessor<Integer> DATA_HOOKED_ENTITY;
   @Unique
   private boolean soundify$playedEntityReel;
   @Unique
   private boolean soundify$wasBiting;
   @Unique
   private boolean soundify$playedEntityHook;

   @Inject(method = "handleEntityEvent", at = @At("HEAD"))
   private void soundify$onEntityReeled(byte var1, CallbackInfo var2) {
      FishingHook var3 = (FishingHook)(Object)this;
      if (var1 == 31 && var3.level().isClientSide() && !this.soundify$playedEntityReel) {
         LocalPlayer var4 = Minecraft.getInstance().player;
         if (var4 != null && var3.getOwner() == var4) {
            this.soundify$playedEntityReel = true;
            SoundPlayback.playOnPlayerConfigured(var4, "fishing_reel_entity", 1.0F);
         }
      }
   }

   @Inject(method = "onSyncedDataUpdated", at = @At("RETURN"))
   private void soundify$onFishBite(EntityDataAccessor<?> var1, CallbackInfo var2) {
      FishingHook var3 = (FishingHook)(Object)this;
      if (var3.level().isClientSide() && DATA_BITING.equals(var1)) {
         boolean var4 = var3.getEntityData().get(DATA_BITING);
         boolean var5 = var4 && !this.soundify$wasBiting;
         this.soundify$wasBiting = var4;
         LocalPlayer var6 = Minecraft.getInstance().player;
         if (var6 != null && var3.getOwner() == var6) {
            FishingCatchSoundTracker.onBiteUpdated(var3, var4);
            if (var5) {
               SoundPlayback.playOnPlayerConfigured(var6, "fishing_hook_entity", 1.0F);
            }
         }
      }
   }

   @Inject(method = "onSyncedDataUpdated", at = @At("RETURN"))
   private void soundify$onEntityHooked(EntityDataAccessor<?> var1, CallbackInfo var2) {
      FishingHook var3 = (FishingHook)(Object)this;
      if (var3.level().isClientSide() && !this.soundify$playedEntityHook && DATA_HOOKED_ENTITY.equals(var1)) {
         LocalPlayer var4 = Minecraft.getInstance().player;
         if (var4 != null && var3.getOwner() == var4 && var3.getEntityData().get(DATA_HOOKED_ENTITY) > 0) {
            this.soundify$playedEntityHook = true;
            SoundPlayback.playOnPlayerConfigured(var4, "fishing_hook_entity", 1.0F);
         }
      }
   }
}
