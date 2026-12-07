package com.biochemtechcoder.spawncraft;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public class MobEggDrops {
 // Mobs missing from the table (e.g. added in future updates) use this chance.
 private static final double DEFAULT_CHANCE = 0.125;

 // Mobs that never drop an egg (id without the "minecraft:" prefix)
 private static final Set<String> SKIPPED = Set.of("ender_dragon", "wither");

 private static final Map<String, Double> CHANCES = new HashMap<>();

 static {
  // Easy: common mobs
  tier(0.125, "zombie", "skeleton", "spider", "cave_spider", "creeper", "zombie_villager",
    "husk", "drowned", "stray", "slime", "pig", "cow", "sheep", "chicken", "squid",
    "glow_squid", "cod", "salmon", "tropical_fish", "pufferfish", "rabbit", "bat",
    "zombified_piglin", "silverfish", "horse", "donkey", "mule", "zombie_horse",
    "skeleton_horse", "cat", "ocelot", "wolf", "fox", "parrot", "llama", "trader_llama",
    "turtle", "dolphin", "tadpole", "frog", "mooshroom", "bee", "polar_bear", "goat",
    "panda", "camel", "camel_husk", "villager", "wandering_trader", "nautilus",
    "zombie_nautilus", "parched", "axolotl");

  // Medium: less common or dangerous mobs
  tier(0.25, "enderman", "witch", "blaze", "ghast", "magma_cube", "phantom", "piglin",
    "hoglin", "vindicator", "pillager", "guardian", "wither_skeleton", "shulker",
    "bogged", "breeze", "endermite", "vex", "strider", "iron_golem", "snow_golem",
    "copper_golem", "allay", "armadillo", "sniffer", "sulfur_cube");

  // Hard: rare or difficult to kill
  tier(0.50, "evoker", "ravager", "piglin_brute", "elder_guardian", "zoglin", "creaking",
    "happy_ghast");

  // Hardest
  tier(1.0, "warden");
 }

 private static void tier(double chance, String... mobs) {
  for (String mob : mobs) {
   CHANCES.put(mob, chance);
  }
 }

 private static final ResourceKey<Enchantment> MOB_MAKER = ResourceKey.create(
   Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(SpawnCraft.MOD_ID, "mob_maker"));

 public static void register() {
  ServerLivingEntityEvents.AFTER_DEATH.register(MobEggDrops::onDeath);
 }

 private static void onDeath(LivingEntity entity, DamageSource source) {
  if (!(entity.level() instanceof ServerLevel level)) {
   return;
  }

  ItemStack weapon = source.getWeaponItem();
  if (weapon == null || weapon.isEmpty()) {
   return;
  }

  Holder<Enchantment> enchantment = level.registryAccess()
    .lookupOrThrow(Registries.ENCHANTMENT)
    .getOrThrow(MOB_MAKER);
  if (EnchantmentHelper.getItemEnchantmentLevel(enchantment, weapon) <= 0) {
   return;
  }

  EntityType<?> type = entity.getType();
  String name = BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath();
  if (SKIPPED.contains(name)) {
   return;
  }

  Optional<Holder<Item>> egg = SpawnEggItem.byId(type);
  if (egg.isEmpty()) {
   return;
  }

  double chance = CHANCES.getOrDefault(name, DEFAULT_CHANCE);
  if (level.getRandom().nextDouble() < chance) {
   entity.spawnAtLocation(level, new ItemStack(egg.get()));
  }
 }
}
