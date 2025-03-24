package ovh.fedox.itembattle.command;


import org.bukkit.entity.Player;
import org.mineacademy.fo.annotation.AutoRegister;
import org.mineacademy.fo.command.SimpleCommand;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.config.settings.impl.BackpackSetting;
import ovh.fedox.itembattle.model.TeamBackpack;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.util.SoundUtil;

/**
 * BackpackCommand.java -
 * <p>
 * Created on 3/23/2025 at 5:20 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class BackpackCommand extends SimpleCommand {

	/**
	 * Constructs a new BackpackCommand with the command name "backpack|b|bp".
	 */
	public BackpackCommand() {
		super("backpack|b|bp");
		setPermission(null);

		setDescription("Öffne den Team-Rucksack");
	}

	/**
	 * Overrides the {@link SimpleCommand#onCommand()} method to open the team backpack for the player.
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		final Player player = getPlayer();

		Teams.Team team = Teams.getInstance().fromPlayer(player.getUniqueId());

		if (team == null) {
			tellError("Du bist in keinem Team.");
		}

		boolean isBackpackEnabled = (boolean) GameSettings.getInstance().getSetting(BackpackSetting.class).getValue();

		if (!isBackpackEnabled) {
			tellError("Der Rucksack ist deaktiviert.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
			return;
		}

		boolean opened = TeamBackpack.openBackpack(player);

		if (!opened) {
			tellError("Ein anderes Teammitglied benutzt bereits den Rucksack. Bitte warte, bis der Rucksack wieder verfügbar ist.");
			SoundUtil.playSound(player, SoundUtil.SoundType.FAILURE);
		}
	}
}
