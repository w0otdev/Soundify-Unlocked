package com.soundify.feature.combat;

import com.soundify.config.SoundifyConfig;
import com.soundify.feature.bedwars.BedwarsSoundConditions;
import com.soundify.feature.item.arrow.ArrowPlayerHitSoundTracker;
import com.soundify.sound.SoundPitch;
import com.soundify.sound.SoundPlayback;
import com.soundify.sound.trigger.SoundTriggers;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.arrow.SpectralArrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.EntityHitResult;

public class CombatSoundHandler {
   private static final SoundPitch COMBAT_PITCH = new SoundPitch(0.9F, 1.1F);
   private final Minecraft mc = Minecraft.getInstance();
   private final Map<Integer, AttackTracker.State> recentAttacks = new HashMap<>();
   private static final long DEATH_TRACK_TIMEOUT = 1200L;
   private final CombatCooldowns cooldowns = new CombatCooldowns();
   private static final Map<Item, String> ITEM_IMPACT_TRIGGERS = createItemImpactTriggers();
   private final Map<CombatSoundHandler.ProjectileImpactKey, Long> supersededProjectileTargets;
   private long lastSpearAttackTime;
   private static final long HIT_CONFIRM_TIMEOUT = 500L;
   private final Map<CombatSoundHandler.ProjectileImpactKey, ProjectileImpactTracker.State> recentLocalArrowImpacts = new HashMap<>();
   private final Map<CombatSoundHandler.ProjectileImpactKey, Long> resolvedProjectileKills;
   private static final long ARROW_KILL_TIMEOUT = 2500L;
   private long lastLocalPlayerSwingSoundTime;
   private static final long SPEAR_KILL_CONFIRM_TIMEOUT = 1000L;
   private int recentSpearTargetId;
   private final Map<Integer, DeathConfirmationTracker.State> recentArrowDeathPackets = new HashMap<>();
   private static final CombatSoundHandler INSTANCE = new CombatSoundHandler();
   private static final double ARROW_KILL_RADIUS_SQ = 25.0;

   private boolean isAttackExpired(AttackTracker.State var1, long var2) {
      return var1.playedImpactSound ? CombatSoundPolicy.expired(var2, var1.damageConfirmedTime, 1200L) : CombatSoundPolicy.expired(var2, var1.time, 500L);
   }

   private void trackLocalProjectileImpact(AbstractArrow var1, int var2, boolean var3) {
      if (this.mc.level != null && this.mc.level.isClientSide() && this.mc.player != null && var1 != null) {
         CombatSoundHandler.ProjectileImpactKey var4 = new CombatSoundHandler.ProjectileImpactKey(var1.getId(), var2);
         if (var2 == -1) {
            if (this.recentLocalArrowImpacts.containsKey(var4)
               || this.containsProjectile(this.resolvedProjectileKills, var1.getId())
               || this.containsProjectile(this.supersededProjectileTargets, var1.getId())) {
               return;
            }
         } else if (this.resolvedProjectileKills.containsKey(var4)
            || this.supersededProjectileTargets.containsKey(var4) && CombatSoundHandler.ProjectileKillMatcher.supersessionBlocksImpact(var3)
            || this.recentLocalArrowImpacts.containsKey(var4)) {
            return;
         }

         if (this.isLocalPlayerKillProjectile(var1)) {
            long var5 = System.currentTimeMillis();
            ProjectileImpactTracker.State var7 = new ProjectileImpactTracker.State(
               var1.getId(), var2, var2 == -1 || var3, var5, var1.getX(), var1.getY(), var1.getZ()
            );
            this.recentLocalArrowImpacts.put(var4, var7);
            DeathConfirmationTracker.State var8 = this.findRecentDeathNear(var7);
            if (var8 != null) {
               this.removeProjectileImpactsForTarget(var1.getId(), var8.entityId);
               this.recentArrowDeathPackets.remove(var8.entityId);
               this.markProjectileKillResolved(var1.getId(), var8.entityId);
               this.playArrowKillSound(var8.entityId, var8.targetWasPlayer);
            }
         }
      }
   }

   private boolean isLocalPlayerKillProjectile(AbstractArrow var1) {
      if (!(var1 instanceof Arrow) && !(var1 instanceof SpectralArrow) && !(var1 instanceof ThrownTrident)) {
         return false;
      }

      Entity var2 = var1.getOwner();
      if (var2 == null || this.mc.player == null || !var2.getUUID().equals(this.mc.player.getUUID())) {
         return false;
      }

      if (var1 instanceof ThrownTrident) {
         return true;
      }

      ItemStack var3 = var1.getWeaponItem();
      return var3 == null || var3.isEmpty() || var3.is(Items.BOW) || var3.is(Items.CROSSBOW);
   }

