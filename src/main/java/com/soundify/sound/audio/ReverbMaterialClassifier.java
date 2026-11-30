package com.soundify.sound.audio;

import com.soundify.config.ReverbSettings;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;

final class ReverbMaterialClassifier {
   static ReverbSettings.MaterialGroup classify(BlockState var0) {
      SoundType var1 = var0.getSoundType();
      if (var0.is(BlockTags.WOOL) || var0.is(BlockTags.LEAVES) || var1 == SoundType.WOOL) {
         return ReverbSettings.MaterialGroup.SOFT;
      } else if (var0.is(BlockTags.LOGS) || var0.is(BlockTags.PLANKS) || var1 == SoundType.WOOD) {
         return ReverbSettings.MaterialGroup.WOOD;
      } else if (var1 == SoundType.METAL || var1 == SoundType.ANVIL || var1 == SoundType.CHAIN) {
         return ReverbSettings.MaterialGroup.METAL;
      } else if (var1 == SoundType.GLASS) {
         return ReverbSettings.MaterialGroup.GLASS;
      } else if (var1 == SoundType.SAND || var1 == SoundType.GRAVEL || var1 == SoundType.GRASS || var1 == SoundType.MUD || var1 == SoundType.SNOW) {
         return ReverbSettings.MaterialGroup.EARTH;
      } else {
         return var1 != SoundType.STONE
               && var1 != SoundType.DEEPSLATE
               && var1 != SoundType.NETHER_BRICKS
               && var1 != SoundType.TUFF
               && var1 != SoundType.CALCITE
            ? ReverbSettings.MaterialGroup.OTHER
            : ReverbSettings.MaterialGroup.STONE;
      }
   }

   private ReverbMaterialClassifier() {
   }
}
