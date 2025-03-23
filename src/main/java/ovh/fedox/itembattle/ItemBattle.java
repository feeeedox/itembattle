package ovh.fedox.itembattle;

import org.mineacademy.fo.Common;
import org.mineacademy.fo.plugin.SimplePlugin;
import ovh.fedox.itembattle.config.GameData;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.task.AnimationTask;
import ovh.fedox.itembattle.task.ItemTask;
import ovh.fedox.itembattle.task.TimerTask;

/**
 * ItemBattle.java - Main Class
 * <p>
 * Created on 3/12/2025 at 1:36 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class ItemBattle extends SimplePlugin {

	/*
	 * TODO: Use GetItemFromJokerSetting to get the item from the joker
	 * TODO: Use SpeedSetting to set the speed of the player
	 * TODO: Use JumpBoostSetting to set the jump boost of the player
	 */

	/**
	 * This method is called when the plugin invokes via reload or start. {@link SimplePlugin#onReloadablesStart()}
	 */
	@Override
	protected void onReloadablesStart() {
		Common.setTellPrefix("&8&l➽ &a&lItemBattle &8&l•&7 ");

		GameSettings.getInstance().registerPackage("ovh.fedox.itembattle.config.settings.impl");
		TimerTask.setTimeLeft(GameData.getInstance().getTimeLeft());
	}

	/**
	 * This method is called when the plugin invokes via start. {@link SimplePlugin#onPluginStart()}
	 */
	@Override
	protected void onPluginStart() {
		Common.setTellPrefix("&8&l➽ &a&lItemBattle &8&l•&7 ");

		getServer().setMotd("§l   §r            §f§l★§a§l §nFlockis Item-Battle§f §l★§r\n     §a§l⛏§f§l MC mit EUCH! §a• §f§lSei der schnellste! §a§l⛏");
		Common.runTimer(20, ItemTask.getInstance());
	}

	/**
	 * This method is called when the plugin is getting stopped. {@link SimplePlugin#onPluginStop()}
	 */
	@Override
	protected void onPluginStop() {
		GameData gameData = GameData.getInstance();
		long timeLeft = TimerTask.getTimeLeft();

		gameData.setTimeLeft(timeLeft);

		if (TimerTask.isGameRunning())
			TimerTask.getInstance().cancel();

		if (AnimationTask.getInstance().isRunning())
			AnimationTask.getInstance().setRunning(false);

		Common.logFramed("Saved time left: " + timeLeft);
	}

	/**
	 * This method is there to define the founded year of the plugin. {@link SimplePlugin#getFoundedYear()}
	 *
	 * @return the founded year of the plugin
	 */
	@Override
	public int getFoundedYear() {
		return 2025;
	}
}
