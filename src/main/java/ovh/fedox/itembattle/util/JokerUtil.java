package ovh.fedox.itembattle.util;


import lombok.experimental.UtilityClass;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.menu.model.ItemCreator;
import org.mineacademy.fo.remain.CompMaterial;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.config.settings.impl.GetItemFromJokerSetting;
import ovh.fedox.itembattle.config.settings.impl.JokerSetting;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.task.TimerTask;

import java.util.Map;

/**
 * JokerUtil.java - Joker utilities
 * <p>
 * Created on 3/20/2025 at 4:49 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@UtilityClass
public class JokerUtil {

	/**
	 * Creates an item representing a joker
	 *
	 * @param amount the amount of jokers
	 * @return the joker item
	 */
	public static ItemStack createJoker(int amount) {
		return ItemCreator.of(CompMaterial.BARRIER)
				.name("&aJoker")
				.amount(amount)
				.lore(
						"Rechtsklick um einen Joker zu verwenden",
						"um das derzeitige Item zu überspringen."
				)
				.glow(true)
				.make();
	}

	/**
	 * Resets the joker for the given player
	 *
	 * @param player the player
	 */
	public static void resetJoker(Player player) {
		player.getInventory().remove(CompMaterial.BARRIER.getMaterial());

		Teams.Team team = Teams.getInstance().fromPlayer(player.getUniqueId());

		int maxJokers = (int) GameSettings.getInstance().getSetting(JokerSetting.class).getValue();
		int usedJokers = team.getUsedJokers();

		if (usedJokers < maxJokers) {
			player.getInventory().addItem(createJoker(maxJokers - usedJokers));
		}
	}

	/**
	 * Uses a joker for the given player
	 *
	 * @param player the player
	 */
	public static void useJoker(Player player) {
		if (!TimerTask.isGameRunning())
			return;

		Teams.Team playersTeam = Teams.getInstance().fromPlayer(player.getUniqueId());
		int maxJokers = (int) GameSettings.getInstance().getSetting(JokerSetting.class).getValue();

		if (playersTeam == null) {
			return;
		}

		if (playersTeam.getUsedJokers() >= maxJokers) {
			return;
		}

		playersTeam.setUsedJokers(playersTeam.getUsedJokers() + 1);

		playersTeam.getMembers().forEach(uuid -> {
			Player member = Remain.getPlayerByUUID(uuid);

			consumeItem(member, 1, CompMaterial.BARRIER.getMaterial());
			SoundUtil.playSound(member, SoundUtil.SoundType.INFO);
			Messenger.info(member, "Der Spieler " + player.getName() + " hat einen Joker verwendet.");
		});

		boolean isGetItemFromJokerEnabled = (boolean) GameSettings.getInstance().getSetting(GetItemFromJokerSetting.class).getValue();

		if (isGetItemFromJokerEnabled) {
			ItemStack item = new ItemStack(playersTeam.getItemToCollect());
			if (player.getInventory().firstEmpty() == -1) {
				player.getWorld().dropItem(player.getLocation(), item);
			}
		}

		playersTeam.generateNewItem();

	}

	/**
	 * Consumes the given amount of the given material from the player's inventory
	 *
	 * @param player the player
	 * @param count  the amount to consume
	 * @param mat    the material to consume
	 */
	private void consumeItem(Player player, int count, Material mat) {
		Map<Integer, ? extends ItemStack> ammo = player.getInventory().all(mat);

		int found = 0;
		for (ItemStack stack : ammo.values())
			found += stack.getAmount();
		if (count > found)
			return;

		for (Integer index : ammo.keySet()) {
			ItemStack stack = ammo.get(index);

			int removed = Math.min(count, stack.getAmount());
			count -= removed;

			if (stack.getAmount() == removed)
				player.getInventory().setItem(index, null);
			else
				stack.setAmount(stack.getAmount() - removed);

			if (count <= 0)
				break;
		}

		player.updateInventory();
	}

}
