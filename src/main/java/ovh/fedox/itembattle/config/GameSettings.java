package ovh.fedox.itembattle.config;

import lombok.Getter;
import org.mineacademy.fo.Common;
import org.mineacademy.fo.ReflectionUtil;
import org.mineacademy.fo.plugin.SimplePlugin;
import org.mineacademy.fo.settings.YamlConfig;
import ovh.fedox.itembattle.config.settings.Setting;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/**
 * GameSettings.java - The game settings for the itemforcebattle
 * <p>
 * Created on 3/17/2025 at 1:25 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@Getter
public class GameSettings extends YamlConfig {

	private static GameSettings instance;
	private final List<Class<? extends Setting>> settings = new ArrayList<>();

	/**
	 * Create a new instance of the game settings
	 */
	private GameSettings() {
		this.loadConfiguration(NO_DEFAULT, "data/game_settings.yml");
		this.save();
	}

	/**
	 * Get the instance of the game settings
	 *
	 * @return the instance
	 */
	public static GameSettings getInstance() {
		if (instance == null) {
			instance = new GameSettings();
		}
		return instance;
	}

	/**
	 * Register a whole package of settings (If they extend the Setting class)
	 *
	 * @param packageName the package name
	 */
	public void registerPackage(String packageName) {
		TreeSet<Class<Setting>> classes = ReflectionUtil.getClasses(SimplePlugin.getInstance(), Setting.class);

		classes.forEach(clazz -> {
			if (clazz.getPackage().getName().equals(packageName)) {
				settings.add(clazz);
				Common.log("Registered setting " + clazz.getSimpleName());

				loadSettingValue(clazz);
			}
		});
	}

	/**
	 * Load the value of a setting
	 *
	 * @param clazz the setting class
	 */
	private void loadSettingValue(Class<? extends Setting> clazz) {
		try {
			Setting setting = clazz.getDeclaredConstructor().newInstance();
			String identifier = setting.getIdentifier();

			if (isSet(identifier)) {
				Object value = get(identifier, Object.class);
				setting.setValue(value);
				Common.log("Loaded setting " + clazz.getSimpleName() + " with value " + value);
			} else {
				setting.setValue(setting.getDefaultValue());
				set(identifier, setting.getDefaultValue());
				save();
				Common.log("Initialized setting " + clazz.getSimpleName() + " with default value " + setting.getDefaultValue());
			}
		} catch (Throwable t) {
			Common.log("Failed to load setting " + clazz.getSimpleName() + ": " + t.getMessage());
		}
	}

	/**
	 * Saves a setting class with the given value.
	 *
	 * @param clazz the setting class
	 * @param value the value
	 */
	public void saveSetting(Class<? extends Setting> clazz, Object value) {
		try {
			Setting setting = clazz.getDeclaredConstructor().newInstance();
			setting.setValue(value);

			this.set(setting.getIdentifier(), setting.getValue());
			this.save();

			setting.onChange(SimplePlugin.getInstance(), value);
		} catch (Throwable t) {
			Common.log("Failed to save setting " + clazz.getSimpleName() + " with value " + value);
		}
	}

	/**
	 * Get a setting from the config by the given class.
	 *
	 * @param clazz the setting class
	 * @return the setting
	 */
	public Setting getSetting(Class<? extends Setting> clazz) {
		try {
			Setting setting = clazz.getDeclaredConstructor().newInstance();
			String identifier = setting.getIdentifier();

			if (isSet(identifier)) {
				setting.setValue(get(identifier, Object.class));
			} else {
				setting.setValue(setting.getDefaultValue());
			}

			return setting;
		} catch (Throwable t) {
			Common.log("Failed to get setting " + clazz.getSimpleName() + ": " + t.getMessage());
			return null;
		}
	}
}