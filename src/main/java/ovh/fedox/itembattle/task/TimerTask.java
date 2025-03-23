package ovh.fedox.itembattle.task;


import lombok.Getter;
import lombok.Setter;
import org.bukkit.GameMode;
import org.bukkit.boss.BossBar;
import org.mineacademy.fo.Common;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.PlayerUtil;
import org.mineacademy.fo.model.SimpleRunnable;
import org.mineacademy.fo.remain.CompSound;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.config.GameData;
import ovh.fedox.itembattle.menu.PlacementsMenu;

/**
 * TimerTask.java - Main Timer Task
 * <p>
 * Created on 3/12/2025 at 1:39 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TimerTask extends SimpleRunnable {

	@Getter
	private static final TimerTask instance = new TimerTask();

	@Getter
	@Setter
	private static boolean isGameRunning;
	@Getter
	@Setter
	private static long timeLeft;

	/**
	 * Start the timer
	 */
	public static void start() {
		Common.runTimerAsync(20, instance);
		setGameRunning(true);
	}

	/**
	 * Pause the timer
	 */
	public static void pauseTimer() {
		setGameRunning(false);
		GameData.getInstance().setTimeLeft(getTimeLeft());
	}

	/**
	 * Resume the timer
	 */
	public static void resumeTimer() {
		if (!isGameRunning()) {
			setGameRunning(true);
			setTimeLeft(GameData.getInstance().getTimeLeft());
		}
	}

	/**
	 * This method is called when the timer is stopped
	 */
	private void onStop() {
		Messenger.broadcastAnnounce("Die Zeit ist abgelaufen!");
		Messenger.broadcastWarn("Die Gewinner werden gleich bekannt gegeben!");
		setGameRunning(false);

		Common.runLater(() -> {
			Remain.getOnlinePlayers().forEach(player -> {
				player.setGameMode(GameMode.SPECTATOR);
				CompSound.UI_TOAST_CHALLENGE_COMPLETE.play(player);

				for (BossBar bossBar : AnimationTask.getPlayerBossBar().values()) {
					bossBar.removeAll();
				}

				AnimationTask.getPlayerBossBar().clear();
				AnimationTask.getInstance().setRunning(false);

				if (PlayerUtil.hasPerm(player, "itembattle.admin")) {
					new PlacementsMenu(player).displayTo(player);
				}
			});
		});
	}

	/**
	 * The task to run every second to update the timer {@link SimpleRunnable#run()}
	 */
	@Override
	public void run() {
		if (isGameRunning()) {
			timeLeft--;

			if (timeLeft <= 0) {
				onStop();
			}
		} else {
			cancel();
		}
	}
}
