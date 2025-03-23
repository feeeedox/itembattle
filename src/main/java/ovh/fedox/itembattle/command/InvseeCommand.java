package ovh.fedox.itembattle.command;


import org.bukkit.entity.Player;
import org.mineacademy.fo.annotation.AutoRegister;
import org.mineacademy.fo.command.SimpleCommand;
import org.mineacademy.fo.remain.CompSound;

/**
 * InvseeCommand.java - Look into target's inventory
 * <p>
 * Created on 3/20/2025 at 4:29 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class InvseeCommand extends SimpleCommand {

	/**
	 * Constructs a new InvseeCommand
	 */
	public InvseeCommand() {
		super("invsee");

		setDescription("Schau in das Inventar eines Spielers");
		setPermission("itembattle.invsee");
		setUsage("<target>");
		setMinArguments(1);
	}

	/**
	 * Overrides the {@link SimpleCommand#onCommand()} method to open the target's inventory
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		final Player target = findPlayer(args[0]);

		if (target == getPlayer()) {
			tellError("Du kannst nicht in dein eigenes Inventar schauen.");
			return;
		}

		getPlayer().openInventory(target.getInventory());
		CompSound.BLOCK_CHEST_LOCKED.play(getPlayer());
	}
}