   public boolean canPlayKnockbackSound(int var1) {
      return this.cooldowns.tryKnockback(var1, System.currentTimeMillis());
   }

   public void onSpearDamageConfirmed(int var1, int var2, DamageSource var3) {
      if (this.mc.level != null && this.mc.player != null) {
         boolean var4 = var2 == this.mc.player.getId() || var3 != null && var3.getEntity() == this.mc.player;
         ItemStack var5 = this.mc.player.getMainHandItem();
         boolean var6 = var5.has(DataComponents.PIERCING_WEAPON) || var5.has(DataComponents.KINETIC_WEAPON);
         boolean var7 = var4 && var3 != null && (var3.is(DamageTypes.SPEAR) || var6);
         AttackTracker.State var8 = this.recentAttacks.get(var1);
         if (!var7) {
            if (var8 != null && var8.usedSpear) {
               this.recentAttacks.remove(var1);
            }
         } else if (this.mc.level.getEntity(var1) instanceof LivingEntity var10 && var10 != this.mc.player && this.canTrackDeathForTarget(var1)) {
            long var11 = System.currentTimeMillis();
            AttackTracker.State var13 = new AttackTracker.State(
               var11, false, false, true, var10 instanceof Player, var10.getHealth(), var10.getAbsorptionAmount(), true
            );
            var13.usedSpear = true;
            var13.targetWasPlayer = var10 instanceof Player;
            var13.playedImpactSound = true;
            var13.damageConfirmedTime = var11;
            this.recentAttacks.put(var1, var13);
            DeathConfirmationTracker.State var14 = this.recentArrowDeathPackets.get(var1);
            if (var14 != null && !this.isDeathPacketExpired(var14, var11) || !var10.isAlive() || var10.isRemoved()) {
               this.recentArrowDeathPackets.remove(var1);
               this.playDeathSoundForAttack(var1, var13, var13.targetWasPlayer);
               this.recentAttacks.remove(var1);
            }
         }
      }
   }

   private DeathConfirmationTracker.State findRecentDeathNear(ProjectileImpactTracker.State var1) {
      long var2 = System.currentTimeMillis();
      DeathConfirmationTracker.State var4 = null;
      double var5 = Double.MAX_VALUE;
      var var7 = this.recentArrowDeathPackets.entrySet().iterator();

      while (var7.hasNext()) {
         DeathConfirmationTracker.State var8 = (DeathConfirmationTracker.State)((Entry)var7.next()).getValue();
         if (this.isDeathPacketExpired(var8, var2)) {
            var7.remove();
         } else if (CombatSoundHandler.ProjectileKillMatcher.matches(var1.targetEntityId, var8.entityId, var1.targetDamageConfirmed)) {
            double var9 = CombatSoundHandler.ProjectileKillMatcher.requiresProximity(var1.targetEntityId) ? var1.distanceToSqr(var8) : 0.0;
            if (!(var9 > 25.0) && var9 < var5) {
               var5 = var9;
               var4 = var8;
            }
         }
      }

      return var4;
   }

   public void onAttackEntity(Player var1, int var2) {
      this.onAttackEntity(var1, var2, false, false, 0.0F, 0.0F, false);
   }

   private void playKillSounds(KillstreakSoundHandler.KillSoundSelection var1) {
      if (var1.originalSound() != null) {
         float var2 = COMBAT_PITCH.next(this.mc.level.getRandom());
         this.playSound(var1.originalSound(), var2, 1.0F);
      }

      if (var1.killstreakSound() != null) {
         this.playSound(var1.killstreakSound(), 1.0F, 1.0F);
      }
   }

   public void onLocalProjectileImpact(AbstractArrow var1) {
      if (!(var1 instanceof ThrownTrident) || this.mc.level == null || !BedwarsSoundConditions.isBedwars(this.mc.level)) {
         this.trackLocalProjectileImpact(var1, -1);
      }
   }

   private void trackLocalProjectileImpact(AbstractArrow var1, int var2) {
      this.trackLocalProjectileImpact(var1, var2, false);
   }

   public CombatSoundHandler() {
      this.resolvedProjectileKills = new HashMap<>();
      this.supersededProjectileTargets = new HashMap<>();
      this.recentSpearTargetId = -1;
   }

