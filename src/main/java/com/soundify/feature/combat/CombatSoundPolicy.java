package com.soundify.feature.combat;

import net.minecraft.world.entity.LivingEntity;

final class CombatSoundPolicy {
   private static final float MIN_DAMAGE = 0.01F;

   static boolean isDead(LivingEntity var0) {
      return var0 == null || var0.getHealth() <= 0.0F || !var0.isAlive() || var0.isRemoved();
   }

   static boolean hasMeaningfulDamage(float var0) {
      return var0 > 0.01F;
   }

   private CombatSoundPolicy() {
   }

   static boolean expired(long var0, long var2, long var4) {
      return var0 - var2 > var4;
   }
}
