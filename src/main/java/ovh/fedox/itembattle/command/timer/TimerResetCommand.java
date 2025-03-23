package ovh.fedox.itembattle.command.timer;


import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.command.SimpleCommandGroup;
import org.mineacademy.fo.command.SimpleSubCommand;
import org.mineacademy.fo.remain.CompSound;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.config.GameData;
import ovh.fedox.itembattle.task.AnimationTask;
import ovh.fedox.itembattle.task.TimerTask;

/**
 * TimerResetCommand.java - Command to reset the timer
 * <p>
 * Created on 3/1/2025 at 1:47 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TimerResetCommand extends SimpleSubCommand {

	/**
	 * Create a new timer reset command
	 *
	 * @param parent the parent command group
	 */
	protected TimerResetCommand(SimpleCommandGroup parent) {
		super(parent, "reset");

		setDescription("Resette den Timer");
		setPermission("itembattle.timer.reset");
	}

	/**
	 * Override the onCommand method to reset the timer. {@link SimpleSubCommand#onCommand()}
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		GameData gameData = GameData.getInstance();

		if (!gameData.isGameAlreadyStarted()) {
			tellError("Es läuft kein Timer.");
			return;
		}

		gameData.setGameAlreadyStarted(false);
		gameData.setTimeLeft(0);

		if (TimerTask.isGameRunning()) {
			TimerTask.getInstance().cancel();
		}

		AnimationTask.getInstance().setRunning(false);

		for (BossBar bossBar : AnimationTask.getPlayerBossBar().values()) {
			bossBar.removeAll();
		}

		AnimationTask.getPlayerBossBar().clear();

		TimerTask.setGameRunning(false);
		Messenger.broadcastAnnounce("Der Timer wurde zurückgesetzt!");

		for (Player player : Remain.getOnlinePlayers()) {
			CompSound.BLOCK_CHEST_CLOSE.play(player);
		}
	}

}
