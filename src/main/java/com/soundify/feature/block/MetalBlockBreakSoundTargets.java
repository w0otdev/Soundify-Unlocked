package com.soundify.feature.block;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class MetalBlockBreakSoundTargets {
   private static final Set<Block> TARGET_BLOCKS = createTargetBlocks();

   private MetalBlockBreakSoundTargets() {
   }

   private static Set<Block> createTargetBlocks() {
      HashSet var0 = new HashSet<>(
         Set.of(
            Blocks.COAL_BLOCK,
            Blocks.IRON_BLOCK,
            Blocks.GOLD_BLOCK,
            Blocks.REDSTONE_BLOCK,
            Blocks.LAPIS_BLOCK,
            Blocks.EMERALD_BLOCK,
            Blocks.DIAMOND_BLOCK,
            Blocks.ANCIENT_DEBRIS,
            Blocks.COAL_ORE,
            Blocks.DEEPSLATE_COAL_ORE,
            Blocks.IRON_ORE,
            Blocks.DEEPSLATE_IRON_ORE,
            Blocks.GOLD_ORE,
            Blocks.DEEPSLATE_GOLD_ORE,
            Blocks.REDSTONE_ORE,
            Blocks.DEEPSLATE_REDSTONE_ORE,
            Blocks.COPPER_ORE,
            Blocks.DEEPSLATE_COPPER_ORE,
            Blocks.LAPIS_ORE,
            Blocks.DEEPSLATE_LAPIS_ORE,
            Blocks.EMERALD_ORE,
            Blocks.DEEPSLATE_EMERALD_ORE,
            Blocks.DIAMOND_ORE,
            Blocks.DEEPSLATE_DIAMOND_ORE,
            Blocks.NETHER_GOLD_ORE,
            Blocks.NETHER_QUARTZ_ORE,
            Blocks.RAW_COPPER_BLOCK
         )
      );
      var0.addAll(Blocks.COPPER_BLOCK.asList());
      return Collections.unmodifiableSet(var0);
   }

   public static boolean isTargetBlock(BlockState var0) {
      return var0 != null && !var0.isAir() ? TARGET_BLOCKS.contains(var0.getBlock()) : false;
   }
}
