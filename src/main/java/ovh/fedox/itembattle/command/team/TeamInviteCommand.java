package ovh.fedox.itembattle.command.team;


import org.bukkit.entity.Player;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.command.SimpleCommandGroup;
import org.mineacademy.fo.command.SimpleSubCommand;
import org.mineacademy.fo.model.SimpleComponent;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.config.settings.impl.TeamSizeSetting;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.util.SoundUtil;

/**
 * TeamInviteCommand.java - Invite other player's to your team
 * <p>
 * Created on 3/19/2025 at 8:33 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TeamInviteCommand extends SimpleSubCommand {

	/**
	 * Constructs a new TeamInviteCommand with a parent command group.
	 *
	 * @param parent The parent command group
	 */
	public TeamInviteCommand(SimpleCommandGroup parent) {
		super(parent, "invite");
		setPermission(null);

		setUsage("<player>");
		setDescription("Lade einen Spieler in dein Team ein");
		setMinArguments(1);
	}

	/**
	 * Overrides the {@link SimpleSubCommand#onCommand()} method to invite a player to the team.
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		final Player player = getPlayer();
		final Teams.Team team = Teams.getInstance().fromPlayer(player.getUniqueId());

		if (team == null || team.isDefaultTeam()) {
			tellError("Du bist in keinem Team.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
			return;
		}

		int maxTeamSize = (int) GameSettings.getInstance().getSetting(TeamSizeSetting.class).getValue();

		if (team.getMembers().size() >= maxTeamSize) {
			tellError("Dein Team ist bereits voll.");
			tellInfo("Du kannst maximal " + maxTeamSize + " Spieler in deinem Team haben.");
			tellInfo("Nutze /team kick <player> um einen Spieler aus deinem Team zu entfernen.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
			return;
		}

		final Player target = findPlayer(args[0]);

		if (target == null) {
			return;
		}

		if (target == player) {
			tellError("Du kannst dich nicht selbst in dein Team einladen.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
			return;
		}

		Teams.getTeamInvites().put(target.getUniqueId(), player.getUniqueId());
		tellInfo("Du hast " + target.getName() + " in dein Team eingeladen.");
		SoundUtil.playSound(player, SoundUtil.SoundType.SUCCESS);

		Messenger.info(target, "Du wurdest in das Team von " + player.getName() + " eingeladen.");
		Messenger.info(target, "Nehme die Einladung an mit /team accept " + player.getName());
		SimpleComponent.of("<center> &a&l&nKlicke hier um die Einladung anzunehmen&r")
				.onClickRunCmd("/team accept " + player.getName())
				.send(target);

		SoundUtil.playSound(target, SoundUtil.SoundType.INFO);
	}
}
