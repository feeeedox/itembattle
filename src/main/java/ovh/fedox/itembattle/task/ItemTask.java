package ovh.fedox.itembattle.task;


import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.model.SimpleRunnable;
import org.mineacademy.fo.remain.CompSound;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.ItemBattleBlacklist;
import ovh.fedox.itembattle.model.Teams;

/**
 * ItemTask.java - The  task for handling item stuff
 * <p>
 * Created on 3/19/2025 at 2:18 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class ItemTask extends SimpleRunnable {

	@Getter
	private static final ItemTask instance = new ItemTask();

	/**
	 * The run method of the task {@link SimpleRunnable#run()}
	 */
	@Override
	public void run() {
		if (TimerTask.isGameRunning()) {
			checkInventories();
		}
	}

	/**
	 * Check the inventories of the players for the right items
	 */
	private void checkInventories() {
		Remain.getOnlinePlayers().forEach(player -> {
			Teams.Team team = Teams.getInstance().fromPlayer(player.getUniqueId());

			if (team == null) return;

			if (player.getInventory().contains(team.getItemToCollect())) {
				team.setCollectedItems(team.getCollectedItems() + 1);

				Remain.takeItemOnePiece(player, ItemStack.of(team.getItemToCollect()));

				team.getMembers().forEach(member -> {
					Player memberPlayer = Bukkit.getPlayer(member);

					if (memberPlayer != null && memberPlayer.isOnline()) {
						CompSound.ENTITY_PLAYER_LEVELUP.play(memberPlayer);
						memberPlayer.sendMessage("");
						Messenger.success(memberPlayer, player.getName() + " hat ein Item gefunden!");
						Messenger.info(memberPlayer, "Neuer Punktestand: " + team.getCollectedItems());
						memberPlayer.sendMessage("");
					}
				});

				team.setItemToCollect(ItemBattleBlacklist.getRandomItem());
			}
		});
	}


}
