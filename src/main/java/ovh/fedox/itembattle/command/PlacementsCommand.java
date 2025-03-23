package ovh.fedox.itembattle.command;


import org.bukkit.entity.Player;
import org.mineacademy.fo.annotation.AutoRegister;
import org.mineacademy.fo.command.SimpleCommand;
import ovh.fedox.itembattle.menu.PlacementsMenu;

/**
 * PlacementsCommand.java - Command to show the placements
 * <p>
 * Created on 3/23/2025 at 4:19 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class PlacementsCommand extends SimpleCommand {

	/**
	 * Construcs a new PlacementsCommand
	 */
	public PlacementsCommand() {
		super("placements");

		setPermission("itembattle.command.placements");
		setDescription("Zeige die Platzierungen an");
	}

	/**
	 * Overrides the {@link SimpleCommand#onCommand()} method to show the placements menu
	 */
	@Override
	protected void onCommand() {
		checkConsole();
		final Player player = getPlayer();

		new PlacementsMenu(player).displayTo(player);
	}

}
