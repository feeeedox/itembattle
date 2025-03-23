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
 * JokerSetting.java - Joker setting for the number of jokers allowed per team
 * <p>
 * Created on 3/17/2025 at 1:20 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class JokerSetting extends Setting {

	/**
	 * Constructs a new JokerSetting with default values.
	 * The default number of jokers allowed per team is 3.
	 */
	public JokerSetting() {
		super("Joker", "Joker", "Wie viele Joker sollen pro Team erlaubt sein?", CompMaterial.NETHER_STAR, SettingType.INTEGER, 20, 3, JokerPrompt.class);

		if (getValue() == null) {
			setValue(getDefaultValue());
		}
	}

	/**
	 * Inner class that handles the conversation prompt for setting the number of jokers allowed per team.
	 */
	public static class JokerPrompt extends SimplePrompt {

		/**
		 * Constructs a new JokerPrompt with open menu on true.
		 */
		public JokerPrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking for the number of jokers allowed per team
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Wie viele Joker sollen pro Team erlaubt sein?";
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
		 * Checks if the input is a valid number.
		 *
		 * @param context The conversation context
		 * @param input   The input to validate
		 * @return True if the input is a valid number, false otherwise
		 */
		@Override
		protected boolean isInputValid(ConversationContext context, String input) {
			try {
				Integer.parseInt(input);
				return true;
			} catch (NumberFormatException e) {
				return false;
			}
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
			return "Ungültige Zahl: '" + invalidInput + "'. Bitte gebe eine gültige Zahl ein.";
		}

		/**
		 * Accepts the validated input and saves the number of jokers allowed per team.
		 *
		 * @param conversationContext The conversation context
		 * @param s                   The validated input
		 * @return The end of the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			int joker = Integer.parseInt(s);

			GameSettings.getInstance().saveSetting(JokerSetting.class, joker);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			Messenger.success(getPlayer(conversationContext), "Pro Team sind nun " + joker + " Joker erlaubt.");

			return END_OF_CONVERSATION;
		}
	}
}
