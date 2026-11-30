package com.soundify.feature.block;

import com.soundify.sound.trigger.SoundTriggers;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;

public final class BlockSoundTypes {
   private static final SoundType OAK_LOG = log("oak_log");
   private static final SoundType BAMBOO_BUTTON = withChiseledBookshelfBreak(SoundType.BAMBOO_WOOD);
   private static final SoundType CLAY = soundType(
      SoundEvents.GRAVEL_BREAK, SoundTriggers.get("clay_step"), SoundEvents.GRAVEL_PLACE, SoundEvents.GRAVEL_HIT, SoundEvents.GRAVEL_FALL
   );
   private static final SoundType NETHER_WOOD_BUTTON = withChiseledBookshelfBreak(SoundType.NETHER_WOOD);
   private static final SoundType MUDDY_MANGROVE_ROOTS = withStep(SoundType.MUDDY_MANGROVE_ROOTS, "mud_step");
   private static final SoundType HAY_BLOCK = soundType("hay_block_break", "hay_block_step", "hay_block_place", "hay_block_break", SoundEvents.GRASS_FALL);
   private static final Map<Block, SoundType> SOUND_TYPES = createSoundTypes();
   private static final SoundType AZALEA_LEAVES = withStep(SoundType.AZALEA_LEAVES, "leaves_through");
   private static final SoundType CONCRETE = withStep(SoundType.STONE, "concrete_walk");
   private static final SoundType MOSS = withStep(SoundType.MOSS, "moss_step");
   private static final SoundType MOSS_CARPET = withStep(SoundType.MOSS_CARPET, "moss_step");
   private static final SoundType ACACIA_LOG = soundType("acacia_log_break", "acacia_log_step", "acacia_log_break", "acacia_log_dig", SoundEvents.WOOD_FALL);
   private static final SoundType CHEST = soundType(
      SoundEvents.WOOD_BREAK, SoundTriggers.get("chest_step"), SoundTriggers.get("chest_place"), SoundEvents.WOOD_HIT, SoundEvents.WOOD_FALL
   );
   private static final SoundType ICE = soundType("ice_break", "ice_step", "ice_place", "ice_break", SoundEvents.GLASS_FALL);
   private static final SoundType SPRUCE_LOG = log("spruce_log");
   private static final SoundType WOOD_BUTTON = withChiseledBookshelfBreak(SoundType.WOOD);
   private static final SoundType BOOKSHELF = soundType(
      SoundEvents.CHISELED_BOOKSHELF_BREAK,
      SoundTriggers.get("bookshelf_step"),
      SoundTriggers.get("bookshelf_place"),
      SoundEvents.WOOD_HIT,
      SoundEvents.WOOD_FALL
   );
   private static final SoundType LADDER = withChiseledBookshelfBreak(SoundType.LADDER);
   private static final SoundType PACKED_ICE = soundType("packed_ice_break", "packed_ice_step", "packed_ice_place", "packed_ice_break", SoundEvents.GLASS_FALL);
   private static final SoundType LEAVES = withStep(SoundType.GRASS, "leaves_through");
   private static final SoundType MUD = withStep(SoundType.MUD, "mud_step");
   private static final SoundType CHISELED_BOOKSHELF = soundType(
      SoundEvents.CHISELED_BOOKSHELF_BREAK,
      SoundTriggers.get("bookshelf_step"),
      SoundTriggers.get("bookshelf_place"),
      SoundEvents.CHISELED_BOOKSHELF_HIT,
      SoundEvents.CHISELED_BOOKSHELF_FALL
   );
   private static final SoundType TORCH = withChiseledBookshelfBreak(SoundType.WOOD);
   private static final SoundType TRIPWIRE_HOOK = withChiseledBookshelfBreak(SoundType.WOOD);
   private static final SoundType CHERRY_LEAVES = withStep(SoundType.CHERRY_LEAVES, "leaves_through");

   private static SoundType withStep(SoundType var0, String var1) {
      SoundEvent var2 = SoundTriggers.get(var1);
      return new SoundType(var0.getVolume(), var0.getPitch(), var0.getBreakSound(), var2, var0.getPlaceSound(), var0.getHitSound(), var0.getFallSound());
   }

