package ovh.fedox.itembattle;


import lombok.experimental.UtilityClass;
import org.bukkit.Material;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * ItemBattleBlacklist.java - Blacklist for items that should not be used in the game
 * <p>
 * Created on 3/19/2025 at 2:14 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@UtilityClass
public class ItemBattleBlacklist {
	private static final Set<Material> blacklistedItems = new HashSet<>();

	static {
		// Unavailable Items
		addAll(
				Material.AIR, Material.BEDROCK, Material.BARRIER, Material.COMMAND_BLOCK,
				Material.STRUCTURE_BLOCK, Material.JIGSAW, Material.LIGHT, Material.DEBUG_STICK,
				Material.KNOWLEDGE_BOOK, Material.CHAIN_COMMAND_BLOCK, Material.REPEATING_COMMAND_BLOCK,
				Material.COMMAND_BLOCK_MINECART, Material.STRUCTURE_VOID, Material.PAINTING
		);

		// Dragon-Items
		addAll(Material.DRAGON_EGG, Material.DRAGON_BREATH, Material.DRAGON_HEAD);

		// Shulker-Boxes
		for (Material mat : Material.values()) {
			if (mat.name().endsWith("_SHULKER_BOX")) {
				blacklistedItems.add(mat);
			}
		}

		// Different Items
		addAll(
				Material.PURPUR_BLOCK, Material.PURPUR_PILLAR, Material.PURPUR_STAIRS, Material.PURPUR_SLAB,
				Material.ENCHANTED_GOLDEN_APPLE, Material.POTION, Material.SPLASH_POTION, Material.LINGERING_POTION,
				Material.REINFORCED_DEEPSLATE, Material.NETHERITE_BLOCK, Material.ELYTRA, Material.FIREWORK_ROCKET,
				Material.WHITE_BUNDLE, Material.GRAY_BUNDLE, Material.LIGHT_GRAY_BUNDLE, Material.BLACK_BUNDLE,
				Material.BROWN_BUNDLE, Material.RED_BUNDLE, Material.ORANGE_BUNDLE, Material.YELLOW_BUNDLE,
				Material.LIME_BUNDLE, Material.GREEN_BUNDLE, Material.CYAN_BUNDLE, Material.LIGHT_BLUE_BUNDLE,
				Material.BLUE_BUNDLE, Material.PURPLE_BUNDLE, Material.MAGENTA_BUNDLE, Material.PINK_BUNDLE,
				Material.PETRIFIED_OAK_SLAB, Material.AMETHYST_CLUSTER, Material.BUDDING_AMETHYST,
				Material.FARMLAND, Material.DIRT_PATH, Material.MYCELIUM, Material.PODZOL, Material.GRASS_BLOCK,
				Material.ICE, Material.CRIMSON_NYLIUM, Material.WARPED_NYLIUM, Material.CAVE_AIR, Material.VOID_AIR,
				Material.BROWN_MUSHROOM_BLOCK, Material.RED_MUSHROOM_BLOCK, Material.TALL_GRASS, Material.TALL_SEAGRASS,
				Material.WITHER_ROSE, Material.LARGE_FERN, Material.PITCHER_PLANT, Material.PITCHER_POD,
				Material.TORCHFLOWER_SEEDS, Material.TORCHFLOWER_CROP, Material.SMALL_DRIPLEAF, Material.BIG_DRIPLEAF,
				Material.BIG_DRIPLEAF_STEM, Material.CHORUS_FLOWER, Material.CHORUS_PLANT, Material.CHORUS_FRUIT,
				Material.TURTLE_EGG, Material.FROGSPAWN, Material.SPAWNER, Material.TUBE_CORAL_BLOCK,
				Material.BUBBLE_CORAL_BLOCK, Material.BRAIN_CORAL_BLOCK, Material.FIRE_CORAL_BLOCK, Material.HORN_CORAL_BLOCK,
				Material.TUBE_CORAL, Material.BUBBLE_CORAL, Material.BRAIN_CORAL, Material.FIRE_CORAL, Material.HORN_CORAL,
				Material.TUBE_CORAL_FAN, Material.BUBBLE_CORAL_FAN, Material.BRAIN_CORAL_FAN, Material.FIRE_CORAL_FAN,
				Material.HORN_CORAL_FAN, Material.BEE_NEST, Material.HONEYCOMB_BLOCK, Material.SLIME_BLOCK,
				Material.HONEY_BLOCK, Material.OCHRE_FROGLIGHT, Material.PEARLESCENT_FROGLIGHT, Material.VERDANT_FROGLIGHT,
				Material.SCULK, Material.SCULK_CATALYST, Material.SCULK_SHRIEKER, Material.END_ROD, Material.SEA_LANTERN,
				Material.END_CRYSTAL, Material.BELL, Material.BEACON, Material.CONDUIT, Material.LODESTONE,
				Material.SUSPICIOUS_GRAVEL, Material.SUSPICIOUS_SAND, Material.ENDER_CHEST, Material.RESPAWN_ANCHOR,
				Material.OMINOUS_TRIAL_KEY, Material.OMINOUS_BOTTLE, Material.SKELETON_SKULL, Material.WITHER_SKELETON_SKULL,
				Material.PLAYER_HEAD, Material.ZOMBIE_HEAD, Material.CREEPER_HEAD, Material.PIGLIN_HEAD, Material.END_PORTAL_FRAME,
				Material.END_PORTAL, Material.VAULT, Material.CALIBRATED_SCULK_SENSOR, Material.STICKY_PISTON,
				Material.RECOVERY_COMPASS, Material.WIND_CHARGE, Material.GOAT_HORN, Material.MACE,
				Material.TOTEM_OF_UNDYING, Material.TIPPED_ARROW, Material.HEART_OF_THE_SEA, Material.BREEZE_ROD,
				Material.HEAVY_CORE, Material.NETHER_STAR, Material.SHULKER_SHELL, Material.POPPED_CHORUS_FRUIT,
				Material.ECHO_SHARD, Material.DISC_FRAGMENT_5, Material.TURTLE_HELMET, Material.ARMADILLO_SCUTE,
				Material.TURTLE_SCUTE, Material.NETHERITE_UPGRADE_SMITHING_TEMPLATE, Material.EXPERIENCE_BOTTLE,
				Material.TRIAL_SPAWNER, Material.CREAKING_HEART
		);
	}

