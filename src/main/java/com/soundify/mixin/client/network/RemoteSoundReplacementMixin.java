package com.soundify.mixin.client.network;

import com.soundify.config.SoundifyConfig;
import com.soundify.feature.item.arrow.ArrowPlayerHitSoundTracker;
import com.soundify.feature.item.arrow.LocalArrowEntityImpactTracker;
import com.soundify.feature.item.arrow.LocalArrowSoundPacketTracker;
import com.soundify.feature.item.crossbow.CrossbowReadySoundTracker;
import com.soundify.feature.item.crossbow.FireworkCrossbowSoundTracker;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class RemoteSoundReplacementMixin {
   @Unique
   private static final float soundify$blockSoundMaxDistance = 16.0F;
   @Unique
   private static final String ENDER_CHEST_OPEN_SOUND_ID = "minecraft:block.ender_chest.open";

   @Unique
   private boolean soundify$handleBlockDestroyLevelEvent(ClientLevel var1, BlockPos var2, int var3) {
      Minecraft var4 = Minecraft.getInstance();
      if (var4.player == null) {
         return false;
      }

      BlockState var5 = Block.stateById(var3);
      if (var5.isAir()) {
         return false;
      }

      SoundType var6 = var5.getSoundType();
      SoundEvent var7 = var6.getBreakSound();
      String var8 = var7.location().toString();
      SoundEvent var9 = this.getReplacementBlockPlaceSound(var8);
      if (var9 == null) {
         return false;
      }

      var1.addDestroyBlockEffect(var2, var5);
      float var10 = (var6.getVolume() + 1.0F) / 2.0F;
      float var11 = var6.getPitch() * 0.8F;
      this.soundify$playReplacementBlockSound(
         var4, "LevelEvent", var8, var9, var2.getX() + 0.5, var2.getY() + 0.5, var2.getZ() + 0.5, SoundSource.BLOCKS, var10, var11
      );
      return true;
   }

   @Unique
   private SoundEvent getReplacementBlockPlaceSound(String var1) {
      switch (var1) {
         case "minecraft:block.wool.break":
         case "minecraft:block.wool.place":
            return SoundType.WOOL.getPlaceSound();
         case "minecraft:block.glass.break":
         case "minecraft:block.glass.place":
            return SoundType.GLASS.getPlaceSound();
         case "minecraft:block.grass.break":
         case "minecraft:block.grass.place":
            return SoundType.GRASS.getPlaceSound();
         case "minecraft:block.gravel.break":
         case "minecraft:block.gravel.place":
            return SoundType.GRAVEL.getPlaceSound();
         case "minecraft:block.ladder.break":
         case "minecraft:block.ladder.place":
            return SoundType.LADDER.getPlaceSound();
         case "minecraft:block.sand.break":
         case "minecraft:block.sand.place":
            return SoundType.SAND.getPlaceSound();
         case "minecraft:block.snow.break":
         case "minecraft:block.snow.place":
            return SoundType.SNOW.getPlaceSound();
         case "minecraft:block.stone.break":
         case "minecraft:block.stone.place":
            return SoundType.STONE.getPlaceSound();
         case "minecraft:block.vine.break":
         case "minecraft:block.vine.place":
            return SoundType.VINE.getPlaceSound();
         case "minecraft:block.wood.break":
         case "minecraft:block.wood.place":
            return SoundType.WOOD.getPlaceSound();
         default:
            return null;
      }
   }

   @Unique
   private boolean soundify$isArrowHitSound(SoundEvent var1) {
      return var1 == SoundEvents.ARROW_HIT || var1 == SoundEvents.CROSSBOW_HIT;
   }

   @Inject(
      method = "handleGameEvent",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void soundify$replaceProjectileHitPlayerSound(ClientboundGameEventPacket var1, CallbackInfo var2) {
      if (var1.getEvent() == ClientboundGameEventPacket.PLAY_ARROW_HIT_SOUND) {
         var2.cancel();
         Minecraft var3 = Minecraft.getInstance();
         this.soundify$playProjectileHitPlayerSound(var3);
      }
   }

   @Unique
   private void soundify$playReplacementBlockSound(
      Minecraft var1, String var2, String var3, SoundEvent var4, double var5, double var7, double var9, SoundSource var11, float var12, float var13
   ) {
      if (var1.level != null && var1.player != null && var4 != null) {
         double var14 = var1.player.distanceToSqr(var5, var7, var9);
         double var16 = 256.0;
         if (!(var14 >= var16)) {
            double var18 = Math.sqrt(var14);
            float var20 = var12 * (1.0F - (float)(var18 / 16.0));
            SoundPlayback.playLocalConfigured(var1.level, var5, var7, var9, var4, var11, var20, SoundPlayback.applyConfiguredPitch(var4, var13), false);
         }
      }
   }

   @Inject(
      method = "handleSoundEvent",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void onPlaySound(ClientboundSoundPacket var1, CallbackInfo var2) {
      Holder var3 = var1.getSound();
      if (var3 != null && var3.value() != null) {
         SoundEvent var4 = (SoundEvent)var3.value();
         String var5 = var4.location().toString();
         if (var4.location().equals(SoundEvents.TRIDENT_THUNDER.value().location())) {
            Minecraft var20 = Minecraft.getInstance();
            ClientLevel var27 = var20.level;
            Runnable var33 = () -> {
               if (var27 != null && var20.level == var27) {
                  SoundPlayback.playLocalConfigured(
                     var27,
                     var1.getX(),
                     var1.getY(),
                     var1.getZ(),
                     SoundTriggers.get("trident_thunder_extra"),
                     var1.getSource(),
                     var1.getVolume(),
                     SoundPlayback.applyConfiguredPitch("trident_thunder_extra", var1.getPitch()),
                     false
                  );
               }
            };
            if (var20.isSameThread()) {
               var33.run();
            } else {
               var20.execute(var33);
            }
         } else {
            String var6 = switch (var5) {
               case "minecraft:block.wood.fall" -> "wood_fall";
               case "minecraft:block.stone.fall" -> "stone_fall";
               case "minecraft:block.sand.fall" -> "sand_fall";
               case "minecraft:block.grass.fall" -> "dirt_fall";
               default -> null;
            };
            if (var6 != null) {
               var2.cancel();
               Minecraft var26 = Minecraft.getInstance();
               ClientLevel var32 = var26.level;
               var26.execute(
                  () -> {
                     if (var32 != null && var26.level == var32) {
                        BlockPos var4x = BlockPos.containing(var1.getX(), var1.getY() - 0.2, var1.getZ());
                        String var5x = var32.getBlockState(var4x).is(BlockTags.LEAVES) ? "leaves_fall" : var6;
                        SoundPlayback.playLocalConfigured(
                           var32,
                           var1.getX(),
                           var1.getY(),
                           var1.getZ(),
                           SoundTriggers.get(var5x),
                           var1.getSource(),
                           var1.getVolume(),
                           SoundPlayback.applyConfiguredPitch(var5x, var1.getPitch()),
                           false
                        );
                     }
                  }
               );
            } else {
               if (this.soundify$isArrowHitSound(var4)) {
                  boolean var21 = LocalArrowSoundPacketTracker.consumeIfRecent(var4, var1.getX(), var1.getY(), var1.getZ());
                  LocalArrowEntityImpactTracker.Impact var28 = LocalArrowEntityImpactTracker.consume(var4, var1.getX(), var1.getY(), var1.getZ());
                  Minecraft var9 = Minecraft.getInstance();
                  if (var21) {
                     var2.cancel();
                     return;
                  }

                  if (var28 != null) {
                     var2.cancel();
                     if (!var28.player()) {
                        String var37 = var28.onFire() ? "flame_hit" : "arrow_hit";
                        double var38 = var1.getX();
                        double var41 = var1.getY();
                        double var47 = var1.getZ();
                        SoundSource var50 = var1.getSource();
                        float var18 = var1.getVolume();
                        Runnable var19 = () -> {
                           if (var9.level != null) {
                              float var10x = SoundifyConfig.get().sampleCodePitch(var37, var9.level.getRandom());
                              SoundPlayback.playLocalConfigured(var9.level, var38, var41, var47, SoundTriggers.get(var37), var50, var18, var10x, false);
                           }
                        };
                        if (var9.isSameThread()) {
                           var19.run();
                        } else {
                           var9.execute(var19);
                        }
                     }

                     return;
                  }
               }

               if ("minecraft:block.ender_chest.open".equals(var5)) {
                  var2.cancel();
                  double var25 = var1.getX();
                  double var34 = var1.getY();
                  double var11 = var1.getZ();
                  SoundSource var13 = var1.getSource();
                  float var44 = var1.getVolume();
                  float var46 = var1.getPitch();
                  Minecraft var49 = Minecraft.getInstance();
                  var49.execute(
                     () -> {
                        if (var49.level != null) {
                           SoundPlayback.playLocalConfigured(
                              var49.level,
                              var25,
                              var34,
                              var11,
                              SoundTriggers.get("ender_chest_open"),
                              var13,
                              var44,
                              SoundPlayback.applyConfiguredPitch("ender_chest_open", var46),
                              false
                           );
                        }
                     }
                  );
               } else {
                  if (var4 == SoundEvents.CROSSBOW_LOADING_END.value()) {
                     Minecraft var22 = Minecraft.getInstance();
                     double var29 = var1.getX();
                     double var10 = var1.getY();
                     double var12 = var1.getZ();
                     CrossbowReadySoundTracker.ReadySound var14 = CrossbowReadySoundTracker.consumeReadySound(var22, var29, var10, var12);
                     if (var14 == CrossbowReadySoundTracker.ReadySound.FIREWORK) {
                        var22.execute(() -> {
                           if (var22.player != null) {
                              SoundPlayback.playOnPlayerConfigured(var22.player, "firework_ready", 0.8F);
                           }
                        });
                     } else if (var14 == CrossbowReadySoundTracker.ReadySound.PIERCING) {
                        var22.execute(() -> {
                           if (var22.player != null) {
                              SoundPlayback.playOnPlayerConfigured(var22.player, "crossbow_piercing_ready", 0.8F);
                           }
                        });
                     }
                  }

                  if (this.soundify$isFireworkBlastSound(var4)) {
                     Minecraft var23 = Minecraft.getInstance();
                     double var30 = var1.getX();
                     double var35 = var1.getY();
                     double var39 = var1.getZ();
                     if (FireworkCrossbowSoundTracker.consumeFireworkBlast(var23, var30, var35, var39)) {
                        var2.cancel();
                        SoundSource var43 = var1.getSource();
                        float var45 = var1.getVolume();
                        float var48 = var1.getPitch();
                        var23.execute(
                           () -> {
                              if (var23.level != null) {
                                 SoundPlayback.playLocalConfigured(
                                    var23.level,
                                    var30,
                                    var35,
                                    var39,
                                    SoundTriggers.get("firework_impact"),
                                    var43,
                                    var45,
                                    SoundPlayback.applyConfiguredPitch("firework_impact", var48),
                                    false
                                 );
                              }
                           }
                        );
                        return;
                     }
                  }

                  SoundEvent var24 = this.getReplacementBlockPlaceSound(var5);
                  if (var24 != null) {
                     double var31 = var1.getX();
                     double var36 = var1.getY();
                     double var40 = var1.getZ();
                     var2.cancel();
                     SoundSource var42 = var1.getSource();
                     float var15 = var1.getVolume();
                     float var16 = var1.getPitch();
                     Minecraft var17 = Minecraft.getInstance();
                     var17.execute(() -> this.soundify$playReplacementBlockSound(var17, "Packet", var5, var24, var31, var36, var40, var42, var15, var16));
                  }
               }
            }
         }
      }
   }

   @Redirect(
      method = "handleLevelEvent",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;levelEvent(ILnet/minecraft/core/BlockPos;I)V")
   )
   private void soundify$replaceBlockBreakLevelEvent(ClientLevel var1, int var2, BlockPos var3, int var4) {
      if (var2 != 2014 || !this.soundify$handleBlockDestroyLevelEvent(var1, var3, var4)) {
         var1.levelEvent(var2, var3, var4);
      }
   }

   @Unique
   private void soundify$playProjectileHitPlayerSound(Minecraft var1) {
      if (var1.level != null && var1.player != null) {
         ArrowPlayerHitSoundTracker.getInstance().queueServerConfirmedHit(var1.level);
      }
   }

   @Unique
   private boolean soundify$isFireworkBlastSound(SoundEvent var1) {
      return var1 == SoundEvents.FIREWORK_ROCKET_BLAST
         || var1 == SoundEvents.FIREWORK_ROCKET_BLAST_FAR
         || var1 == SoundEvents.FIREWORK_ROCKET_LARGE_BLAST
         || var1 == SoundEvents.FIREWORK_ROCKET_LARGE_BLAST_FAR;
   }
}
