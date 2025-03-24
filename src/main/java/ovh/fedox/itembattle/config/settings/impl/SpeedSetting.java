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
 * SpeedSetting.java - Speed setting for player speed
 * <p>
 * Created on 3/18/2025 at 10:41 AM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class SpeedSetting extends Setting {

	/**
	 * Constructs a new SpeedSetting with default values.
	 * The default speed multiplier is 0.
	 */
	public SpeedSetting() {
		super("Speed", "Spieler-Geschwindigkeit", "Wie stark soll die\nGeschwindigkeit multipliziert werden?", CompMaterial.SUGAR, SettingType.INTEGER, 32, 0, SpeedPrompt.class);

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
		int speedMultiplier = (int) value;

		Remain.getOnlinePlayers().forEach(player -> {

			if (speedMultiplier == 0) {
				player.removePotionEffect(PotionEffectType.SPEED);
				return;
			}

			player.removePotionEffect(PotionEffectType.SPEED);
			player.addPotionEffect(PotionEffectType.SPEED.createEffect(Integer.MAX_VALUE, speedMultiplier));
			Messenger.info(player, "Wir werden jetzt schneller, yehaw!");
		});
	}

	/**
	 * Inner class that handles the conversation prompt for setting the speed multiplier.
	 */
	public static class SpeedPrompt extends SimplePrompt {

		/**
		 * Constructs a new SpeedPrompt with a default prefix.
		 */
		public SpeedPrompt() {
			super(true);
		}

		/**
		 * Gets the prompt message to display to the player.
		 *
		 * @param context The conversation context
		 * @return The prompt message asking for speed multiplier
		 */
		@Override
		protected String getPrompt(ConversationContext context) {
			return "Wie stark soll die Geschwindigkeit multipliziert werden?";
		}

		/**
		 * Gets the prefix to display before the prompt message.
		 *
		 * @return The prefix for the conversation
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
		 * @param invalidInput The invalid input string
		 * @return A message indicating the input was invalid
		 */
		@Override
		protected String getFailedValidationText(ConversationContext context, String invalidInput) {
			return "Ungültige Zahl: '" + invalidInput + "'. Bitte gebe eine gültige Zahl ein.";
		}

		/**
		 * Called when the input is valid.
		 *
		 * @param conversationContext The conversation context
		 * @param s                   The valid input
		 * @return The end of the conversation
		 */
		@Override
		protected @Nullable Prompt acceptValidatedInput(@NotNull ConversationContext conversationContext, @NotNull String s) {
			int speedMultiplier = Integer.parseInt(s);

			GameSettings.getInstance().saveSetting(SpeedSetting.class, speedMultiplier);
			CompSound.ENTITY_PLAYER_LEVELUP.play(getPlayer(conversationContext));

			return END_OF_CONVERSATION;
		}
	}
}
