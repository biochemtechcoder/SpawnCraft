package com.biochemtechcoder.spawncraft;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SpawnCraft implements ModInitializer {
 public static final String MOD_ID = "spawncraft";
 public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

 @Override
 public void onInitialize() {
  MobEggDrops.register();
  SpawnerPickup.register();
  LOGGER.info("SpawnCraft loaded");
 }
}
