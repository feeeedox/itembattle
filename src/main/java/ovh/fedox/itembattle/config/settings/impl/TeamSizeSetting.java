package ovh.fedox.itembattle.config.settings.impl;


import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.conversation.SimplePrompt;
import org.mineacademy.fo.remain.CompMaterial;
import org.mineacademy.fo.remain.CompSound;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.config.settings.Setting;
import ovh.fedox.itembattle.config.settings.SettingType;
import ovh.fedox.itembattle.model.Teams;

/**
 * TeamSetting.java - Team size setting for the number of players in a team
 * <p>
 * Created on 3/18/2025 at 9:53 AM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TeamSizeSetting extends Setting {

	/**
	 * Constructs a new TeamSizeSetting with default values.
	 */
	public TeamSizeSetting() {
		super("Team_Size", "Team Größe", "Wie viele Leute\ndürfen in einem Team sein?", CompMaterial.STRUCTURE_VOID, SettingType.INTEGER, 30, 2, TeamSizePrompt.class);

		if (getValue() == null) {
			setValue(getDefaultValue());
		}
	}

	/**
	 * Handles the change of the team size setting.
	 *
	 * @param plugin The JavaPlugin instance that owns this setting
	 * @param value  The new value of the setting
	 */
	@Override
	public void onChange(JavaPlugin plugin, Object value) {
		Messenger.broadcastWarn("Die Teamgröße wurde auf " + value + " gesetzt, alle Teams wurden zurückgesetzt und müssen neu erstellt werden.");

		Teams.getTeams().clear();
		Teams.getPlayerTeams().clear();
		Teams.getTeamInvites().clear();

		Remain.getOnlinePlayers().forEach(player -> {
			Teams.getInstance().createDefaultTeam(player);
		});
	}

	/**
	 * Inner class that handles the conversation prompt for setting the team size.
	 */
	public static class TeamSizePrompt extends SimplePrompt {

		/**
		 * Constructs a new TeamSizePrompt with open menu on true.
		 */
		public TeamSizePrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking for the team size
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Wie viele Leute dürfen in einem Team sein?";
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
			return input.matches("[0-9]+");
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
		 * Accepts the validated input and saves the team size setting.
		 *
		 * @param conversationContext The conversation context
		 * @param s                   The validated input string
		 * @return The end of the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			int teamSize = Integer.parseInt(s);

			GameSettings.getInstance().saveSetting(TeamSizeSetting.class, teamSize);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			return END_OF_CONVERSATION;
		}
	}
}