   public static SoundType forState(BlockState var0) {
      return SOUND_TYPES.get(var0.getBlock());
   }

   private static SoundType soundType(SoundEvent var0, SoundEvent var1, SoundEvent var2, SoundEvent var3, SoundEvent var4) {
      return new SoundType(1.0F, 1.0F, var0, var1, var2, var3, var4);
   }

   public static SoundEvent stepSound(SoundEvent var0, boolean var1) {
      return var1 && var0.location().equals(CONCRETE.getStepSound().location()) ? SoundTriggers.get("concrete_run") : var0;
   }

   private static SoundType soundType(String var0, String var1, String var2, String var3, SoundEvent var4) {
      return soundType(SoundTriggers.get(var0), SoundTriggers.get(var1), SoundTriggers.get(var2), SoundTriggers.get(var3), var4);
   }

   private static Map<Block, SoundType> createSoundTypes() {
      IdentityHashMap var0 = new IdentityHashMap();
      register(var0, OAK_LOG, Blocks.OAK_LOG, Blocks.STRIPPED_OAK_LOG, Blocks.OAK_WOOD, Blocks.STRIPPED_OAK_WOOD);
      register(var0, SPRUCE_LOG, Blocks.SPRUCE_LOG, Blocks.STRIPPED_SPRUCE_LOG, Blocks.SPRUCE_WOOD, Blocks.STRIPPED_SPRUCE_WOOD);
      register(var0, ACACIA_LOG, Blocks.ACACIA_LOG, Blocks.STRIPPED_ACACIA_LOG, Blocks.ACACIA_WOOD, Blocks.STRIPPED_ACACIA_WOOD);
      register(
         var0,
         SPRUCE_LOG,
         Blocks.BIRCH_LOG,
         Blocks.STRIPPED_BIRCH_LOG,
         Blocks.BIRCH_WOOD,
         Blocks.STRIPPED_BIRCH_WOOD,
         Blocks.JUNGLE_LOG,
         Blocks.STRIPPED_JUNGLE_LOG,
         Blocks.JUNGLE_WOOD,
         Blocks.STRIPPED_JUNGLE_WOOD,
         Blocks.DARK_OAK_LOG,
         Blocks.STRIPPED_DARK_OAK_LOG,
         Blocks.DARK_OAK_WOOD,
         Blocks.STRIPPED_DARK_OAK_WOOD,
         Blocks.PALE_OAK_LOG,
         Blocks.STRIPPED_PALE_OAK_LOG,
         Blocks.PALE_OAK_WOOD,
         Blocks.STRIPPED_PALE_OAK_WOOD,
         Blocks.MANGROVE_LOG,
         Blocks.STRIPPED_MANGROVE_LOG,
         Blocks.MANGROVE_WOOD,
         Blocks.STRIPPED_MANGROVE_WOOD
      );
      register(var0, BOOKSHELF, Blocks.BOOKSHELF);
      register(var0, CHISELED_BOOKSHELF, Blocks.CHISELED_BOOKSHELF);
      register(var0, CHEST, Blocks.CHEST, Blocks.TRAPPED_CHEST);
      register(var0, CLAY, Blocks.CLAY);
      register(
         var0,
         TORCH,
         Blocks.TORCH,
         Blocks.WALL_TORCH,
         Blocks.REDSTONE_TORCH,
         Blocks.REDSTONE_WALL_TORCH,
         Blocks.SOUL_TORCH,
         Blocks.SOUL_WALL_TORCH,
         Blocks.COPPER_TORCH,
         Blocks.COPPER_WALL_TORCH
      );
      register(var0, LADDER, Blocks.LADDER);
      register(
         var0,
         WOOD_BUTTON,
         Blocks.OAK_BUTTON,
         Blocks.SPRUCE_BUTTON,
         Blocks.BIRCH_BUTTON,
         Blocks.JUNGLE_BUTTON,
         Blocks.ACACIA_BUTTON,
         Blocks.CHERRY_BUTTON,
         Blocks.DARK_OAK_BUTTON,
         Blocks.PALE_OAK_BUTTON,
         Blocks.MANGROVE_BUTTON
      );
      register(var0, BAMBOO_BUTTON, Blocks.BAMBOO_BUTTON);
      register(var0, NETHER_WOOD_BUTTON, Blocks.CRIMSON_BUTTON, Blocks.WARPED_BUTTON);
      register(var0, TRIPWIRE_HOOK, Blocks.TRIPWIRE_HOOK);
      register(var0, HAY_BLOCK, Blocks.HAY_BLOCK);
      register(var0, ICE, Blocks.ICE, Blocks.FROSTED_ICE);
      register(var0, PACKED_ICE, Blocks.PACKED_ICE, Blocks.BLUE_ICE);
      register(var0, MUD, Blocks.MUD);
      register(var0, MUDDY_MANGROVE_ROOTS, Blocks.MUDDY_MANGROVE_ROOTS);
      register(var0, CONCRETE, Blocks.CONCRETE.asList().toArray(Block[]::new));
      register(var0, MOSS, Blocks.MOSS_BLOCK, Blocks.PALE_MOSS_BLOCK);
      register(var0, MOSS_CARPET, Blocks.MOSS_CARPET, Blocks.PALE_MOSS_CARPET);
      register(
         var0,
         LEAVES,
         Blocks.OAK_LEAVES,
         Blocks.SPRUCE_LEAVES,
         Blocks.BIRCH_LEAVES,
         Blocks.JUNGLE_LEAVES,
         Blocks.ACACIA_LEAVES,
         Blocks.DARK_OAK_LEAVES,
         Blocks.PALE_OAK_LEAVES,
         Blocks.MANGROVE_LEAVES
      );
      register(var0, CHERRY_LEAVES, Blocks.CHERRY_LEAVES);
      register(var0, AZALEA_LEAVES, Blocks.AZALEA_LEAVES, Blocks.FLOWERING_AZALEA_LEAVES);
      return Collections.unmodifiableMap(var0);
   }

