package ovh.fedox.itembattle.task;


import dev.lone.itemsadder.api.FontImages.FontImageWrapper;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.mineacademy.fo.Common;
import org.mineacademy.fo.TimeUtil;
import org.mineacademy.fo.model.SimpleRunnable;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.util.ColorUtil;

import java.util.HashMap;

/**
 * AnimationTask.java -
 * <p>
 * Created on 3/19/2025 at 12:35 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class AnimationTask extends SimpleRunnable {

	@Getter
	private static final HashMap<Player, BossBar> playerBossBar = new HashMap<>();
	@Getter
	private static final AnimationTask instance = new AnimationTask();

	private double animationProgress = 0.0;
	@Getter
	@Setter
	private boolean isRunning;

	/**
	 * Start the animation task
	 */
	public void start() {
		Common.runTimerAsync(1, AnimationTask.getInstance());
		setRunning(true);
	}

	/**
	 * The run method for the task {@link SimpleRunnable#run()}
	 */
	@Override
	public void run() {
		if (isRunning()) {
			sendTimerActionBar(TimerTask.getTimeLeft());
			sendBossBar();
			animationProgress = (animationProgress + 0.03) % 1.0;
		} else {
			cancel();
		}
	}

	/**
	 * Send the timer to the action bar for all players
	 *
	 * @param seconds The seconds to display
	 */
	private void sendTimerActionBar(long seconds) {
		final String formattedTime = TimeUtil.formatTimeGeneric(seconds);

		if (seconds <= 0) {
			Remain.getOnlinePlayers().forEach(player -> Remain.sendActionBar(player, "&8&l● &7&oTimer pausiert &8&l●"));
			return;
		}

		final String animatedTime = ColorUtil.animateGradient(formattedTime, animationProgress);

		Remain.getOnlinePlayers().forEach(player -> Remain.sendActionBar(player, "&8&l● " + animatedTime + " &8&l●"));
	}

	/**
	 * Send the boss bar to all players with the current item to collect
	 */
	private void sendBossBar() {
		Remain.getOnlinePlayers().forEach(player -> {
			Teams.Team team = Teams.getInstance().fromPlayer(player.getUniqueId());

			if (team == null) return;

			BossBar bossBar = playerBossBar.get(player);
			String localizedMaterialName = getLocalizedMaterialName(team.getItemToCollect());
			String animatedItemName = ColorUtil.animateGradient(localizedMaterialName, animationProgress);

			String itemImage = getIcon(team.getItemToCollect());

			if (bossBar == null) {
				bossBar = Bukkit.createBossBar("§8» §7Suche nach: " + animatedItemName + " §f" + itemImage + " §8«", BarColor.GREEN, BarStyle.SEGMENTED_10);
				bossBar.addPlayer(player);
				playerBossBar.put(player, bossBar);
			} else {
				bossBar.setTitle("§8» §7Suche nach: " + animatedItemName + " §f" + itemImage + " §8«");
				bossBar.setProgress(1L);
			}
		});
	}

	/**
	 * Get the localized name of the given material
	 *
	 * @param material The material to get the name for
	 * @return The localized name of the given material
	 */
	private String getLocalizedMaterialName(Material material) {
		ItemStack itemStack = new ItemStack(material);
		return itemStack.getI18NDisplayName();
	}

	/**
	 * Get the icon for the given material, this needs the ItemsAdder plugin
	 *
	 * @param material The material to get the icon for
	 * @return The icon for the given material
	 */
	public String getIcon(Material material) {
		try {
			String prefix = "itembattle:" + material.name().toLowerCase();

			FontImageWrapper wrapper = new FontImageWrapper(prefix);
			if (wrapper != null) {
				return wrapper.getString();
			}
		} catch (Exception e) {
			Common.log("Failed to get icon for " + material);
		}
		return "";
	}

}