   private static Map<Item, String> createItemImpactTriggers() {
      IdentityHashMap var0 = new IdentityHashMap();
      putTrigger(var0, "sword_impact", Items.WOODEN_SWORD, Items.STONE_SWORD, Items.IRON_SWORD, Items.GOLDEN_SWORD, Items.DIAMOND_SWORD, Items.NETHERITE_SWORD);
      putTrigger(var0, "axe_impact", Items.WOODEN_AXE, Items.STONE_AXE, Items.IRON_AXE, Items.GOLDEN_AXE, Items.DIAMOND_AXE, Items.NETHERITE_AXE);
      putTrigger(
         var0,
         "tool_impact",
         Items.WOODEN_PICKAXE,
         Items.STONE_PICKAXE,
         Items.IRON_PICKAXE,
         Items.GOLDEN_PICKAXE,
         Items.DIAMOND_PICKAXE,
         Items.NETHERITE_PICKAXE,
         Items.WOODEN_HOE,
         Items.STONE_HOE,
         Items.IRON_HOE,
         Items.GOLDEN_HOE,
         Items.DIAMOND_HOE,
         Items.NETHERITE_HOE,
         Items.WOODEN_SHOVEL,
         Items.STONE_SHOVEL,
         Items.IRON_SHOVEL,
         Items.GOLDEN_SHOVEL,
         Items.DIAMOND_SHOVEL,
         Items.NETHERITE_SHOVEL
      );
      var0.put(Items.MACE, "mace_impact");
      var0.put(Items.TRIDENT, "trident_impact");
      var0.put(Items.STICK, "stick_swing");
      return Collections.unmodifiableMap(var0);
   }

   private void markProjectileKillResolved(int var1, int var2) {
      this.resolvedProjectileKills.put(new CombatSoundHandler.ProjectileImpactKey(var1, var2), System.currentTimeMillis());
   }

   private void cleanUpExpiredArrowKills(long var1) {
      var var3 = this.recentLocalArrowImpacts.entrySet().iterator();

      while (var3.hasNext()) {
         if (this.isArrowKillExpired((ProjectileImpactTracker.State)((Entry)var3.next()).getValue(), var1)) {
            var3.remove();
         }
      }

      var var4 = this.recentArrowDeathPackets.entrySet().iterator();

      while (var4.hasNext()) {
         if (this.isDeathPacketExpired((DeathConfirmationTracker.State)((Entry)var4.next()).getValue(), var1)) {
            var4.remove();
         }
      }

      this.resolvedProjectileKills.entrySet().removeIf(var2 -> var1 - var2.getValue() > 2500L);
      this.supersededProjectileTargets.entrySet().removeIf(var2 -> var1 - var2.getValue() > 2500L);
   }

   public void onLocalTridentPlayerHit(ThrownTrident var1, Player var2) {
      if (var2 != null && this.mc.level != null && !BedwarsSoundConditions.isBedwars(this.mc.level)) {
         this.trackLocalProjectileImpact(var1, var2.getId());
      }
   }

   public void onEntityHealthChanged(LivingEntity var1, float var2, float var3) {
      if (this.mc.level != null && this.mc.level.isClientSide()) {
         if (var1 != null && CombatSoundPolicy.hasMeaningfulDamage(var2)) {
            int var4 = var1.getId();
            this.cleanUpExpiredAttack(var4, System.currentTimeMillis());
            AttackTracker.State var5 = this.recentAttacks.get(var4);
            if (var5 == null) {
               this.trackSpearDamage(var1, var3);
            } else {
               if (this.confirmWeaponImpact(var4, var5, var1, var3)) {
                  this.recentAttacks.remove(var4);
               }
            }
         }
      }
   }

   public void onSpearChargeStart() {
      this.markRecentSpearAttack();
   }

   private boolean confirmWeaponImpact(int var1, AttackTracker.State var2, LivingEntity var3, float var4) {
      long var5 = System.currentTimeMillis();
      if (var2.playedImpactSound) {
         if (CombatSoundPolicy.expired(var5, var2.damageConfirmedTime, 1200L)) {
            return true;
         }

         if (!(var4 <= 0.0F) && var3.isAlive() && !var3.isRemoved()) {
            return false;
         }

         this.playDeathSoundForAttack(var1, var2, var2.targetWasPlayer || var3 instanceof Player);
         return true;
      } else {
         if (CombatSoundPolicy.expired(var5, var2.time, 500L)) {
            return true;
         }

         this.playWeaponHitSound();
         if (var2.wasCritical) {
            this.playCritSound();
         }

         var2.playedImpactSound = true;
         var2.damageConfirmedTime = var5;
         if (!(var4 <= 0.0F) && var3.isAlive() && !var3.isRemoved()) {
            return !var2.trackDeath;
         }

         this.playDeathSoundForAttack(var1, var2, var2.targetWasPlayer || var3 instanceof Player);
         return true;
      }
   }

   private void playCritSound() {
      if (this.mc.level != null) {
         float var1 = COMBAT_PITCH.next(this.mc.level.getRandom());
         this.playSound(SoundTriggers.get("extra_crit"), var1, 1.0F);
      }
   }

