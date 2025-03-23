package ovh.fedox.itembattle.config.settings.impl;


import org.bukkit.Difficulty;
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
 * DifficultySetting.java - Difficulty setting for the server
 * <p>
 * Created on 3/17/2025 at 7:47 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class DifficultySetting extends Setting {

	/**
	 * Constructs a new DifficultySetting with default values.
	 * The default difficulty is set to Normal.
	 */
	public DifficultySetting() {
		super("Difficulty", "Schwierigkeit", "Welchen Schwierigkeitsgrad\nsollen die Welten haben?", CompMaterial.ZOMBIE_SPAWN_EGG, SettingType.CHOICE, 14, Difficulty.NORMAL, DifficultyPrompt.class);

		if (getValue() == null) {
			setValue(getDefaultValue());
		}
	}

	/**
	 * Handles the change of the difficulty setting.
	 *
	 * @param plugin The JavaPlugin instance that owns this setting
	 * @param value  The new value of the setting
	 */
	@Override
	public void onChange(JavaPlugin plugin, Object value) {
		Difficulty difficulty = (Difficulty) value;

		plugin.getServer().getWorlds().forEach(world -> world.setDifficulty(difficulty));
		Messenger.broadcastInfo("Der Schwierigkeitsgrad wurde auf " + difficulty.name() + " gesetzt.");
	}

	/**
	 * Inner class that handles the conversation prompt for setting the difficulty.
	 */
	public static class DifficultyPrompt extends SimplePrompt {

		/**
		 * Constructs a new DifficultyPrompt with open menu on true.
		 */
		public DifficultyPrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking for the difficulty
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Welchen Schwierigkeitsgrad soll der Server haben? (Einfach, Normal, Schwer)";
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
		 * Validates if the input is a valid difficulty.
		 *
		 * @param context The conversation context
		 * @param input   The input string to validate
		 * @return true if the input is a valid difficulty, false otherwise
		 */
		@Override
		protected boolean isInputValid(ConversationContext context, String input) {
			return input.equalsIgnoreCase("einfach") || input.equalsIgnoreCase("normal") || input.equalsIgnoreCase("schwer");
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
			return "Bitte gebe entweder 'Einfach', 'Normal' oder 'Schwer' ein.";
		}

		/**
		 * Accepts the validated input and sets the difficulty.
		 *
		 * @param conversationContext The conversation context
		 * @param s                   The input string
		 * @return The end of the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			String difficulty = s.toLowerCase();
			Difficulty difficultyEnum = null;

			switch (difficulty) {
				case "einfach":
					difficultyEnum = Difficulty.EASY;
					break;
				case "normal":
					difficultyEnum = Difficulty.NORMAL;
					break;
				case "schwer":
					difficultyEnum = Difficulty.HARD;
					break;
			}

			GameSettings.getInstance().saveSetting(DifficultySetting.class, difficultyEnum);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			Messenger.success(getPlayer(conversationContext), "Der Schwierigkeitsgrad wurde auf " + difficulty + " gesetzt.");

			return END_OF_CONVERSATION;
		}
	}
}