	/**
	 * Adds all given materials to the blacklist.
	 */
	private static void addAll(Material... materials) {
		Collections.addAll(blacklistedItems, materials);
	}

	/**
	 * Checks if the given material is blacklisted.
	 *
	 * @param material the material to check
	 * @return true, if the material is blacklisted, otherwise false
	 */
	public static boolean isBlacklisted(Material material) {
		String matName = material.name();

		return blacklistedItems.contains(material) ||
				!material.isItem() ||
				matName.startsWith("MUSIC_DISC") || matName.startsWith("INFESTED") ||
				matName.startsWith("LEGACY_") || matName.startsWith("END_STONE") ||
				matName.endsWith("_SPAWN_EGG") || matName.startsWith("CHAINMAIL_") ||
				matName.endsWith("_TEMPLATE") || matName.endsWith("AMETHYST_BUD") ||
				matName.startsWith("WEATHERED") || matName.startsWith("OXIDIZED") ||
				matName.startsWith("WAXED_OXIDIZED") || matName.startsWith("WAXED_WEATHERED") ||
				matName.endsWith("_ICE") || matName.endsWith("_ORE") ||
				matName.endsWith("BANNER_PATTERN") || matName.endsWith("POTTERY_SHERD") ||
				matName.endsWith("ARMOR_TRIM_SMITHING_TEMPLATE") || matName.startsWith("POTTED_") || matName.contains("WALL_") || matName.contains("_CANDLE_CAKE");
	}

	/**
	 * Returns a random item that is not blacklisted.
	 *
	 * @return a random item
	 */
	public static Material getRandomItem() {
		Material randomMaterial;
		do {
			randomMaterial = Material.values()[(int) (Math.random() * Material.values().length)];
		} while (isBlacklisted(randomMaterial));
		return randomMaterial;
	}
}
