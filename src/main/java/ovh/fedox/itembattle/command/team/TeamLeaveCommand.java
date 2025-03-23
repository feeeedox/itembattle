package ovh.fedox.itembattle.command.team;


import org.bukkit.entity.Player;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.command.SimpleCommandGroup;
import org.mineacademy.fo.command.SimpleSubCommand;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.util.JokerUtil;
import ovh.fedox.itembattle.util.SoundUtil;

/**
 * TeamLeaveCommand.java - Command to leave the player's current team
 * <p>
 * Created on 3/23/2025 at 1:23 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TeamLeaveCommand extends SimpleSubCommand {

	/**
	 * Constructs a new TeamLeaveCommand with a parent command group.
	 *
	 * @param parent The parent command group
	 */
	public TeamLeaveCommand(SimpleCommandGroup parent) {
		super(parent, "leave");
		setPermission(null);

		setDescription("Verlasse dein aktuelles Team");
	}

	/**
	 * Overrides the {@link SimpleSubCommand#onCommand()} method to handle the leave team command.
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

		team.getMembers().forEach(member -> {
			Player memberPlayer = Remain.getPlayerByUUID(member);

			if (memberPlayer != null) {
				Messenger.info(memberPlayer, "Dein Teammitglied " + player.getName() + " hat das Team verlassen.");
				SoundUtil.playSound(memberPlayer, SoundUtil.SoundType.INFO);
			}
		});

		team.removeMember(player.getUniqueId());
		Teams.getPlayerTeams().remove(player.getUniqueId());

		Teams.getInstance().createDefaultTeam(player);
		tellSuccess("Du hast dein Team verlassen, und es wurde ein neues Standardteam für dich erstellt.");
		JokerUtil.resetJoker(player);
		SoundUtil.playSound(player, SoundUtil.SoundType.SUCCESS);
	}

}
