package ovh.fedox.itembattle.command.team;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.command.SimpleCommandGroup;
import org.mineacademy.fo.command.SimpleSubCommand;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.config.settings.impl.TeamSizeSetting;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.util.JokerUtil;
import ovh.fedox.itembattle.util.SoundUtil;

/**
 * TeamAcceptCommand.java - Accept a team invitation
 * <p>
 * Created on 3/19/2025 at 8:33 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TeamAcceptCommand extends SimpleSubCommand {

	/**
	 * Constructs a new TeamAcceptCommand with the given parent command group.
	 *
	 * @param parent The parent command group
	 */
	public TeamAcceptCommand(SimpleCommandGroup parent) {
		super(parent, "accept");
		setPermission(null);

		setUsage("<player>");
		setDescription("Nehme eine Einladung in ein Team an");
		setMinArguments(1);
	}

	/**
	 * Overrides the {@link SimpleSubCommand#onCommand()} method to accept a team invitation.
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		final Player player = getPlayer();
		final Player target = findPlayer(args[0]);

		if (target == null) {
			tellError("Der Spieler ist nicht online.");
			return;
		}

		if (Teams.getTeamInvites().containsKey(player.getUniqueId()) && Teams.getTeamInvites().containsValue(target.getUniqueId())) {

			Teams.Team team = Teams.getInstance().fromPlayer(target.getUniqueId());
			Teams.Team teamFromPlayer = Teams.getInstance().fromPlayer(player.getUniqueId());

			if (teamFromPlayer != null) {

				if (teamFromPlayer.isDefaultTeam()) {
					teamFromPlayer.removeMember(player.getUniqueId());
					Teams.getTeamInvites().remove(target.getUniqueId());
					Teams.getTeams().remove(teamFromPlayer);
					Teams.getPlayerTeams().remove(player.getUniqueId());

					int maxTeamSize = (int) GameSettings.getInstance().getSetting(TeamSizeSetting.class).getValue();
					if (team.getMembers().size() >= maxTeamSize) {
						tellError("Das Team ist bereits voll.");
						tellInfo("Das Team kann maximal " + maxTeamSize + " Spieler haben.");
						SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
						return;
					}

					team.addMember(player.getUniqueId());
					Teams.getTeamInvites().remove(player.getUniqueId());
					tellSuccess("Du bist dem Team von " + target.getName() + " beigetreten.");
					Teams.getPlayerTeams().put(player.getUniqueId(), team.getIdentifier());

					JokerUtil.resetJoker(player);

					team.getMembers().forEach(member -> {
						final Player teamMember = Bukkit.getPlayer(member);
						Messenger.info(teamMember, player.getName() + " ist dem Team beigetreten.");
					});
				} else {
					tellError("Du bist bereits in einem Team.");
					tellInfo("Verlasse dein aktuelles Team mit /team leave.");
					SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
				}
			}
		} else {
			tellError("Du hast keine Einladung von diesem Spieler.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
		}

	}
}