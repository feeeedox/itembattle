package ovh.fedox.itembattle.command.team;


import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.command.SimpleCommandGroup;
import org.mineacademy.fo.command.SimpleSubCommand;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.util.SoundUtil;

/**
 * TeamKickCommand.java - Command to kick a player from your team
 * <p>
 * Created on 3/20/2025 at 11:50 AM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TeamKickCommand extends SimpleSubCommand {

	/**
	 * Constructs a new TeamKickCommand with the given parent command group.
	 *
	 * @param parent The parent command group
	 */
	public TeamKickCommand(SimpleCommandGroup parent) {
		super(parent, "kick");
		setPermission(null);

		setDescription("Kicke einen Spieler aus deinem Team");
		setUsage("<player>");
		setMinArguments(1);
	}

	/**
	 * Kicks a player from the team of the command sender.
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		final Player player = getPlayer();

		final Teams.Team team = Teams.getInstance().fromPlayer(player.getUniqueId());

		if (team == null || team.isDefaultTeam()) {
			tellError("Du bist in keinem Team.");
			return;
		}

		if (!team.isLeader(player.getUniqueId())) {
			tellError("Nur der Teamleiter kann Spieler kicken.");
			return;
		}

		findOfflinePlayer(args[0], (offlinePlayer -> {
			if (offlinePlayer == player) {
				tellError("Du kannst dich nicht selbst aus deinem Team kicken.");
				return;
			}

			Teams.Team targetTeam = Teams.getInstance().fromPlayer(offlinePlayer.getUniqueId());

			if (targetTeam == null || targetTeam != team) {
				tellError("Der Spieler ist nicht in deinem Team.");
				return;
			}

			team.removeMember(offlinePlayer.getUniqueId());
			Teams.getPlayerTeams().remove(offlinePlayer.getUniqueId());

			if (offlinePlayer.isOnline()) {
				Teams.getInstance().createDefaultTeam(offlinePlayer);
				Messenger.warn(offlinePlayer.getPlayer(), "Du wurdest aus dem Team " + team.getName() + " entfernt.");
				SoundUtil.playSound(offlinePlayer.getPlayer(), SoundUtil.SoundType.WARNING);
			}

			Messenger.success(player, "Der Spieler " + offlinePlayer.getName() + " wurde aus deinem Team entfernt.");

			team.getMembers().forEach(member -> {
				Player onlineMember = Bukkit.getPlayer(member);

				if (onlineMember != null) {
					Messenger.warn(onlineMember, "Der Spieler " + offlinePlayer.getName() + " wurde aus dem Team entfernt.");
					SoundUtil.playSound(onlineMember, SoundUtil.SoundType.WARNING);
				}
			});
		}));
	}

}
