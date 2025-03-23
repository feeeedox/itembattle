package ovh.fedox.itembattle.command;


import org.bukkit.entity.Player;
import org.mineacademy.fo.annotation.AutoRegister;
import org.mineacademy.fo.command.SimpleCommand;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.util.SoundUtil;

/**
 * ItemSkipCommand.java - Command to skip the current item of a player
 * <p>
 * Created on 3/23/2025 at 5:58 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class ItemSkipCommand extends SimpleCommand {

	/**
	 * Constructs a new ItemSkipCommand
	 */
	public ItemSkipCommand() {
		super("itemskip");

		setPermission("itembattle.command.itemskip");
		setDescription("Überspringe das aktuelle Item von einem Spieler");
		setUsage("<player>");
		setMinArguments(1);
	}

	/**
	 * Overrides the {@link SimpleCommand#onCommand()} method to skip the current item of a player
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		final Player player = getPlayer();
		final Player target = findPlayer(args[0]);

		if (target == null) {
			tellError("Der Spieler wurde nicht gefunden.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
			return;
		}

		Teams.Team targetTeam = Teams.getInstance().fromPlayer(target.getUniqueId());
		targetTeam.generateNewItem();

		tellSuccess("Das Item von " + target.getName() + " wurde übersprungen.");
		SoundUtil.playSound(player, SoundUtil.SoundType.SUCCESS);
	}
}
