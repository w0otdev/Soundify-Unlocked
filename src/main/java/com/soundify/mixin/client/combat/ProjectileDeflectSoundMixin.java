package com.soundify.mixin.client.combat;

import com.soundify.sound.trigger.SoundTriggers;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.AbstractWindCharge;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public class ProjectileDeflectSoundMixin {
   @Unique
   private static final Map<Integer, Long> soundify$deflectedEntities = new HashMap<>();
   @Unique
   private static final long DEFLECT_COOLDOWN_MS = 1000L;

   @Unique
   private boolean soundify$isDeflectableProjectile(Entity var1) {
      return var1 instanceof LargeFireball || var1 instanceof AbstractWindCharge;
   }

   @Unique
   private boolean soundify$isWeaponDeflectItem(Item var1) {
      String var2 = BuiltInRegistries.ITEM.getKey(var1).getPath();
      return var2.endsWith("_sword")
         || var2.equals("sword")
         || var2.endsWith("_spear")
         || var2.equals("spear")
         || var2.endsWith("_axe")
         || var2.endsWith("_shovel")
         || var2.endsWith("_pickaxe")
         || var2.endsWith("_trident")
         || var2.equals("trident")
         || var2.endsWith("_mace")
         || var2.equals("mace")
         || var2.endsWith("_hoe");
   }

   @Inject(method = "attack", at = @At("HEAD"))
   private void soundify$onProjectileDeflect(Entity var1, CallbackInfo var2) {
      Player var3 = (Player)(Object)this;
      if (var3.level().isClientSide() && this.soundify$isDeflectableProjectile(var1)) {
         if (var3 == Minecraft.getInstance().player) {
            int var4 = var1.getId();
            long var5 = System.currentTimeMillis();
            Long var7 = soundify$deflectedEntities.get(var4);
            if (var7 == null || var5 - var7 > 1000L) {
               SoundEvent var8 = this.soundify$isWeaponDeflectItem(var3.getMainHandItem().getItem())
                  ? SoundTriggers.get("deflect_weapon")
                  : SoundTriggers.get("deflect_entity");
               soundify$deflectedEntities.put(var4, var5);
               var3.level().playSound(var3, var1.getX(), var1.getY(), var1.getZ(), var8, SoundSource.PLAYERS, 0.7F, 1.0F);
               soundify$deflectedEntities.entrySet().removeIf(var2x -> var5 - var2x.getValue() > 2000L);
            }
         }
      }
   }
}
