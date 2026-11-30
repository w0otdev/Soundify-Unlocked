package com.soundify.sound.audio;

import com.soundify.client.performance.SoundifyPerformanceMetrics;
import com.soundify.config.ReverbSettings;
import com.soundify.config.SoundifyConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class WideSpaceReverbEnvironment {
   private static long budgetTick = Long.MIN_VALUE;
   private static final double MAX_DISTANCE_SQUARED = 9216.0;
   private static long lastTraceTick = Long.MIN_VALUE;
   private static Vec3 lastTracePos = null;
   private static ClientLevel cachedLevel;
   private static ReverbAcoustics.Environment environment = ReverbAcoustics.Environment.OPEN;
   private static final Map<Long, WideSpaceReverbEnvironment.SourceProbe> SOURCE_CACHE = new LinkedHashMap<>();
   private static int checksRemaining;
   private static int maxChecksPerTick = 1;

   private WideSpaceReverbEnvironment() {
   }

   public static void reset() {
      cachedLevel = null;
      lastTraceTick = Long.MIN_VALUE;
      lastTracePos = null;
      budgetTick = Long.MIN_VALUE;
      checksRemaining = 0;
      environment = ReverbAcoustics.Environment.OPEN;
      SOURCE_CACHE.clear();
   }

   public static float prepare() {
      return ReverbAcoustics.create(SoundifyConfig.get().reverb(), prepareEnvironment(), 0.0F).amount();
   }

   private static ReverbAcoustics.Environment trace(ClientLevel var0, Vec3 var1, ReverbSettings var2) {
      int var3 = var2.quality().rays;
      int var4 = 0;
      int var5 = 0;
      float var6 = 0.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;

      for (int var9 = 0; var9 < var3; var9++) {
         double var10 = 1.0 - 2.0 * (var9 + 0.5) / var3;
         double var12 = Math.sqrt(1.0 - var10 * var10);
         double var14 = var9 * 2.399963229728653;
         Vec3 var16 = new Vec3(Math.cos(var14) * var12, var10, Math.sin(var14) * var12);
         BlockHitResult var17 = rayCast(var0, var1, var1.add(var16.scale(var2.quality().distance)));
         if (var17.getType() == Type.BLOCK) {
            var4++;
            if (var17.getDirection() != Direction.UP) {
               var5++;
            }

            var6 += (float)var1.distanceTo(var17.getLocation());
            BlockState var18 = var0.getBlockState(var17.getBlockPos());
            ReverbSettings.Material var19 = var2.material(ReverbMaterialClassifier.classify(var18));
            var7 += var19.reflection * (var18.isCollisionShapeFullBlock(var0, var17.getBlockPos()) ? 1.0F : 0.7F);
            var8 += var19.absorption;
         }
      }

      return ReverbAcoustics.Environment.measured(var3, var4, var5, var6, var7, var8);
   }

   private static long coarseKey(Vec3 var0) {
      int var1 = (int)Math.floor(var0.x / 2.0);
      int var2 = (int)Math.floor(var0.y / 2.0);
      int var3 = (int)Math.floor(var0.z / 2.0);
      return (var1 & 2097151L) << 42 | (var2 & 1048575L) << 22 | var3 & 4194303L;
   }

   public static float amount(SoundInstance var0, float var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.level != null && var2.player != null && var0 != null && !var0.isRelative()) {
         Vec3 var3 = new Vec3(var0.getX(), var0.getY(), var0.getZ());
         Vec3 var4 = var2.gameRenderer.mainCamera().position();
         double var5 = var4.distanceToSqr(var3);
         if (var5 > 9216.0) {
            return 0.0F;
         }

         if (!(var5 < 4.0) && !(var5 > 1024.0) && !(var1 <= 0.0F)) {
            long var7 = coarseKey(var3);
            long var9 = var2.level.getGameTime();
            WideSpaceReverbEnvironment.SourceProbe var11 = SOURCE_CACHE.get(var7);
            if (var11 != null && var9 >= var11.tick && var9 - var11.tick < 30L && var11.listener.distanceToSqr(var4) < 9.0) {
               return var1 * var11.gain;
            }

            if (checksRemaining <= 0) {
               return var1 * (var11 == null ? 1.0F : var11.gain);
            }

            checksRemaining--;
            BlockHitResult var12 = rayCast(var2.level, var4, var3);
            float var13 = 1.0F;
            if (var12.getType() == Type.BLOCK && var12.getLocation().distanceToSqr(var3) > 2.0) {
               BlockState var14 = var2.level.getBlockState(var12.getBlockPos());
               ReverbSettings.Material var15 = SoundifyConfig.get().reverb().material(ReverbMaterialClassifier.classify(var14));
               var13 = 1.0F - SoundifyConfig.get().reverb().materialInfluence() * (0.15F + var15.absorption * 0.4F);
            }

            if (SOURCE_CACHE.size() >= 256) {
               SOURCE_CACHE.remove(SOURCE_CACHE.keySet().iterator().next());
            }

            SOURCE_CACHE.put(var7, new WideSpaceReverbEnvironment.SourceProbe(var9, var4, var13));
            return var1 * var13;
         } else {
            return var1;
         }
      } else {
         return 0.0F;
      }
   }

   private static BlockHitResult rayCast(ClientLevel var0, Vec3 var1, Vec3 var2) {
      return BlockGetter.traverseBlocks(var1, var2, var0, (var3, var4) -> {
         if (!var0.hasChunkAt(var4)) {
            return BlockHitResult.miss(var2, Direction.UP, var4.immutable());
         }

         BlockState var5 = var0.getBlockState(var4);
         VoxelShape var6 = Block.COLLIDER.get(var5, var0, var4, CollisionContext.empty());
         return var0.clipWithInteractionOverride(var1, var2, var4, var6, var5);
      }, var1x -> BlockHitResult.miss(var2, Direction.UP, BlockPos.containing(var2)));
   }

   public static float amount(SoundInstance var0) {
      return amount(var0, prepare());
   }

   public static ReverbAcoustics.Environment prepareEnvironment() {
      Minecraft var0 = Minecraft.getInstance();
      if (var0.player != null && var0.level != null) {
         ClientLevel var1 = var0.level;
         if (var1 != cachedLevel) {
            reset();
            cachedLevel = var1;
         }

         long var2 = var1.getGameTime();
         ReverbSettings var4 = SoundifyConfig.get().reverb();
         if (var2 != budgetTick) {
            budgetTick = var2;
            checksRemaining = Math.min(var4.quality().sourceChecks, maxChecksPerTick);
         }

         Vec3 var5 = var0.gameRenderer.mainCamera().position();
         long var6 = Math.max(var4.quality().intervalTicks, 20L);
         if (lastTraceTick != Long.MIN_VALUE
            && var2 >= lastTraceTick
            && var2 - lastTraceTick < var6
            && lastTracePos != null
            && var5.distanceToSqr(lastTracePos) < 6.25) {
            return environment;
         }

         lastTraceTick = var2;
         lastTracePos = var5;
         long var8 = SoundifyPerformanceMetrics.startTimer();

         try {
            environment = trace(var1, var5, var4);
         } finally {
            SoundifyPerformanceMetrics.recordReverbTrace(var8);
         }

         return environment;
      } else {
         reset();
         return environment;
      }
   }

   private record SourceProbe(long tick, Vec3 listener, float gain) {
   }
}
