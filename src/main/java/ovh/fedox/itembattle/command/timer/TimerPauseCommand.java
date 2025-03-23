package ovh.fedox.itembattle.command.timer;


import org.bukkit.entity.Player;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.command.SimpleCommandGroup;
import org.mineacademy.fo.command.SimpleSubCommand;
import org.mineacademy.fo.remain.CompSound;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.task.AnimationTask;
import ovh.fedox.itembattle.task.TimerTask;

/**
 * TimerPauseCommand.java - Command to pause the timer
 * <p>
 * Created on 3/1/2025 at 1:47 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TimerPauseCommand extends SimpleSubCommand {

	/**
	 * Create a new timer pause command
	 *
	 * @param parent the parent command group
	 */
	protected TimerPauseCommand(SimpleCommandGroup parent) {
		super(parent, "pause");

		setDescription("Pausiere den Timer");
		setPermission("itembattle.timer.pause");
	}

	/**
	 * Override the onCommand method to pause the timer. {@link SimpleSubCommand#onCommand()}
	 */
	@Override
	protected void onCommand() {
		checkConsole();

		AnimationTask.getInstance().setRunning(false);
		TimerTask.pauseTimer();

		Messenger.broadcastAnnounce("Der Timer wurde pausiert.");

		for (Player player : Remain.getOnlinePlayers()) {
			CompSound.ENTITY_IRON_GOLEM_DAMAGE.play(player);
		}
	}

}
