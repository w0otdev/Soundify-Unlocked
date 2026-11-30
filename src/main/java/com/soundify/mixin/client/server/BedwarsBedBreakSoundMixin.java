package com.soundify.mixin.client.server;

import com.soundify.feature.bedwars.BedwarsSoundConditions;
import com.soundify.sound.SoundPlayback;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(ClientLevel.class)
public class BedwarsBedBreakSoundMixin {
   @Inject(method = "sendBlockUpdated", at = @At("HEAD"))
   private void soundify$playBedDigOnBedBreak(BlockPos var1, BlockState var2, BlockState var3, int var4, CallbackInfo var5) {
      if (var2.getBlock() instanceof BedBlock && !(var3.getBlock() instanceof BedBlock)) {
         ClientLevel var6 = (ClientLevel)(Object)this;
         Minecraft var7 = Minecraft.getInstance();
         LocalPlayer var8 = var7.player;
         if (BedwarsSoundConditions.canPlayBedwarsSounds(var8, var6)) {
            HitResult var9 = var7.hitResult;
            if (var9 != null && var9.getType() == Type.BLOCK) {
               if (((BlockHitResult)var9).getBlockPos().equals(var1)) {
                  SoundPlayback.playLocalConfigured(var6, var8.getX(), var8.getY(), var8.getZ(), "bed_dig", SoundSource.BLOCKS, 1.0F, false);
               }
            }
         }
      }
   }
}
