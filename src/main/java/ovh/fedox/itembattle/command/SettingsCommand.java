package ovh.fedox.itembattle.command;


import org.bukkit.entity.Player;
import org.mineacademy.fo.annotation.AutoRegister;
import org.mineacademy.fo.command.SimpleCommand;
import ovh.fedox.itembattle.menu.SettingsMenu;

/**
 * SettingsCommand.java - Command to open the settings menu
 * <p>
 * Created on 3/17/2025 at 2:17 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class SettingsCommand extends SimpleCommand {

	/**
	 * Constructs a new SettingsCommand with the command name "settings"
	 */
	public SettingsCommand() {
		super("settings");
	}

	/**
	 * Overrides the {@link SimpleCommand#onCommand()} method to open the settings menu
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		Player player = getPlayer();
		new SettingsMenu(player).displayTo(player);
	}
}
