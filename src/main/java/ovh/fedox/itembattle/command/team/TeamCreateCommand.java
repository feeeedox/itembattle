package ovh.fedox.itembattle.command.team;


import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.mineacademy.fo.command.SimpleCommandGroup;
import org.mineacademy.fo.command.SimpleSubCommand;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.config.settings.impl.TeamSetting;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.util.SoundUtil;

import static org.mineacademy.fo.Common.joinRange;

/**
 * TeamCreateCommand.java - Command to create a new team
 * <p>
 * Created on 3/18/2025 at 1:40 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TeamCreateCommand extends SimpleSubCommand {

	/**
	 * Constructs a new TeamCreateCommand with a parent command group.
	 *
	 * @param parent The parent command group
	 */
	public TeamCreateCommand(SimpleCommandGroup parent) {
		super(parent, "create");
		setPermission(null);

		setUsage("<name>");
		setDescription("Erstelle ein neues Team");
		setMinArguments(1);
	}

	/**
	 * Overrides the {@link SimpleSubCommand#onCommand()} method to create a new team.
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		final Player player = getPlayer();
		final String name = joinRange(0, args.length, args);

		final boolean teamsEnabled = (boolean) GameSettings.getInstance().getSetting(TeamSetting.class).getValue();

		if (!teamsEnabled) {
			tellError("Teams sind deaktiviert.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
			return;
		}

		if (name.length() > 16) {
			tellError("Der Name darf nicht länger als 16 Zeichen sein.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
			return;
		}

		if (Teams.getTeams().stream().anyMatch(team -> team.getName().equalsIgnoreCase(name))) {
			tellError("Ein Team mit diesem Namen existiert bereits.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
			return;
		}

		Teams.Team teamFromPlayer = Teams.getInstance().fromPlayer(player.getUniqueId());

		if (teamFromPlayer != null) {
			if (!teamFromPlayer.isDefaultTeam()) {
				tellError("Du bist bereits in einem Team.");
				tellInfo("Verlasse dein aktuelles Team mit /team leave.");
				SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
				return;
			}

			int alreadyUsedJokers = teamFromPlayer.getUsedJokers();
			Material currentCollectableItem = teamFromPlayer.getItemToCollect();
			int points = teamFromPlayer.getCollectedItems();

			teamFromPlayer.removeMember(player.getUniqueId());
			Teams.getTeams().remove(teamFromPlayer);
			Teams.getPlayerTeams().remove(player.getUniqueId());

			String teamIdentifier = name.toLowerCase().replace(" ", "_");
			Teams.Team team = new Teams.Team();
			team.setName(name);
			team.setDefaultTeam(false);
			team.setLeader(player.getUniqueId());
			team.setIdentifier(teamIdentifier);
			team.setCollectedItems(points);
			team.setUsedJokers(alreadyUsedJokers);
			team.setItemToCollect(currentCollectableItem);
			team.setLeader(player.getUniqueId());

			team.addMember(player.getUniqueId());
			Teams.getTeams().add(team);
			Teams.getPlayerTeams().put(player.getUniqueId(), teamIdentifier);

			tellSuccess("Das Team " + name + " wurde erfolgreich erstellt.");
			SoundUtil.playSound(player, SoundUtil.SoundType.SUCCESS);
		}
	}
}
