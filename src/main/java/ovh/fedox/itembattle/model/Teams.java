package ovh.fedox.itembattle.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import ovh.fedox.itembattle.ItemBattleBlacklist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/**
 * Team.java - Team Management for the game
 * <p>
 * Created on 3/18/2025 at 1:29 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@Getter
public class Teams {

	@Getter
	private static final List<Team> teams = new ArrayList<>();
	@Getter
	private static final HashMap<UUID, String> playerTeams = new HashMap<>();
	@Getter
	private static final HashMap<UUID, UUID> teamInvites = new HashMap<>();
	private static Teams instance;

	/**
	 * Get the instance of the Teams class
	 *
	 * @return the instance
	 */
	public static Teams getInstance() {
		if (instance == null) {
			instance = new Teams();
		}
		return instance;
	}

	/**
	 * Get the {@link Team} by the player
	 *
	 * @param player The player to get the team from
	 * @return The team the player is in
	 */
	public Team fromPlayer(UUID player) {
		return playerTeams.containsKey(player) ? teams.stream().filter(team -> team.getIdentifier().equals(playerTeams.get(player))).findFirst().orElse(null) : null;
	}

	/**
	 * Creates a default team by the player. {@link Team#createTeam(OfflinePlayer)}
	 *
	 * @param player The player to create the team for
	 */
	public void createDefaultTeam(Player player) {
		createTeam(player);
	}

	/**
	 * Creates a default team by the player. {@link Team#createTeam(OfflinePlayer)}
	 *
	 * @param player The player to create the team for
	 */
	public void createDefaultTeam(OfflinePlayer player) {
		createTeam(player);
	}

	/**
	 * Creates a team by the player. {@link Team#createTeam(OfflinePlayer)}
	 *
	 * @param player The player to create the team for
	 */
	private void createTeam(OfflinePlayer player) {
		Team team = new Team(player.getName().toLowerCase(), true, player.getName(), player.getUniqueId(), new ArrayList<>(), ItemBattleBlacklist.getRandomItem(), 0, 0);
		team.addMember(player.getUniqueId());
		teams.add(team);
		playerTeams.put(player.getUniqueId(), team.getIdentifier());
	}

	@Getter
	@Setter
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Team {
		private String identifier;
		private boolean isDefaultTeam;

		private String name;
		private UUID leader;
		private List<UUID> members = new ArrayList<>();
		private Material itemToCollect;
		private int collectedItems;
		private int usedJokers;

		/**
		 * Add a member to the team
		 *
		 * @param member The member to add. {@link UUID}
		 */
		public void addMember(UUID member) {
			members.add(member);
		}

		/**
		 * Remove a member from the team
		 *
		 * @param member The member to remove. {@link UUID}
		 */
		public void removeMember(UUID member) {
			members.remove(member);
		}

		/**
		 * Check if the team has a member
		 *
		 * @param member The member to check. {@link UUID}
		 * @return true if the team has the member
		 */
		public boolean isMember(UUID member) {
			return members.contains(member);
		}

		/**
		 * Check if the team has a leader
		 *
		 * @param member The member to check. {@link UUID}
		 * @return true if the team has the leader
		 */
		public boolean isLeader(UUID member) {
			return leader.equals(member);
		}

		/**
		 * Generate a new item for the team to collect
		 */
		public void generateNewItem() {
			itemToCollect = ItemBattleBlacklist.getRandomItem();
		}
	}

}
