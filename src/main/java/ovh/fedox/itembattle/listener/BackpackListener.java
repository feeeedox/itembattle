package ovh.fedox.itembattle.listener;


import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.mineacademy.fo.annotation.AutoRegister;
import ovh.fedox.itembattle.model.TeamBackpack;

/**
 * BackpackListener.java - Listener for backpack-related events
 * <p>
 * Created on 3/23/2025 at 5:21 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class BackpackListener implements Listener {

	/**
	 * Check if a player closes the backpack
	 *
	 * @param event the inventory close event
	 */
	@EventHandler
	public void onInventoryClose(InventoryCloseEvent event) {
		if (event.getView().getTitle().startsWith("Team Backpack:")) {
			Player player = (Player) event.getPlayer();
			TeamBackpack.closeBackpack(player);
		}
	}

	/**
	 * Prevent players from taking the barrier item from the backpack
	 *
	 * @param event the inventory click event
	 */
	@EventHandler
	public void onInventoryClick(InventoryClickEvent event) {
		if (event.getView().getTitle().startsWith("Team Backpack:") && event.getCurrentItem().getType() == Material.BARRIER) {
			event.setCancelled(true);
		}
	}

	/**
	 * Close the backpack if a player quits
	 *
	 * @param event the player quit event
	 */
	@EventHandler
	public void onPlayerQuit(PlayerQuitEvent event) {
		Player player = event.getPlayer();
		if (TeamBackpack.isUsingBackpack(player.getUniqueId())) {
			TeamBackpack.closeBackpack(player);
		}
	}

}