   public void onEntityDeathPacket(LivingEntity var1) {
      if (this.mc.level != null && this.mc.level.isClientSide() && var1 != null) {
         if (var1 != this.mc.player) {
            long var2 = System.currentTimeMillis();
            AttackTracker.State var4 = this.recentAttacks.get(var1.getId());
            if (var4 != null && !this.isAttackExpired(var4, var2)) {
               if (!var4.playedImpactSound) {
                  this.playWeaponHitSound();
                  if (var4.wasCritical) {
                     this.playCritSound();
                  }

                  var4.playedImpactSound = true;
                  var4.damageConfirmedTime = var2;
               }

               this.playDeathSoundForAttack(var1.getId(), var4, var4.targetWasPlayer || var1 instanceof Player);
               this.recentAttacks.remove(var1.getId());
            } else {
               ProjectileImpactTracker.State var5 = this.findRecentLocalArrowImpactNear(var1);
               if (var5 == null) {
                  this.recentArrowDeathPackets.put(var1.getId(), new DeathConfirmationTracker.State(System.currentTimeMillis(), var1));
               } else {
                  this.removeProjectileImpactsForTarget(var5.projectileId, var1.getId());
                  this.markProjectileKillResolved(var5.projectileId, var1.getId());
                  this.playArrowKillSound(var1.getId(), var1 instanceof Player);
               }
            }
         }
      }
   }

   public static CombatSoundHandler getInstance() {
      return INSTANCE;
   }

   private static boolean containsIgnoreCase(String var0, String var1) {
      int var2 = var1.length();
      int var3 = var0.length() - var2;

      for (int var4 = 0; var4 <= var3; var4++) {
         if (var0.regionMatches(true, var4, var1, 0, var2)) {
            return true;
         }
      }

      return false;
   }

   public void onAttackEntity(Player var1, Entity var2) {
      if (var2 != null) {
         if (!var2.isRemoved() && !(var2 instanceof LivingEntity var3 && !var3.isAlive())) {
            if (this.canTrackDeathForTarget(var2.getId())) {
               boolean var9 = var2 instanceof LivingEntity && var2 != var1;
               boolean var4 = var2 instanceof Player && var2 != var1;
               float var5 = 0.0F;
               float var6 = 0.0F;
               boolean var7 = false;
               if (var2 instanceof LivingEntity var8) {
                  var5 = var8.getHealth();
                  var6 = var8.getAbsorptionAmount();
                  var7 = true;
               }

               this.onAttackEntity(var1, var2.getId(), var9, var4, var5, var6, var7);
            }
         }
      }
   }

   private boolean shouldSuppressBedwarsPlayerKillSound(boolean var1) {
      return var1 && BedwarsSoundConditions.isBedwars(this.mc.level);
   }

   private void onAttackEntity(Player var1, int var2, boolean var3, boolean var4, float var5, float var6, boolean var7) {
      if (this.mc.level != null && this.mc.level.isClientSide()) {
         if (var1 == this.mc.player) {
            boolean var8 = this.isCriticalHit(var1);
            boolean var9 = var1.getMainHandItem().is(Items.MACE);
            this.recentAttacks.put(var2, new AttackTracker.State(System.currentTimeMillis(), var8, var9, var3, var4, var5, var6, var7));
         }
      }
   }

   private ProjectileImpactTracker.State findRecentLocalArrowImpactNear(Entity var1) {
      long var2 = System.currentTimeMillis();
      ProjectileImpactTracker.State var4 = null;
      double var5 = Double.MAX_VALUE;
      var var7 = this.recentLocalArrowImpacts.entrySet().iterator();

      while (var7.hasNext()) {
         ProjectileImpactTracker.State var8 = (ProjectileImpactTracker.State)((Entry)var7.next()).getValue();
         if (this.isArrowKillExpired(var8, var2)) {
            var7.remove();
         } else if (CombatSoundHandler.ProjectileKillMatcher.matches(var8.targetEntityId, var1.getId(), var8.targetDamageConfirmed)) {
            double var9 = CombatSoundHandler.ProjectileKillMatcher.requiresProximity(var8.targetEntityId) ? var8.distanceToSqr(var1) : 0.0;
            if (!(var9 > 25.0) && var9 < var5) {
               var5 = var9;
               var4 = var8;
            }
         }
      }

      return var4;
   }

   private boolean isArrowKillExpired(ProjectileImpactTracker.State var1, long var2) {
      return var2 - var1.time > 2500L;
   }

