package ovh.fedox.itembattle.config.settings.impl;


import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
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
 * BackpackOption.java - Setting for enabling/disabling backpacks
 * <p>
 * Created on 3/17/2025 at 7:39 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class BackpackSetting extends Setting {

	/**
	 * Constructs a new BackpackSetting with default values.
	 * Backpacks are enabled by default.
	 */
	public BackpackSetting() {
		super("Backpack", "Backpack", "Sollen Teams ein Backpack haben?", CompMaterial.ENDER_CHEST, SettingType.BOOLEAN, 12, true, BackpackPrompt.class);

		if (getValue() == null) {
			setValue(getDefaultValue());
		}
	}

	/**
	 * Inner class that handles the conversation prompt for setting the backpack option.
	 */
	public static class BackpackPrompt extends SimplePrompt {

		/**
		 * Constructs a new BackpackPrompt with open menu on true.
		 */
		public BackpackPrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking for backpack option
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Sollen Teams ein Backpack haben? (Ja/Nein)";
		}

		/**
		 * Gets the prefix for the prompt message.
		 *
		 * @return The prefix for the prompt message
		 */
		@Override
		protected String getCustomPrefix() {
			return Messenger.getQuestionPrefix();
		}

		/**
		 * Checks if the input is valid.
		 *
		 * @param context The conversation context
		 * @param input   The input to check
		 * @return True if the input is valid, false otherwise
		 */
		@Override
		protected boolean isInputValid(ConversationContext context, String input) {
			return input.equalsIgnoreCase("ja") || input.equalsIgnoreCase("nein");
		}

		/**
		 * Gets the text to display when validation fails.
		 *
		 * @param context      The conversation context
		 * @param invalidInput The invalid input
		 * @return The message indicating the input was invalid
		 */
		@Override
		protected String getFailedValidationText(ConversationContext context, String invalidInput) {
			return "Bitte gebe 'Ja' oder 'Nein' ein.";
		}

		/**
		 * Accepts the validated input and saves the setting.
		 *
		 * @param conversationContext The conversation context
		 * @param s                   The input
		 * @return The end of the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			boolean backpack = s.equalsIgnoreCase("ja");

			GameSettings.getInstance().saveSetting(BackpackSetting.class, backpack);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			Messenger.success(getPlayer(conversationContext), "Der Backpack wurde " + (backpack ? "aktiviert" : "deaktiviert") + ".");

			return END_OF_CONVERSATION;
		}
	}
}
