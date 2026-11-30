package com.soundify.feature.inventory;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

@Environment(EnvType.CLIENT)
public class HotbarSelectSoundHandler {
   private static final SoundPitch SELECT_PITCH = new SoundPitch(0.7F, 1.2F);
   private static final HotbarSelectSoundHandler INSTANCE = new HotbarSelectSoundHandler();
   private static final Map<Item, String> DIRECT_ITEM_SOUND_IDS = createDirectItemSoundIds();
   private static final String DEFAULT_SELECT_SOUND_ID = "default_select";
   private static final List<HotbarSelectSoundHandler.ItemSoundRule> FALLBACK_RULES = List.of(
      rule(var0 -> var0.itemId().equals("enchanted_book"), "paper_select"),
      rule(var0 -> isMapItemId(var0.itemId()), "paper_select"),
      rule(var0 -> var0.itemId().contains("_sword"), var0 -> var0.item() == Items.WOODEN_SWORD ? "wooden_tool_select" : "sword_select"),
      rule(var0 -> var0.itemId().endsWith("_spear") || var0.itemId().equals("spear"), "spear_select"),
      rule(var0 -> isPotionContainer(var0.item()), "potion_select"),
      rule(var0 -> isCopperTool(var0.itemId()), "metal_tool_select"),
      rule(var0 -> isWoodenTool(var0.item()), "wooden_tool_select"),
      rule(var0 -> isMetalTool(var0.item()), "metal_tool_select")
   );

   private static boolean isMapItemId(String var0) {
      return var0.equals("map") || var0.equals("filled_map") || var0.endsWith("_map") || var0.contains("_map_");
   }

   private static boolean isPotionContainer(Item var0) {
      return var0 == Items.POTION || var0 == Items.SPLASH_POTION || var0 == Items.LINGERING_POTION || var0 == Items.OMINOUS_BOTTLE;
   }

   private static void playRandomSelect(Player var0, SoundEvent var1) {
      if (var0 != null && var1 != null) {
         float var2 = SELECT_PITCH.next();
         SoundPlayback.playOnPlayerConfigured(var0, var1, 0.75F, SELECT_PITCH.applyForSound(var1.location().toString(), var2));
      }
   }

   public static HotbarSelectSoundHandler getInstance() {
      return INSTANCE;
   }

   private static Item[] redstoneItems() {
      return new Item[]{
         Items.DAYLIGHT_DETECTOR,
         Items.LIGHT_WEIGHTED_PRESSURE_PLATE,
         Items.HEAVY_WEIGHTED_PRESSURE_PLATE,
         Items.OAK_PRESSURE_PLATE,
         Items.SPRUCE_PRESSURE_PLATE,
         Items.BIRCH_PRESSURE_PLATE,
         Items.JUNGLE_PRESSURE_PLATE,
         Items.ACACIA_PRESSURE_PLATE,
         Items.DARK_OAK_PRESSURE_PLATE,
         Items.MANGROVE_PRESSURE_PLATE,
         Items.CHERRY_PRESSURE_PLATE,
         Items.BAMBOO_PRESSURE_PLATE,
         Items.PALE_OAK_PRESSURE_PLATE,
         Items.CRIMSON_PRESSURE_PLATE,
         Items.WARPED_PRESSURE_PLATE,
         Items.STONE_PRESSURE_PLATE,
         Items.POLISHED_BLACKSTONE_PRESSURE_PLATE,
         Items.STONE_BUTTON,
         Items.OAK_BUTTON,
         Items.SPRUCE_BUTTON,
         Items.BIRCH_BUTTON,
         Items.JUNGLE_BUTTON,
         Items.ACACIA_BUTTON,
         Items.DARK_OAK_BUTTON,
         Items.MANGROVE_BUTTON,
         Items.CHERRY_BUTTON,
         Items.BAMBOO_BUTTON,
         Items.PALE_OAK_BUTTON,
         Items.CRIMSON_BUTTON,
         Items.WARPED_BUTTON,
         Items.POLISHED_BLACKSTONE_BUTTON
      };
   }

   public static boolean isBookPaperOrMap(Item var0) {
      return var0 == Items.BOOK
         || var0 == Items.ENCHANTED_BOOK
         || var0 == Items.WRITABLE_BOOK
         || var0 == Items.WRITTEN_BOOK
         || var0 == Items.PAPER
         || var0 == Items.MAP
         || var0 == Items.FILLED_MAP;
   }