   private boolean trackSpearDamage(LivingEntity var1, float var2) {
      long var3 = System.currentTimeMillis();
      if (var1 != null && var1 != this.mc.player && this.mc.player != null && this.isRecentSpearAttack(var3) && this.recentSpearTargetId == var1.getId()) {
         int var5 = var1.getId();
         AttackTracker.State var6 = new AttackTracker.State(
            var3, false, false, true, var1 instanceof Player, var1.getHealth(), var1.getAbsorptionAmount(), true
         );
         var6.usedSpear = true;
         var6.targetWasPlayer = var1 instanceof Player;
         var6.playedImpactSound = true;
         var6.damageConfirmedTime = var3;
         this.recentAttacks.put(var5, var6);
         this.recentSpearTargetId = -1;
         if (var2 <= 0.0F || !var1.isAlive() || var1.isRemoved()) {
            this.playDeathSoundForAttack(var5, var6, var6.targetWasPlayer);
            this.recentAttacks.remove(var5);
         }

         return true;
      } else {
         return false;
      }
   }

   private void playArrowKillSound(int var1, boolean var2) {
      if (this.mc.level != null) {
         if (this.canPlayDeathSound(var1)) {
            if (var2) {
               ArrowPlayerHitSoundTracker.getInstance().suppressForPlayerKill(this.mc.level, var1);
            }

            KillstreakSoundHandler var3 = KillstreakSoundHandler.getInstance();
            SoundifyConfig.get().killstreakEnabled();
            if (!var2 || !this.shouldSuppressBedwarsPlayerKillSound(var2)) {
               if (var2) {
                  this.playSound(SoundTriggers.get("headshot"), 1.0F, 1.0F);
               }

               String var5 = var2 ? "arrow_kill_player" : "arrow_kill";
               KillstreakSoundHandler.KillSoundSelection var6 = var3.selectKillSounds(var5);
               this.playKillSounds(var6);
            }
         }
      }
   }

   private void discardProjectileImpactsSupersededBy(int var1, int var2) {
      HashSet<Integer> var3 = new HashSet<>();
      Entity var4 = this.mc.level.getEntity(var2);
      DeathConfirmationTracker.State var5 = this.recentArrowDeathPackets.get(var2);

      for (Entry var7 : this.recentLocalArrowImpacts.entrySet()) {
         CombatSoundHandler.ProjectileImpactKey var8 = (CombatSoundHandler.ProjectileImpactKey)var7.getKey();
         ProjectileImpactTracker.State var9 = (ProjectileImpactTracker.State)var7.getValue();
         boolean var10 = var8.targetEntityId() == -1 && (var4 != null && var9.distanceToSqr(var4) <= 25.0 || var5 != null && var9.distanceToSqr(var5) <= 25.0);
         if (CombatSoundHandler.ProjectileKillMatcher.isSupersededByDamage(var8, var1, var2, var10)) {
            var3.add(var8.projectileId());
         }
      }

      long var11 = System.currentTimeMillis();

      for (int var13 : var3) {
         this.removeProjectileImpactsForTarget(var13, var2);
         this.supersededProjectileTargets.put(new CombatSoundHandler.ProjectileImpactKey(var13, var2), var11);
      }
   }

   private void markRecentSpearAttack() {
      this.lastSpearAttackTime = System.currentTimeMillis();
      this.recentSpearTargetId = -1;
      if (this.mc.hitResult instanceof EntityHitResult var1 && var1.getEntity() instanceof LivingEntity var2 && var2 != this.mc.player) {
         this.recentSpearTargetId = var2.getId();
      }
   }

   private void playWeaponHitSound() {
      if (this.mc.player != null && this.mc.level != null) {
         ItemStack var1 = this.mc.player.getMainHandItem();
         Item var2 = var1.getItem();
         SoundEvent var3 = null;
         String var4 = ITEM_IMPACT_TRIGGERS.get(var2);
         if (var4 != null) {
            var3 = SoundTriggers.get(var4);
         }

         if (var3 == null) {
            String var5 = BuiltInRegistries.ITEM.getKey(var2).getPath();
            if (var5.contains("copper_sword")) {
               var3 = SoundTriggers.get("sword_impact");
            } else if (var5.contains("copper_axe")) {
               var3 = SoundTriggers.get("axe_impact");
            } else if (!var5.contains("copper") || !var5.contains("pickaxe") && !var5.contains("shovel") && !var5.contains("hoe")) {
               if (var5.contains("spear")) {
                  var3 = SoundTriggers.get("spear_select");
               }
            } else {
               var3 = SoundTriggers.get("tool_impact");
            }
         }

         if (var3 != null) {
            float var6 = COMBAT_PITCH.next(this.mc.level.getRandom());
            this.playSound(var3, var6, 1.0F);
         }
      }
   }

