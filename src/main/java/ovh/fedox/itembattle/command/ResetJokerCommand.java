package ovh.fedox.itembattle.command;


import org.bukkit.entity.Player;
import org.mineacademy.fo.annotation.AutoRegister;
import org.mineacademy.fo.command.SimpleCommand;
import ovh.fedox.itembattle.util.JokerUtil;
import ovh.fedox.itembattle.util.SoundUtil;

/**
 * ResetJokerCommand.java - Command to reset a player's joker
 * <p>
 * Created on 3/23/2025 at 3:56 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class ResetJokerCommand extends SimpleCommand {

	/**
	 * Constructs a new ResetJokerCommand.
	 */
	public ResetJokerCommand() {
		super("resetjoker");

		setPermission("itembattle.command.resetjoker");
		setUsage("<player>");
		setDescription("Resette den Joker eines Spielers");
		setMinArguments(1);
	}

	/**
	 * Overrides the {@link SimpleCommand#onCommand()} method to reset the joker of a player.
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

		JokerUtil.resetJoker(target);

		tellSuccess("Der Joker von " + target.getName() + " wurde zurückgesetzt.");
		SoundUtil.playSound(player, SoundUtil.SoundType.SUCCESS);
	}
}