   public static void initialize() {
   }

   private static void register(Map<Block, SoundType> var0, SoundType var1, Iterable<Block> var2) {
      for (Block var4 : var2) {
         var0.put(var4, var1);
      }
   }

   private static SoundType withChiseledBookshelfBreak(SoundType var0) {
      return new SoundType(
         var0.getVolume(),
         var0.getPitch(),
         SoundEvents.CHISELED_BOOKSHELF_BREAK,
         var0.getStepSound(),
         var0.getPlaceSound(),
         var0.getHitSound(),
         var0.getFallSound()
      );
   }

   private static void register(Map<Block, SoundType> var0, SoundType var1, Block... var2) {
      for (Block var6 : var2) {
         var0.put(var6, var1);
      }
   }

   private static SoundType log(String var0) {
      return soundType(var0 + "_break", var0 + "_step", var0 + "_break", var0 + "_break", SoundEvents.WOOD_FALL);
   }

   private BlockSoundTypes() {
   }

   private static SoundType soundType(String var0, String var1, String var2, String var3, String var4) {
      return soundType(SoundTriggers.get(var0), SoundTriggers.get(var1), SoundTriggers.get(var2), SoundTriggers.get(var3), SoundTriggers.get(var4));
   }

   public static SoundEvent customFallSound(BlockState var0) {
      if (var0.is(BlockTags.LEAVES)) {
         return SoundTriggers.get("leaves_fall");
      }

      SoundType var1 = forState(var0);
      if (var1 == null) {
         var1 = var0.getSoundType();
      }

      SoundEvent var2 = var1.getFallSound();
      if (var2 == SoundEvents.WOOD_FALL) {
         return SoundTriggers.get("wood_fall");
      } else if (var2 == SoundEvents.STONE_FALL) {
         return SoundTriggers.get("stone_fall");
      } else if (var2 == SoundEvents.SAND_FALL) {
         return SoundTriggers.get("sand_fall");
      } else {
         return var2 == SoundEvents.GRASS_FALL ? SoundTriggers.get("dirt_fall") : null;
      }
   }
}