   private static String resolveCustomSoundId(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Item var1 = var0.getItem();
         String var2 = DIRECT_ITEM_SOUND_IDS.get(var1);
         if (var2 != null) {
            return var2;
         }

         HotbarSelectSoundHandler.ItemContext var3 = new HotbarSelectSoundHandler.ItemContext(var1, BuiltInRegistries.ITEM.getKey(var1).getPath());

         for (HotbarSelectSoundHandler.ItemSoundRule var5 : FALLBACK_RULES) {
            if (var5.matches(var3)) {
               return var5.soundId(var3);
            }
         }

         return null;
      } else {
         return "default_select";
      }
   }

   private static SoundEvent resolveSelectSound(ItemStack var0) {
      String var1 = resolveCustomSoundId(var0);
      if (var1 != null) {
         return SoundTriggers.get(var1);
      } else {
         return var0 != null && !var0.isEmpty() ? SoundTriggers.get("default_select") : SoundTriggers.get("default_select");
      }
   }

   private static boolean isCopperTool(String var0) {
      return var0.contains("copper_shovel") || var0.contains("copper_axe") || var0.contains("copper_pickaxe") || var0.contains("copper_hoe");
   }

   private static void addAll(Map<Item, String> var0, String var1, Item... var2) {
      for (Item var6 : var2) {
         var0.put(var6, var1);
      }
   }

   private static Map<Item, String> createDirectItemSoundIds() {
      LinkedHashMap var0 = new LinkedHashMap();
      addAll(var0, "clock_select", Items.CLOCK);
      addAll(var0, "compass_select", Items.COMPASS, Items.RECOVERY_COMPASS);
      addAll(
         var0,
         "water_select",
         Items.WATER_BUCKET,
         Items.COD_BUCKET,
         Items.SALMON_BUCKET,
         Items.TROPICAL_FISH_BUCKET,
         Items.PUFFERFISH_BUCKET,
         Items.AXOLOTL_BUCKET,
         Items.TADPOLE_BUCKET
      );
      addAll(var0, "lava_select", Items.LAVA_BUCKET);
      addAll(var0, "shear_select", Items.SHEARS);
      addAll(var0, "pearl_select", Items.ENDER_PEARL, Items.ENDER_EYE);
      addAll(var0, "fireball_select", Items.FIRE_CHARGE);
      addAll(var0, "flint_select", Items.FLINT_AND_STEEL);
      addAll(var0, "bow_select", Items.BOW);
      addAll(var0, "fishing_rod_select", Items.FISHING_ROD, Items.CARROT_ON_A_STICK, Items.WARPED_FUNGUS_ON_A_STICK);
      addAll(var0, "potion_select", Items.EXPERIENCE_BOTTLE, Items.HONEY_BOTTLE);
      addAll(var0, "redstone_select", redstoneItems());
      addAll(var0, "lever_select", Items.LEVER, Items.TRIPWIRE_HOOK);
      addAll(var0, "mace_select", Items.MACE);
      addAll(var0, "trident_select", Items.TRIDENT);
      addAll(var0, "crossbow_select", Items.CROSSBOW);
      addAll(var0, "end_crystal_select", Items.END_CRYSTAL);
      addAll(var0, "paper_select", Items.BOOK, Items.ENCHANTED_BOOK, Items.WRITABLE_BOOK, Items.WRITTEN_BOOK, Items.PAPER, Items.MAP, Items.FILLED_MAP);
      addAll(var0, "spyglass_select", Items.SPYGLASS);
      addAll(var0, "brush_select", Items.BRUSH);
      addAll(var0, "elytra_select", Items.ELYTRA);
      addAll(var0, "shield_select", Items.SHIELD);
      return Map.copyOf(var0);
   }

   public static void playItemSelectSound(Player var0, ItemStack var1) {
      playRandomSelect(var0, resolveSelectSound(var1));
   }

   private static boolean isMetalTool(Item var0) {
      return var0 == Items.STONE_HOE
         || var0 == Items.STONE_AXE
         || var0 == Items.STONE_PICKAXE
         || var0 == Items.STONE_SHOVEL
         || var0 == Items.STONE_SWORD
         || var0 == Items.IRON_HOE
         || var0 == Items.IRON_AXE
         || var0 == Items.IRON_PICKAXE
         || var0 == Items.IRON_SHOVEL
         || var0 == Items.IRON_SWORD
         || var0 == Items.GOLDEN_HOE
         || var0 == Items.GOLDEN_AXE
         || var0 == Items.GOLDEN_PICKAXE
         || var0 == Items.GOLDEN_SHOVEL
         || var0 == Items.GOLDEN_SWORD
         || var0 == Items.DIAMOND_HOE
         || var0 == Items.DIAMOND_AXE
         || var0 == Items.DIAMOND_PICKAXE
         || var0 == Items.DIAMOND_SHOVEL
         || var0 == Items.DIAMOND_SWORD
         || var0 == Items.NETHERITE_HOE
         || var0 == Items.NETHERITE_AXE
         || var0 == Items.NETHERITE_PICKAXE
         || var0 == Items.NETHERITE_SHOVEL
         || var0 == Items.NETHERITE_SWORD;
   }

   private static HotbarSelectSoundHandler.ItemSoundRule rule(Predicate<HotbarSelectSoundHandler.ItemContext> var0, String var1) {
      return new HotbarSelectSoundHandler.ItemSoundRule(var0, var1x -> var1);
   }

   private static boolean isWoodenTool(Item var0) {
      return var0 == Items.WOODEN_HOE || var0 == Items.WOODEN_AXE || var0 == Items.WOODEN_PICKAXE || var0 == Items.WOODEN_SHOVEL || var0 == Items.WOODEN_SWORD;
   }

   private static HotbarSelectSoundHandler.ItemSoundRule rule(
      Predicate<HotbarSelectSoundHandler.ItemContext> var0, Function<HotbarSelectSoundHandler.ItemContext, String> var1
   ) {
      return new HotbarSelectSoundHandler.ItemSoundRule(var0, var1);
   }

   private record ItemContext(Item item, String itemId) {
   }

   private record ItemSoundRule(Predicate<HotbarSelectSoundHandler.ItemContext> matches, Function<HotbarSelectSoundHandler.ItemContext, String> soundId) {
      private boolean matches(HotbarSelectSoundHandler.ItemContext var1) {
         return this.matches.test(var1);
      }

      private String soundId(HotbarSelectSoundHandler.ItemContext var1) {
         return this.soundId.apply(var1);
      }
   }
}
