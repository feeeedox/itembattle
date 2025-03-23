package ovh.fedox.itembattle.command.timer;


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
 * TimerResumeCommand.java - Command to resume the timer
 * <p>
 * Created on 3/1/2025 at 1:47 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TimerResumeCommand extends SimpleSubCommand {

	/**
	 * Create a new timer resume command
	 *
	 * @param parent the parent command group
	 */
	protected TimerResumeCommand(SimpleCommandGroup parent) {
		super(parent, "resume");

		setDescription("Führe den Timer fort");
		setPermission("missionhb.timer.resume");
	}

	/**
	 * Override the onCommand method to resume the timer. {@link SimpleSubCommand#onCommand()}
	 */
	@Override
	protected void onCommand() {
		checkConsole();
		GameData gameData = GameData.getInstance();

		if (!gameData.isGameAlreadyStarted()) {
			tellError("Das Spiel wurde noch nicht gestartet! Nutze /timer start um das Spiel zu starten.");
			return;
		}

		if (TimerTask.isGameRunning()) {
			tellError("Der Timer läuft bereits!");
			return;
		}

		if (TimerTask.getTimeLeft() == 0) {
			tellError("Der Timer ist bereits abgelaufen!");
			tellInfo("Nutze /timer start um das Spiel zu starten.");
			return;
		}

		TimerTask.resumeTimer();

		if (!AnimationTask.getInstance().isRunning())
			AnimationTask.getInstance().start();

		TimerTask.start();
		Messenger.broadcastInfo("Der Timer wurde fortgesetzt! Es sind noch: " + TimerTask.getTimeLeft() + " Sekunden übrig.");

		for (Player player : Remain.getOnlinePlayers()) {
			CompSound.BLOCK_NOTE_BLOCK_BELL.play(player);
		}
	}
}

