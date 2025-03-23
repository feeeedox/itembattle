package ovh.fedox.itembattle.config;


import lombok.Getter;
import org.mineacademy.fo.settings.YamlConfig;

/**
 * GameData.java - The game data
 * <p>
 * Created on 3/12/2025 at 1:41 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@Getter
public class GameData extends YamlConfig {

	private static GameData instance;

	private long timeLeft;
	private boolean gameAlreadyStarted;

	/**
	 * Construct a new instance of the game data
	 */
	private GameData() {
		this.loadConfiguration(NO_DEFAULT, "data/game_data.yml");
		this.save();
	}

	/**
	 * Get the instance of the game data class
	 *
	 * @return a new instance if it's null, otherwise the existing instance
	 */
	public static GameData getInstance() {
		if (instance == null) {
			instance = new GameData();
		}
		return instance;
	}

	/**
	 * Load the game data from the file. {@link YamlConfig#onLoad()}
	 */
	@Override
	protected void onLoad() {
		this.timeLeft = this.getLong("Time_Left", 0L);
		this.gameAlreadyStarted = this.getBoolean("Game_Already_Started", false);
	}

	/**
	 * Save the game data to the file. {@link YamlConfig#onSave()}
	 */
	@Override
	protected void onSave() {
		this.set("Time_Left", this.timeLeft);
		this.set("Game_Already_Started", this.gameAlreadyStarted);
	}

	/**
	 * Set the time that is left
	 *
	 * @param timeLeft the time that is left
	 */
	public void setTimeLeft(long timeLeft) {
		this.timeLeft = timeLeft;
		this.save();
	}

	/**
	 * Set if the game has already started
	 *
	 * @param gameAlreadyStarted if the game has already started
	 */
	public void setGameAlreadyStarted(boolean gameAlreadyStarted) {
		this.gameAlreadyStarted = gameAlreadyStarted;
		this.save();
	}
}
