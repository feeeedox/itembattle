package ovh.fedox.itembattle.command.team;


import org.bukkit.entity.Player;
import org.mineacademy.fo.command.SimpleCommandGroup;
import org.mineacademy.fo.command.SimpleSubCommand;
import ovh.fedox.itembattle.menu.TeamsMenu;

/**
 * TeamListCommand.java - Command to list all teams
 * <p>
 * Created on 3/18/2025 at 1:40 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TeamListCommand extends SimpleSubCommand {

	/**
	 * Constructs a new TeamListCommand with a parent command group.
	 *
	 * @param parent The parent command group
	 */
	public TeamListCommand(SimpleCommandGroup parent) {
		super(parent, "list");
		setPermission(null);

		setDescription("Bekomme eine Liste mit allen Teams");
	}

	/**
	 * Overrides the {@link SimpleSubCommand#onCommand()} method to display the teams menu to the player.
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		final Player player = getPlayer();
		new TeamsMenu().displayTo(player);
	}
}
