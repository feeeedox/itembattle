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
 * TeamSetting.java -
 * <p>
 * Created on 3/18/2025 at 9:53 AM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class PVPSetting extends Setting {

	/**
	 * Constructs a new PVPSetting with default values.
	 */
	public PVPSetting() {
		super("PvP", "PVP", "Sollen Spieler kämpfen können?", CompMaterial.DIAMOND_SWORD, SettingType.BOOLEAN, 28, false, PVPPrompt.class);

		if (getValue() == null) {
			setValue(getDefaultValue());
		}
	}

	/**
	 * Inner class that handles the conversation prompt for setting the PvP setting.
	 */
	public static class PVPPrompt extends SimplePrompt {

		/**
		 * Constructs a new PVPPrompt with open menu on true.
		 */
		public PVPPrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking for PvP setting
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Sollen Spieler kämpfen können? (Ja/Nein)";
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
		 * Validates if the input is a valid 'Ja' or 'Nein'.
		 *
		 * @param context The conversation context
		 * @param input   The input string to validate
		 * @return true if the input is 'Ja' or 'Nein', false otherwise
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
		 * Accepts the validated input and saves the PvP setting.
		 *
		 * @param conversationContext The conversation context
		 * @param s                   The input string
		 * @return The end of the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			boolean pvpEnabled = s.equalsIgnoreCase("ja");

			GameSettings.getInstance().saveSetting(PVPSetting.class, pvpEnabled);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			Messenger.success(getPlayer(conversationContext), "PvP wurde " + (pvpEnabled ? "aktiviert" : "deaktiviert") + ".");

			return END_OF_CONVERSATION;
		}
	}
}

