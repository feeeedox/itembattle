package ovh.fedox.itembattle.command.team;


import org.bukkit.ChatColor;
import org.mineacademy.fo.annotation.AutoRegister;
import org.mineacademy.fo.command.SimpleCommandGroup;

/**
 * TeamCommandGroup.java - Command group for team-related commands
 * <p>
 * Created on 3/18/2025 at 1:37 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class TeamCommandGroup extends SimpleCommandGroup {

	/**
	 * Constructs a new TeamCommandGroup with the name "team"
	 */
	public TeamCommandGroup() {
		super("team");
	}

	/**
	 * Register the subcommands for the team command group
	 */
	@Override
	protected void registerSubcommands() {
		registerSubcommand(new TeamCreateCommand(this));
		registerSubcommand(new TeamListCommand(this));
		registerSubcommand(new TeamAcceptCommand(this));
		registerSubcommand(new TeamInviteCommand(this));
		registerSubcommand(new TeamInfoCommand(this));
		registerSubcommand(new TeamKickCommand(this));
		registerSubcommand(new TeamLeaveCommand(this));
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
