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
 * GetItemFromJokerOption.java - Setting for giving the current item after using the Joker
 * <p>
 * Created on 3/17/2025 at 7:52 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class GetItemFromJokerSetting extends Setting {

	/**
	 * Constructs a new GetItemFromJokerSetting with default values.
	 * The default value is true.
	 */
	public GetItemFromJokerSetting() {
		super("Joker_Item", "Joker Item", "Soll nach Joker Nutzung\ndas derzeitige Item gegeben werden?", CompMaterial.WIND_CHARGE, SettingType.BOOLEAN, 16, true, JokerItemPrompt.class);

		if (getValue() == null) {
			setValue(getDefaultValue());
		}
	}

	/**
	 * Inner class that handles the conversation prompt for setting the Joker item.
	 */
	public static class JokerItemPrompt extends SimplePrompt {

		/**
		 * Constructs a new JokerItemPrompt with open menu on true.
		 */
		public JokerItemPrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking for Joker item
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Möchtest du das derzeitige Item nach Joker Nutzung erhalten? (Ja/Nein)";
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
		 * @param input   The input from the player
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
		 * @param s                   The input from the player
		 * @return The end of the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			boolean jokerItem = s.equalsIgnoreCase("ja");

			GameSettings.getInstance().saveSetting(GetItemFromJokerSetting.class, jokerItem);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			Messenger.success(getPlayer(conversationContext), "Das Item wird nach Joker Nutzung " + (jokerItem ? "gegeben." : "nicht gegeben."));

			return END_OF_CONVERSATION;
		}
	}
}