   private void playDeathSoundForAttack(int var1, AttackTracker.State var2, boolean var3) {
      if (var2.usedSpear) {
         this.playSpearKillSound(var1, var3);
      } else {
         this.playDeathSound(var1, var3, var2.usedMace);
      }
   }

   public void onLocalPlayerSwing() {
      if (this.mc.level != null && this.mc.level.isClientSide() && this.mc.player != null && !this.mc.player.isSpectator()) {
         LocalPlayer var1 = this.mc.player;
         Item var2 = var1.getMainHandItem().getItem();
         String var3 = BuiltInRegistries.ITEM.getKey(var2).getPath();
         boolean var4 = var3.endsWith("_sword") || var3.equals("sword");
         boolean var5 = var3.endsWith("_axe") || var3.equals("axe");
         boolean var6 = var3.endsWith("_pickaxe")
            || var3.equals("pickaxe")
            || var3.endsWith("_hoe")
            || var3.equals("hoe")
            || var3.endsWith("_shovel")
            || var3.equals("shovel");
         boolean var7 = var2 == Items.MACE;
         boolean var8 = var2 == Items.TRIDENT;
         if (var4 || var5 || var6 || var7 || var8) {
            long var9 = System.currentTimeMillis();
            if (var9 - this.lastLocalPlayerSwingSoundTime >= SoundifyConfig.get().swingSoundCooldownMs()) {
               this.lastLocalPlayerSwingSoundTime = var9;
               float var11 = COMBAT_PITCH.next(this.mc.level.getRandom());
               if (var2 == Items.WOODEN_SWORD) {
                  this.playSound(SoundTriggers.get("wooden_sword_swing"), var11, 1.0F);
               } else {
                  String var12 = var5 && this.isCriticalHit(var1)
                     ? "axe_heavy_swing"
                     : (var5 ? "axe_swing" : (var4 ? "sword_swing" : (var6 ? "tool_swing" : (var8 ? "trident_swing" : "mace_swing"))));
                  this.playSound(SoundTriggers.get(var12), var11, 1.0F);
               }
            }
         }
      }
   }

