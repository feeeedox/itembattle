package ovh.fedox.itembattle.config.settings.impl;


import org.bukkit.conversations.ConversationContext;
import org.bukkit.conversations.Prompt;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffectType;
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

/**
 * JumpBoostSetting.java - Jump boost setting for the player jump strength
 * <p>
 * Created on 3/18/2025 at 10:41 AM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class JumpBoostSetting extends Setting {

	/**
	 * Constructs a new JumpBoostSetting with default values.
	 */
	public JumpBoostSetting() {
		super("Speed", "Spieler-Sprungkraft", "Wie stark soll die\nSprungkraft multipliziert werden?", CompMaterial.SLIME_BALL, SettingType.INTEGER, 34, 0, JumpBoostPrompt.class);

		if (getValue() == null) {
			setValue(getDefaultValue());
		}
	}

	/**
	 * Called when the setting is changed.
	 *
	 * @param plugin The JavaPlugin instance that owns this setting
	 * @param value  The new value of the setting
	 */
	@Override
	public void onChange(JavaPlugin plugin, Object value) {
		int jumpMultiplier = (int) value;

		Remain.getOnlinePlayers().forEach(player -> {

			if (jumpMultiplier == 0) {
				player.removePotionEffect(PotionEffectType.JUMP_BOOST);
				return;
			}

			player.removePotionEffect(PotionEffectType.JUMP_BOOST);
			player.addPotionEffect(PotionEffectType.JUMP_BOOST.createEffect(Integer.MAX_VALUE, jumpMultiplier));
			Messenger.info(player, "Wir können jetzt höher springen, yehaw!");
		});
	}

	/**
	 * Inner class that handles the conversation prompt for setting the jump boost multiplier.
	 */
	public static class JumpBoostPrompt extends SimplePrompt {

		/**
		 * Constructs a new JumpBoostPrompt with open menu on true.
		 */
		public JumpBoostPrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking for the jump boost multiplier
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Wie stark soll die Sprungkraft multipliziert werden?";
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
			return input.matches("[0-9]+");
		}

		/**
		 * Gets the text to display when validation fails.
		 *
		 * @param context      The conversation context
		 * @param invalidInput The invalid input
		 * @return A message indicating the input was invalid
		 */
		@Override
		protected String getFailedValidationText(ConversationContext context, String invalidInput) {
			return "Ungültige Zahl: '" + invalidInput + "'. Bitte gebe eine gültige Zahl ein.";
		}

		/**
		 * Accepts the validated input and saves the jump multiplier.
		 *
		 * @param conversationContext The conversation context
		 * @param s                   The validated input
		 * @return The end of the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			int jumpMultiplier = Integer.parseInt(s);

			GameSettings.getInstance().saveSetting(JumpBoostSetting.class, jumpMultiplier);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			return END_OF_CONVERSATION;
		}
	}
}
