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
 * TeamSetting.java - Team setting for enabling/disabling teams
 * <p>
 * Created on 3/18/2025 at 9:53 AM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TeamSetting extends Setting {

	/**
	 * Constructs a new TeamSetting with default values.
	 * Teams are disabled by default.
	 */
	public TeamSetting() {
		super("Team", "Teams", "Sollen Spieler Teams\nbilden können?", CompMaterial.APPLE, SettingType.BOOLEAN, 24, false, TeamPrompt.class);

		if (getValue() == null) {
			setValue(getDefaultValue());
		}
	}

	/**
	 * Handles the change of the team setting.
	 *
	 * @param plugin The JavaPlugin instance that owns this setting
	 * @param value  The new value of the setting
	 */
	@Override
	public void onChange(JavaPlugin plugin, Object value) {
		boolean teamsEnabled = (boolean) value;
		Messenger.broadcastWarn("Teams wurden " + (teamsEnabled ? "aktiviert" : "deaktiviert") + ".");

		Teams.getTeams().clear();
		Teams.getPlayerTeams().clear();
		Teams.getTeamInvites().clear();

		Remain.getOnlinePlayers().forEach(player -> {
			Teams.getInstance().createDefaultTeam(player);
		});
	}

	/**
	 * Inner class that handles the conversation prompt for enabling/disabling teams.
	 */
	public static class TeamPrompt extends SimplePrompt {

		/**
		 * Constructs a new TeamPrompt with open menu on true.
		 */
		public TeamPrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking for enabling/disabling teams
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Sollen Spieler Teams bilden können? (Ja/Nein)";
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
		 * Accepts the validated input and saves the setting.
		 *
		 * @param conversationContext The conversation context
		 * @param s                   The validated input
		 * @return The end of the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			boolean teamsEnabled = s.equalsIgnoreCase("ja");

			GameSettings.getInstance().saveSetting(TeamSetting.class, teamsEnabled);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			return END_OF_CONVERSATION;
		}
	}
}

