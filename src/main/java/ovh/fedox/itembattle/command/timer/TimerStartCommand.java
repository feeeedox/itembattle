package ovh.fedox.itembattle.command.timer;


import org.bukkit.Bukkit;
import org.bukkit.GameRule;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.command.SimpleCommandGroup;
import org.mineacademy.fo.command.SimpleSubCommand;
import org.mineacademy.fo.remain.CompSound;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.config.GameData;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.config.settings.impl.JokerSetting;
import ovh.fedox.itembattle.config.settings.impl.KeepInventorySetting;
import ovh.fedox.itembattle.config.settings.impl.TimerSetting;
import ovh.fedox.itembattle.task.AnimationTask;
import ovh.fedox.itembattle.task.TimerTask;
import ovh.fedox.itembattle.util.JokerUtil;
import ovh.fedox.itembattle.util.SoundUtil;

/**
 * TimerStartCommand.java - Start subcommand for timer
 * <p>
 * Created on 3/1/2025 at 1:47 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TimerStartCommand extends SimpleSubCommand {

	/**
	 * Create a new timer start command
	 *
	 * @param parent the parent command group
	 */
	protected TimerStartCommand(SimpleCommandGroup parent) {
		super(parent, "start");

		setDescription("Starte den Timer");
		setPermission("itembattle.timer.start");
	}

	/**
	 * Override the onCommand method to start the timer. {@link SimpleSubCommand#onCommand()}
	 */
	@Override
	protected void onCommand() {
		checkConsole();
		GameData gameData = GameData.getInstance();

		if (gameData.isGameAlreadyStarted()) {
			tellError("Das Spiel wurde bereits gestartet!");
			tellInfo("Nutze /timer resume um das Spiel fortzuführen.");
			return;
		}

		AnimationTask.getInstance().start();
		gameData.setGameAlreadyStarted(true);
		long seconds = (Integer) GameSettings.getInstance().getSetting(TimerSetting.class).getValue() * 60L;
		TimerTask.setTimeLeft(seconds);
		TimerTask.start();

		int jokers = (int) GameSettings.getInstance().getSetting(JokerSetting.class).getValue();

		Remain.getOnlinePlayers().forEach(player -> {
			player.setHealth(20);
			player.setFoodLevel(20);
			player.setSaturation(20);
			player.setLevel(0);
			player.setExp(0);
			player.getInventory().clear();

			ItemStack joker = JokerUtil.createJoker(jokers);
			player.getInventory().addItem(joker);

			Bukkit.getWorlds().forEach(world -> world.setTime(0));

			SoundUtil.playStartSound(player);
		});

		boolean keepInventory = (boolean) GameSettings.getInstance().getSetting(KeepInventorySetting.class).getValue();
		Bukkit.getWorlds().forEach(world -> {
			world.setGameRule(GameRule.KEEP_INVENTORY, keepInventory);
		});

		Messenger.broadcastInfo("Das Spiel wurde gestartet!");
		for (Player player : Remain.getOnlinePlayers()) {
			CompSound.ENTITY_PLAYER_LEVELUP.play(player);
		}
	}

}