   public void onEntityHurtSound(int var1, String var2) {
      if (this.mc.level != null && this.mc.level.isClientSide()) {
         if (var2 != null) {
            boolean var3 = containsIgnoreCase(var2, "death");
            boolean var4 = containsIgnoreCase(var2, "hurt") || containsIgnoreCase(var2, "hit");
            if (var3 || var4) {
               if (!this.recentAttacks.isEmpty()) {
                  long var5 = System.currentTimeMillis();
                  this.cleanUpExpiredAttack(var1, var5);
                  AttackTracker.State var7 = this.recentAttacks.get(var1);
                  if (var7 != null) {
                     if (var4 && !var7.playedImpactSound && var5 - var7.time <= 500L) {
                        if (this.mc.level.getEntity(var1) instanceof LivingEntity var9 && this.confirmWeaponImpact(var1, var7, var9, var9.getHealth())) {
                           this.recentAttacks.remove(var1);
                        }
                     } else if (var3) {
                        if (var7.playedImpactSound && !CombatSoundPolicy.expired(var5, var7.damageConfirmedTime, 1200L)) {
                           this.playDeathSoundForAttack(var1, var7, var7.targetWasPlayer);
                           this.recentAttacks.remove(var1);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void onClientTick() {
      if (this.mc.level != null && this.mc.level.isClientSide()) {
         if (!this.isRecentSpearAttack(System.currentTimeMillis())) {
            this.lastSpearAttackTime = 0L;
            this.recentSpearTargetId = -1;
         }

         if (!this.recentAttacks.isEmpty()
            || !this.recentLocalArrowImpacts.isEmpty()
            || !this.recentArrowDeathPackets.isEmpty()
            || !this.resolvedProjectileKills.isEmpty()
            || !this.supersededProjectileTargets.isEmpty()
            || !this.cooldowns.isEmpty()) {
            long var1 = System.currentTimeMillis();
            var var3 = this.recentAttacks.entrySet().iterator();

            while (var3.hasNext()) {
               Entry var4 = (Entry)var3.next();
               AttackTracker.State var5 = (AttackTracker.State)var4.getValue();
               if (!var5.playedImpactSound) {
                  Entity var12 = this.mc.level.getEntity((Integer)var4.getKey());
                  if (var12 instanceof LivingEntity var13 && var5.hasInitialVitals) {
                     var5.targetWasPlayer |= var12 instanceof Player;
                     float var8 = var13.getHealth();
                     float var9 = var13.getAbsorptionAmount();
                     boolean var10 = var8 < var5.initialHealth - 0.01F;
                     boolean var11 = var9 < var5.initialAbsorption - 0.01F;
                     if (var10 || var11) {
                        if (this.confirmWeaponImpact((Integer)var4.getKey(), var5, var13, var8)) {
                           var3.remove();
                        }
                        continue;
                     }
                  }

                  if (CombatSoundPolicy.expired(var1, var5.time, 500L)) {
                     var3.remove();
                  }
               } else if (CombatSoundPolicy.expired(var1, var5.damageConfirmedTime, 1200L)) {
                  var3.remove();
               } else if (var5.trackDeath) {
                  Entity var6 = this.mc.level.getEntity((Integer)var4.getKey());
                  if (var6 instanceof LivingEntity var7) {
                     var5.targetWasPlayer |= var6 instanceof Player;
                     var5.sawTargetAlive = var5.sawTargetAlive | var7.isAlive();
                     if (var7.isAlive() && !var7.isRemoved()) {
                        continue;
                     }
                  } else if (var6 != null && !var6.isRemoved()) {
                     continue;
                  }

                  if (var5.sawTargetAlive) {
                     this.playDeathSoundForAttack((Integer)var4.getKey(), var5, var5.targetWasPlayer);
                  }

                  var3.remove();
               }
            }

            this.cleanUpExpiredArrowKills(var1);
            this.cleanUpCooldowns(var1);
         }
      } else {
         this.recentAttacks.clear();
         this.cooldowns.clear();
         this.recentLocalArrowImpacts.clear();
         this.recentArrowDeathPackets.clear();
         this.resolvedProjectileKills.clear();
         this.supersededProjectileTargets.clear();
         this.lastSpearAttackTime = 0L;
         this.recentSpearTargetId = -1;
      }
   }

   private void playDeathSound(int var1, boolean var2, boolean var3) {
      if (this.mc.level != null) {
         if (this.canPlayDeathSound(var1)) {
            String var4 = var2 ? "player_kill" : "kill";
            KillstreakSoundHandler.KillSoundSelection var5 = KillstreakSoundHandler.getInstance().selectKillSounds(var4);
            this.playKillSounds(var5);
            if (var3) {
               float var6 = COMBAT_PITCH.next(this.mc.level.getRandom());
               this.playSound(SoundTriggers.get("mace_kill"), var6, 1.0F);
            }
         }
      }
   }

   private boolean isCriticalHit(Player var1) {
      return var1.getAttackStrengthScale(0.5F) > 0.9F
         && var1.fallDistance > 0.0
         && !var1.onGround()
         && !var1.onClimbable()
         && !var1.isInWater()
         && !var1.hasEffect(MobEffects.BLINDNESS)
         && !var1.isPassenger();
   }

   public void onLocalArrowEntityHit(AbstractArrow var1, Entity var2) {
      if ((var1 instanceof Arrow || var1 instanceof SpectralArrow) && var2 instanceof LivingEntity) {
         this.trackLocalProjectileImpact(var1, var2.getId());
      }
   }

   private void playSound(SoundEvent var1, float var2, float var3) {
      if (this.mc.player != null) {
         float var4 = COMBAT_PITCH.applyForSound(var1.location().toString(), var2);
         SoundPlayback.playOnPlayerConfigured(this.mc.player, var1, var3, var4);
      }
   }

   private static void putTrigger(Map<Item, String> var0, String var1, Item... var2) {
      for (Item var6 : var2) {
         var0.put(var6, var1);
      }
   }

   private void playOriginalKillSound(String var1) {
      SoundEvent var2 = SoundTriggers.byId(var1);
      if (var2 != null && this.mc.level != null) {
         float var3 = COMBAT_PITCH.next(this.mc.level.getRandom());
         this.playSound(var2, var3, 1.0F);
      }
   }

   public void onLocalProjectileDamageConfirmed(int var1, int var2) {
      if (this.mc.level != null && this.mc.player != null) {
         Entity var3 = this.mc.level.getEntity(var1);
         Entity var4 = this.mc.level.getEntity(var2);
         if (var3 instanceof AbstractArrow var5 && var4 instanceof Player && this.isLocalPlayerKillProjectile(var5)) {
            ArrowPlayerHitSoundTracker.getInstance().recordLocalPlayerHit(this.mc.level, var1, var2);
         }

         this.discardProjectileImpactsSupersededBy(var1, var2);
         CombatSoundHandler.ProjectileImpactKey var10 = new CombatSoundHandler.ProjectileImpactKey(var1, var2);
         if (!this.resolvedProjectileKills.containsKey(var10)) {
            ProjectileImpactTracker.State var6 = this.recentLocalArrowImpacts.get(var10);
            long var7 = System.currentTimeMillis();
            if (var6 != null) {
               if (!this.isArrowKillExpired(var6, var7)) {
                  this.confirmProjectileImpact(var6);
               }
            } else {
               if (var3 instanceof AbstractArrow var9 && this.isLocalPlayerKillProjectile(var9)) {
                  this.trackLocalProjectileImpact(var9, var2, true);
               }
            }
         }
      }
   }

   private void playSpearKillSound(int var1, boolean var2) {
      if (this.mc.level != null) {
         if (this.canPlayDeathSound(var1)) {
            String var3 = SpearKillSoundSelector.trigger();
            KillstreakSoundHandler var4 = KillstreakSoundHandler.getInstance();
            boolean var5 = SoundifyConfig.get().killstreakEnabled();
            if (!this.shouldSuppressBedwarsPlayerKillSound(var2)) {
               KillstreakSoundHandler.KillSoundSelection var6 = var4.selectKillSounds(var3);
               this.playKillSounds(var6);
            } else if (var5) {
               var4.queueOriginalSoundForNextKill(var3);
            } else {
               this.playOriginalKillSound(var3);
            }
         }
      }
   }

   private boolean canTrackDeathForTarget(int var1) {
      return this.cooldowns.canTrackDeath(var1, System.currentTimeMillis());
   }

   private boolean isDeathPacketExpired(DeathConfirmationTracker.State var1, long var2) {
      return var2 - var1.time > 2500L;
   }

   private void removeProjectileImpactsForTarget(int var1, int var2) {
      this.recentLocalArrowImpacts.keySet().removeIf(var2x -> CombatSoundHandler.ProjectileKillMatcher.belongsToResolvedTarget(var2x, var1, var2));
   }

   private boolean isRecentSpearAttack(long var1) {
      return this.lastSpearAttackTime != 0L && var1 >= this.lastSpearAttackTime && !CombatSoundPolicy.expired(var1, this.lastSpearAttackTime, 1000L);
   }

   private boolean canPlayDeathSound(int var1) {
      return this.cooldowns.tryDeath(var1, System.currentTimeMillis());
   }

   public void onSpearAttack() {
      this.markRecentSpearAttack();
   }

   private void cleanUpExpiredAttack(int var1, long var2) {
      AttackTracker.State var4 = this.recentAttacks.get(var1);
      if (var4 != null && this.isAttackExpired(var4, var2)) {
         this.recentAttacks.remove(var1);
      }
   }

   private boolean containsProjectile(Map<CombatSoundHandler.ProjectileImpactKey, ?> var1, int var2) {
      return var1.keySet().stream().anyMatch(var1x -> CombatSoundHandler.ProjectileKillMatcher.belongsToProjectile(var1x, var2));
   }

   private void cleanUpCooldowns(long var1) {
      this.cooldowns.cleanup(var1);
   }

   private void confirmProjectileImpact(ProjectileImpactTracker.State var1) {
      var1.targetDamageConfirmed = true;
      DeathConfirmationTracker.State var2 = this.findRecentDeathNear(var1);
      if (var2 != null) {
         this.removeProjectileImpactsForTarget(var1.projectileId, var2.entityId);
         this.recentArrowDeathPackets.remove(var2.entityId);
         this.markProjectileKillResolved(var1.projectileId, var2.entityId);
         this.playArrowKillSound(var2.entityId, var2.targetWasPlayer);
      }
   }

   record ProjectileImpactKey(int projectileId, int targetEntityId) {
   }

   static final class ProjectileKillMatcher {
      static boolean belongsToResolvedTarget(CombatSoundHandler.ProjectileImpactKey var0, int var1, int var2) {
         return ProjectileKillTracker.belongsToResolvedTarget(var0.targetEntityId(), var0.projectileId(), var1, var2);
      }

      static boolean belongsToProjectile(CombatSoundHandler.ProjectileImpactKey var0, int var1) {
         return ProjectileKillTracker.belongsToProjectile(var0.projectileId(), var1);
      }

      static boolean matches(int var0, int var1, boolean var2) {
         return ProjectileKillTracker.matches(var0, var1, var2);
      }

      private ProjectileKillMatcher() {
      }

      static boolean requiresProximity(int var0) {
         return ProjectileKillTracker.requiresProximity(var0);
      }

      static boolean isSupersededByDamage(CombatSoundHandler.ProjectileImpactKey var0, int var1, int var2, boolean var3) {
         return ProjectileKillTracker.isSupersededByDamage(var0.projectileId(), var0.targetEntityId(), var1, var2, var3);
      }

      static boolean supersessionBlocksImpact(boolean var0) {
         return ProjectileKillTracker.supersessionBlocksImpact(var0);
      }
   }
}
