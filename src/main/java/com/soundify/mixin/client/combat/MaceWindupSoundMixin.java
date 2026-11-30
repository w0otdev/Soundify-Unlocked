package com.soundify.mixin.client.combat;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public class MaceWindupSoundMixin {
   @Unique
   private boolean soundify$wasAboveWindupDistance;
   @Unique
   private BlockPos soundify$cachedGroundFeet;
   @Unique
   private Level soundify$cachedGroundLevel;
   @Unique
   private int soundify$cachedGroundDistance;
   @Unique
   private static final SoundPitch soundify$maceWindupPitch = new SoundPitch("mace_windup");
   @Unique
   private static final int soundify$WINDUP_GROUND_DISTANCE = 15;
   @Unique
   private boolean soundify$playedMaceWindup = false;
   @Unique
   private long soundify$cachedGroundTick;
   @Unique
   private static final float soundify$SMASH_FALL_DISTANCE = 1.5F;

   @Unique
   private boolean soundify$isAxeOrSpear(Item var1) {
      String var2 = BuiltInRegistries.ITEM.getKey(var1).getPath();
      return var2.endsWith("_axe") || var2.equals("axe") || var2.endsWith("_spear") || var2.equals("spear");
   }

   public MaceWindupSoundMixin() {
      this.soundify$wasAboveWindupDistance = false;
      this.soundify$cachedGroundTick = Long.MIN_VALUE;
      this.soundify$cachedGroundDistance = -1;
   }

   @Unique
   private int soundify$groundDistanceBelow(LocalPlayer var1) {
      BlockPos var2 = var1.blockPosition();
      long var3 = var1.level().getGameTime();
      if (var1.level() == this.soundify$cachedGroundLevel && var2.equals(this.soundify$cachedGroundFeet) && var3 - this.soundify$cachedGroundTick <= 2L) {
         return this.soundify$cachedGroundDistance;
      }

      for (int var5 = 1; var5 <= 15; var5++) {
         BlockPos var6 = var2.below(var5);
         if (!var1.level().getBlockState(var6).getCollisionShape(var1.level(), var6).isEmpty()) {
            this.soundify$cachedGroundFeet = var2;
            this.soundify$cachedGroundLevel = var1.level();
            this.soundify$cachedGroundTick = var3;
            this.soundify$cachedGroundDistance = var5;
            return var5;
         }
      }

      this.soundify$cachedGroundFeet = var2;
      this.soundify$cachedGroundLevel = var1.level();
      this.soundify$cachedGroundTick = var3;
      this.soundify$cachedGroundDistance = -1;
      return -1;
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void onTick(CallbackInfo var1) {
      LocalPlayer var2 = (LocalPlayer)(Object)this;
      boolean var3 = var2.getMainHandItem().is(Items.MACE);
      boolean var4 = this.soundify$isAxeOrSpear(var2.getMainHandItem().getItem());
      boolean var5 = var3 || var4 && this.soundify$hasMaceInHotbar(var2);
      boolean var6 = var5 && !var2.onGround() && !var2.isInWater() && !var2.isInLava() && !var2.isFallFlying();
      double var7 = var2.getDeltaMovement().y;
      boolean var9 = var6 && var7 < 0.0;
      if (var6 && this.soundify$playedMaceWindup && var7 > 0.08) {
         this.soundify$playedMaceWindup = false;
         this.soundify$wasAboveWindupDistance = false;
      }

      if (!var9) {
         if (!var5 || var2.onGround() || var2.fallDistance <= 0.0) {
            this.soundify$playedMaceWindup = false;
            this.soundify$wasAboveWindupDistance = false;
         }
      } else {
         int var10 = this.soundify$groundDistanceBelow(var2);
         if (var9 && var10 == -1) {
            this.soundify$wasAboveWindupDistance = true;
         }

         boolean var11 = this.soundify$wasAboveWindupDistance && var2.fallDistance > 1.5 && var10 > 0;
         if (var11) {
            if (!this.soundify$playedMaceWindup) {
               float var12 = soundify$maceWindupPitch.next(var2.level().getRandom());
               SoundPlayback.playOnPlayerConfigured(var2, SoundTriggers.get("mace_windup"), 0.8F, var12);
               this.soundify$playedMaceWindup = true;
            }
         } else {
            if (!var5 || var2.onGround() || var2.fallDistance <= 0.0) {
               this.soundify$playedMaceWindup = false;
               this.soundify$wasAboveWindupDistance = false;
            }
         }
      }
   }

   @Unique
   private boolean soundify$hasMaceInHotbar(LocalPlayer var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         if (var1.getInventory().getItem(var2).is(Items.MACE)) {
            return true;
         }
      }

      return false;
   }
}
