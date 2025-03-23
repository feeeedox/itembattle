package ovh.fedox.itembattle.command.team;


import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.mineacademy.fo.command.SimpleCommandGroup;
import org.mineacademy.fo.command.SimpleSubCommand;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.util.SoundUtil;

/**
 * TeamInfoCommand.java - Command to get information about the team the player is in
 * <p>
 * Created on 3/19/2025 at 8:33 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TeamInfoCommand extends SimpleSubCommand {

	/**
	 * Constructs a new TeamInfoCommand with the given parent
	 *
	 * @param parent The parent command group
	 */
	public TeamInfoCommand(SimpleCommandGroup parent) {
		super(parent, "info");
		setPermission(null);
		setDescription("Bekomme Informationen über dein Team");
	}

	/**
	 * Overrides the {@link SimpleSubCommand#onCommand()} method to get information about the team the player is in.
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		final Player player = getPlayer();
		final Teams.Team team = Teams.getInstance().fromPlayer(player.getUniqueId());

		if (team == null) {
			tellError("Du bist in keinem Team.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
			return;
		}

		tellInfo("Team: " + team.getName());
		tellInfo("Mitglieder: " + team.getMembers().size());
		tellInfo("Leader: " + Bukkit.getOfflinePlayer(team.getLeader()).getName());
		tellInfo("Punkte: " + team.getCollectedItems());
		tellInfo("Derzeitiges Item: " + team.getItemToCollect());
		tellInfo("Genutzte Joker: " + team.getUsedJokers());
		team.getMembers().forEach(member -> {
			tellInfo("Mitglied: " + Bukkit.getOfflinePlayer(member).getName());
		});
	}
}
