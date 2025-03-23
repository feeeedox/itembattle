package ovh.fedox.itembattle.listener;


import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.mineacademy.fo.Common;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.annotation.AutoRegister;
import ovh.fedox.itembattle.task.TimerTask;

/**
 * BlockListener.java - The block listener for the itembattle
 * <p>
 * Created on 3/20/2025 at 5:02 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class BlockListener implements Listener {

	/**
	 * Handle block place event
	 *
	 * @param event the block place event
	 */
	@EventHandler
	public void onBlockPlace(BlockPlaceEvent event) {
		if (!TimerTask.isGameRunning() && !event.getPlayer().hasPermission("itembattle.admin")) {
			event.setCancelled(true);
		}

		if (event.getBlock().getType() == Material.BARRIER && !event.getPlayer().hasPermission("itembattle.admin")) {
			event.setCancelled(true);
		}
	}

	/**
	 * Handle block break event
	 *
	 * @param event the block break event
	 */
	@EventHandler
	public void onBlockBreak(BlockBreakEvent event) {
		if (!TimerTask.isGameRunning() && !event.getPlayer().hasPermission("itembattle.admin")) {
			event.setCancelled(true);
		}

		Player player = event.getPlayer();

		Location blockLoc = event.getBlock().getLocation();
		Location aboveLoc = blockLoc.clone().add(0, 1, 0);
		Location belowLoc = blockLoc.clone().subtract(0, 1, 0);

		for (Player nearbyPlayer : player.getWorld().getPlayers()) {
			if (nearbyPlayer.equals(player)) continue;

			Location playerLoc = nearbyPlayer.getLocation();

			if (isPlayerAtLocation(playerLoc, aboveLoc)) {
				event.setCancelled(true);
				player.sendMessage("§cDu kannst keinen Block abbauen, auf dem ein Spieler steht!");
				Common.log("Player " + player.getName() + " tried to break block under player " + nearbyPlayer.getName());
				Messenger.error(player, "Du kannst keinen Block abbauen, auf dem ein Spieler steht!");
				return;
			}

			if (isPlayerAtLocation(playerLoc, belowLoc)) {
				event.setCancelled(true);
				player.sendMessage("§cDu kannst keinen Block abbauen, unter dem ein Spieler steht!");
				Common.log("Player " + player.getName() + " tried to break block under player " + nearbyPlayer.getName());
				Messenger.error(player, "Du kannst keinen Block abbauen, unter dem ein Spieler steht!");
				return;
			}
		}
	}

	/**
	 * Check if a player is at a location
	 *
	 * @param playerLoc the player location
	 * @param checkLoc  the location to check
	 * @return true if the player is at the location
	 */
	private boolean isPlayerAtLocation(Location playerLoc, Location checkLoc) {
		return Math.floor(playerLoc.getX()) == Math.floor(checkLoc.getX()) &&
				Math.floor(playerLoc.getZ()) == Math.floor(checkLoc.getZ()) &&
				Math.floor(playerLoc.getY()) >= Math.floor(checkLoc.getY()) &&
				Math.floor(playerLoc.getY()) < Math.floor(checkLoc.getY()) + 1;
	}

}
