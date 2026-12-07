package com.biochemtechcoder.spawncraft;

import java.util.Optional;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SpawnerPickup {
 private static final ResourceKey<Enchantment> MOB_MAKER = ResourceKey.create(
   Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(SpawnCraft.MOD_ID, "mob_maker"));

 public static void register() {
  PlayerBlockBreakEvents.AFTER.register(SpawnerPickup::onBreak);
 }

 private static void onBreak(Level world, Player player, BlockPos pos, BlockState state, BlockEntity blockEntity) {
  if (!(world instanceof ServerLevel level)) {
   return;
  }
  if (!state.is(Blocks.SPAWNER) || !(blockEntity instanceof SpawnerBlockEntity spawner)) {
   return;
  }
  if (player.isCreative()) {
   return;
  }

  ItemStack tool = player.getMainHandItem();
  if (tool.isEmpty()) {
   return;
  }

  // Both enchantments are required: Silk Touch and Mob Maker
  var enchantments = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
  Holder<Enchantment> silkTouch = enchantments.getOrThrow(Enchantments.SILK_TOUCH);
  Holder<Enchantment> mobMaker = enchantments.getOrThrow(MOB_MAKER);
  if (EnchantmentHelper.getItemEnchantmentLevel(silkTouch, tool) <= 0
    || EnchantmentHelper.getItemEnchantmentLevel(mobMaker, tool) <= 0) {
   return;
  }

  // An empty spawner always drops
  Block.popResource(level, pos, new ItemStack(Items.SPAWNER));

  // The spawn egg of the mob inside (if that mob has one)
  Entity display = spawner.getSpawner().getOrCreateDisplayEntity(level, pos);
  if (display == null) {
   return;
  }
  Optional<Holder<Item>> egg = SpawnEggItem.byId(display.getType());
  egg.ifPresent(holder -> Block.popResource(level, pos, new ItemStack(holder)));
 }
}
