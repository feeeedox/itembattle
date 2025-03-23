package ovh.fedox.itembattle.model;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.*;

/**
 * TeamBackpack.java - Backpack system for teams
 * <p>
 * Created on 3/23/2025 at 5:18 PM
 */
public class TeamBackpack {

	private static final Map<String, Inventory> teamBackpacks = new HashMap<>();
	private static final Map<String, ItemStack[]> offlineBackpacks = new HashMap<>();
	private static final Set<UUID> activeUsers = new HashSet<>();
	private static final int BACKPACK_SIZE = 27;

	/**
	 * Opens the team backpack for a player if no other team member is using it
	 *
	 * @param player The player trying to access the backpack
	 * @return true if the backpack was opened, false if it's in use
	 */
	public static boolean openBackpack(Player player) {
		Teams.Team team = Teams.getInstance().fromPlayer(player.getUniqueId());
		if (team == null) return false;

		String teamId = team.getIdentifier();

		for (UUID memberId : team.getMembers()) {
			if (activeUsers.contains(memberId) && !memberId.equals(player.getUniqueId())) {
				return false;
			}
		}

		activeUsers.add(player.getUniqueId());

		if (!teamBackpacks.containsKey(teamId)) {
			if (offlineBackpacks.containsKey(teamId)) {
				Inventory backpack = Bukkit.createInventory(null, BACKPACK_SIZE, "Team Backpack: " + team.getName());
				backpack.setContents(offlineBackpacks.get(teamId));
				teamBackpacks.put(teamId, backpack);
				offlineBackpacks.remove(teamId);
			} else {
				Inventory backpack = Bukkit.createInventory(null, BACKPACK_SIZE, "Team Backpack: " + team.getName());
				teamBackpacks.put(teamId, backpack);
			}
		}

		player.openInventory(teamBackpacks.get(teamId));
		return true;
	}

	/**
	 * Closes the backpack for a player and releases the lock
	 *
	 * @param player The player who was using the backpack
	 */
	public static void closeBackpack(Player player) {
		activeUsers.remove(player.getUniqueId());
	}
	
	/**
	 * Checks if a player is currently using a backpack
	 *
	 * @param playerId The UUID of the player
	 * @return true if the player is using a backpack
	 */
	public static boolean isUsingBackpack(UUID playerId) {
		return activeUsers.contains(playerId);
	}
}

