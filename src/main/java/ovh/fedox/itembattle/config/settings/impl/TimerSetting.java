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
 * TimerSetting.java - Timer setting for the play time
 * <p>
 * Created on 3/17/2025 at 1:20 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TimerSetting extends Setting {

	/**
	 * Constructs a new TimerSetting with default values.
	 * The default timer duration is 1 minute.
	 */
	public TimerSetting() {
		super("Timer", "Timer", "Wie lange soll das Spiel dauern? (in Minuten)", CompMaterial.CLOCK, SettingType.INTEGER, 10, 1, TimerPrompt.class);

		if (getValue() == null) {
			setValue(getDefaultValue());
		}
	}

	/**
	 * Inner class that handles the conversation prompt for setting the timer duration.
	 */
	public static class TimerPrompt extends SimplePrompt {

		/**
		 * Constructs a new TimerPrompt with a default prefix.
		 */
		public TimerPrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking for timer duration
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Auf wie viele Minuten soll der Timer gestellt werden?";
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
		 * Validates if the input is a valid integer.
		 *
		 * @param context The conversation context
		 * @param input   The input string to validate
		 * @return true if the input is a valid integer, false otherwise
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
		 * Handles the validated input by saving the setting and notifying the player.
		 *
		 * @param conversationContext The conversation context
		 * @param s                   The validated input string
		 * @return The next prompt, or END_OF_CONVERSATION to end the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			int minutes = Integer.parseInt(s);

			GameSettings.getInstance().saveSetting(TimerSetting.class, minutes);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			Messenger.success(getPlayer(conversationContext), "Der Timer wurde auf " + minutes + " Minuten gesetzt.");

			return END_OF_CONVERSATION;
		}
	}
}
