package ovh.fedox.itembattle.command.timer;


import org.bukkit.ChatColor;
import org.mineacademy.fo.annotation.AutoRegister;
import org.mineacademy.fo.command.SimpleCommandGroup;

/**
 * TimerCommandGroup.java - Timer command group for managing the game timer
 * <p>
 * Created on 3/1/2025 at 1:46 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class TimerCommandGroup extends SimpleCommandGroup {

	/**
	 * Create a new timer command group
	 */
	public TimerCommandGroup() {
		super("timer|t");
	}

	/**
	 * Register the subcommands for the timer command group
	 */
	@Override
	protected void registerSubcommands() {
		registerSubcommand(new TimerStartCommand(this));
		registerSubcommand(new TimerPauseCommand(this));
		registerSubcommand(new TimerResumeCommand(this));
		registerSubcommand(new TimerResetCommand(this));
	}

	/**
	 * Get the theme for the timer command group
	 *
	 * @return the theme
	 */
	@Override
	protected ChatColor getTheme() {
		return ChatColor.GREEN;
	}

	/**
	 * Get the credits for the timer command group
	 *
	 * @return the credits
	 */
	@Override
	protected String getCredits() {
		return "&7Dieses Plugin wurde für &fzFlockii &7erstellt.";
	}
}
