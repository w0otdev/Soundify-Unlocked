package com.soundify.feature.movement;

import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class ArmorStepSoundHandler {
   private static SoundEvent cachedEquipSound;
   private static ArmorStepSoundHandler.ArmorStepSound cachedArmorStepSound;
   private static boolean armorSoundCacheResolved;
   private static final SoundPitch WALK_PITCH = new SoundPitch(0.8F, 1.0F);
   private static final SoundPitch SPRINT_PITCH = new SoundPitch(1.1F, 1.3F);
   private static final SoundPitch RUN_PITCH = new SoundPitch(0.9F, 1.1F);
   private static final float ARMOR_VOLUME = 0.85F;
   private static final float RUN_VOLUME = 0.45F;

   public static void playMovementStepSounds(LivingEntity var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player != null && var1.level != null) {
         if (var0 instanceof Player var2 && var2 == var1.player) {
            if (ArmorEquipment.isWearingArmor(var2)) {
               playArmorStepSound(var2, var1);
            } else {
               playRunSound(var2, var1);
            }
         }
      }
   }

   private static void playArmorStepSound(Player var0, Minecraft var1) {
      ArmorStepSoundHandler.ArmorStepSound var2 = resolveArmorStepSound(var0);
      if (var2 != null && var2.sound() != null) {
         SoundPitch var3 = var0.isSprinting() ? SPRINT_PITCH : WALK_PITCH;
         float var4 = var3.nextForSound(var2.configId(), var1.level.getRandom());
         SoundPlayback.playOnPlayerConfigured(var0, var2.sound(), 0.85F, var4);
      }
   }

   private static void playRunSound(Player var0, Minecraft var1) {
      if (var0.isSprinting()) {
         SoundPitch var2 = RUN_PITCH;
         float var3 = var2.nextForSound("armor_run", var1.level.getRandom());
         SoundPlayback.playOnPlayerConfigured(var0, SoundTriggers.get("armor_run"), 0.45F, var3);
      }
   }

   private static ArmorStepSoundHandler.ArmorStepSound resolveArmorStepSound(Player var0) {
      ItemStack var1 = ArmorEquipment.primaryArmor(var0);
      if (var1.isEmpty()) {
         armorSoundCacheResolved = true;
         cachedEquipSound = null;
         cachedArmorStepSound = null;
         return null;
      }

      SoundEvent var2 = ArmorEquipment.equipSound(var1);
      if (armorSoundCacheResolved && cachedEquipSound == var2) {
         return cachedArmorStepSound;
      }

      armorSoundCacheResolved = true;
      cachedEquipSound = var2;
      if (var2 != null && var2.location() != null) {
         String var3 = var2.location().getPath();
         if (var3.contains("leather")) {
            return cachedArmorStepSound = new ArmorStepSoundHandler.ArmorStepSound(SoundTriggers.get("armor_leather"), "armor_leather");
         } else if (var3.contains("chain")) {
            return cachedArmorStepSound = new ArmorStepSoundHandler.ArmorStepSound(SoundTriggers.get("armor_chain"), "armor_chain");
         } else if (var3.contains("iron")) {
            return cachedArmorStepSound = new ArmorStepSoundHandler.ArmorStepSound(SoundTriggers.get("armor_iron"), "armor_iron");
         } else if (var3.contains("gold")) {
            return cachedArmorStepSound = new ArmorStepSoundHandler.ArmorStepSound(SoundTriggers.get("armor_gold"), "armor_gold");
         } else if (var3.contains("diamond")) {
            return cachedArmorStepSound = new ArmorStepSoundHandler.ArmorStepSound(SoundTriggers.get("armor_diamond"), "armor_diamond");
         } else if (var3.contains("copper")) {
            return cachedArmorStepSound = new ArmorStepSoundHandler.ArmorStepSound(SoundTriggers.get("armor_copper"), "armor_copper");
         } else {
            return var3.contains("netherite")
               ? (cachedArmorStepSound = new ArmorStepSoundHandler.ArmorStepSound(SoundTriggers.get("armor_netherite"), "armor_netherite"))
               : (cachedArmorStepSound = new ArmorStepSoundHandler.ArmorStepSound(var2, var2.location().toString()));
         }
      } else {
         cachedArmorStepSound = null;
         return null;
      }
   }

   private ArmorStepSoundHandler() {
   }

   record ArmorStepSound(SoundEvent sound, String configId) {
   }
}
