package ovh.fedox.itembattle.config.settings;


import lombok.Getter;
import lombok.Setter;
import org.bukkit.plugin.java.JavaPlugin;
import org.mineacademy.fo.conversation.SimplePrompt;
import org.mineacademy.fo.remain.CompMaterial;

import java.util.List;

/**
 * Setting.java - Base class for configurable settings
 * <p>
 * Created on 3/17/2025 at 1:12 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@Getter
@Setter
public abstract class Setting {

	String identifier;
	String name;
	String description;
	CompMaterial material;
	int slot;
	Object defaultValue;
	Object value;
	List<Object> choices;
	SettingType type;
	Class<? extends SimplePrompt> prompt;

	/**
	 * Constructor for a setting with predefined choices
	 *
	 * @param identifier   The unique identifier for this setting
	 * @param name         The display name of the setting
	 * @param material     The Minecraft material used to represent this setting in GUI
	 * @param slot         The inventory slot position for this setting
	 * @param defaultValue The default value for this setting
	 * @param choices      The list of possible values this setting can have
	 */
	public Setting(String identifier, String name, String description, CompMaterial material, SettingType type, int slot, Object defaultValue, List<Object> choices, Class<? extends SimplePrompt> prompt) {
		this.identifier = identifier;
		this.name = name;
		this.description = description;
		this.material = material;
		this.slot = slot;
		this.defaultValue = defaultValue;
		this.choices = choices;
		this.prompt = prompt;
	}

	/**
	 * Constructor for a setting without predefined choices
	 *
	 * @param identifier   The unique identifier for this setting
	 * @param name         The display name of the setting
	 * @param material     The Minecraft material used to represent this setting in GUI
	 * @param slot         The inventory slot position for this setting
	 * @param defaultValue The default value for this setting
	 */
	public Setting(String identifier, String name, String description, CompMaterial material, SettingType type, int slot, Object defaultValue, Class<? extends SimplePrompt> prompt) {
		this.identifier = identifier;
		this.name = name;
		this.description = description;
		this.material = material;
		this.slot = slot;
		this.defaultValue = defaultValue;
		this.choices = null;
		this.prompt = prompt;
	}

	/**
	 * Called when the setting's value is changed
	 *
	 * @param plugin The JavaPlugin instance that owns this setting
	 * @param value  The new value of the setting
	 */
	public void onChange(JavaPlugin plugin, Object value) {
	}
}