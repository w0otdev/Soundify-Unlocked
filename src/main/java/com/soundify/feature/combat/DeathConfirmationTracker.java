package com.soundify.feature.combat;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

final class DeathConfirmationTracker {
   private DeathConfirmationTracker() {
   }

   static final class State {
      long time;
      double y;
      boolean targetWasPlayer;
      double z;
      int entityId;
      double x;

      State(long var1, Entity var3) {
         this.time = var1;
         this.entityId = var3.getId();
         this.targetWasPlayer = var3 instanceof Player;
         this.x = var3.getX();
         this.y = var3.getY();
         this.z = var3.getZ();
      }
   }
}
