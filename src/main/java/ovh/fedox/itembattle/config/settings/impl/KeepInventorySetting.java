package ovh.fedox.itembattle.config.settings.impl;


import org.bukkit.Bukkit;
import org.bukkit.GameRule;
import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.conversation.SimplePrompt;
import org.mineacademy.fo.remain.CompMaterial;
import org.mineacademy.fo.remain.CompSound;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.config.settings.Setting;
import ovh.fedox.itembattle.config.settings.SettingType;

/**
 * KeepInventorySetting.java - Setting for keeping inventory after death
 * <p>
 * Created on 3/17/2025 at 7:39 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class KeepInventorySetting extends Setting {

	/**
	 * Constructs a new KeepInventorySetting with default values.
	 * Inventories are kept by default.
	 */
	public KeepInventorySetting() {
		super("Keep_Inventory", "Inventar behalten", "Soll das Inventar nach\ndem Tot behalten werden?", CompMaterial.CHEST, SettingType.BOOLEAN, 22, true, KeepInventoryPrompt.class);

		if (getValue() == null) {
			setValue(getDefaultValue());
		}
	}

	/**
	 * Handles the change of the keep inventory setting.
	 *
	 * @param plugin The JavaPlugin instance that owns this setting
	 * @param value  The new value of the setting
	 */
	@Override
	public void onChange(JavaPlugin plugin, Object value) {
		Bukkit.getWorlds().forEach(world -> {
			world.setGameRule(GameRule.KEEP_INVENTORY, (boolean) value);
		});

		Messenger.broadcastInfo("Inventare werden nun " + ((boolean) value ? "behalten" : "nicht behalten") + " nach dem Tot!");
	}

	/**
	 * Inner class that handles the conversation prompt for setting the keep inventory setting.
	 */
	public static class KeepInventoryPrompt extends SimplePrompt {

		/**
		 * Constructs a new KeepInventoryPrompt with open menu on true.
		 */
		public KeepInventoryPrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking to keep inventory
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Möchtest du das Inventare nach dem Tod behalten werden?";
		}

		/**
		 * Gets the custom prefix for the conversation.
		 *
		 * @return The question prefix from the Messenger
		 */
		@Override
		protected String getCustomPrefix() {
			return Messenger.getQuestionPrefix();
		}

		/**
		 * Validates if the input is a valid boolean.
		 *
		 * @param context The conversation context
		 * @param input   The input string to validate
		 * @return true if the input is a valid boolean, false otherwise
		 */
		@Override
		protected boolean isInputValid(ConversationContext context, String input) {
			return input.equalsIgnoreCase("ja") || input.equalsIgnoreCase("nein");
		}

		/**
		 * Gets the text to display when validation fails.
		 *
		 * @param context      The conversation context
		 * @param invalidInput The invalid input string
		 * @return A message indicating the input was invalid
		 */
		@Override
		protected String getFailedValidationText(ConversationContext context, String invalidInput) {
			return "Bitte gebe 'Ja' oder 'Nein' ein.";
		}

		/**
		 * Accepts the validated input and saves the setting.
		 *
		 * @param conversationContext The conversation context
		 * @param s                   The validated input
		 * @return The end of the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			boolean keepInventory = s.equalsIgnoreCase("ja");

			GameSettings.getInstance().saveSetting(KeepInventorySetting.class, keepInventory);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			return END_OF_CONVERSATION;
		}
	}
}
