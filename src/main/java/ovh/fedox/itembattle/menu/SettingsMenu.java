package ovh.fedox.itembattle.menu;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.mineacademy.fo.Common;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.conversation.SimplePrompt;
import org.mineacademy.fo.menu.Menu;
import org.mineacademy.fo.menu.button.Button;
import org.mineacademy.fo.menu.model.ItemCreator;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.config.settings.Setting;

/**
 * SettingsMenu.java - The central menu for settings
 * <p>
 * Created on 3/17/2025 at 1:08 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class SettingsMenu extends Menu {

	/**
	 * Create a new settings menu
	 *
	 * @param player the player viewing the menu.
	 */
	public SettingsMenu(Player player) {
		this.setTitle("Einstellungen");
		this.setSize(9 * 5);
		this.setViewer(player);

		GameSettings gameSettings = GameSettings.getInstance();

		gameSettings.getSettings().forEach((clazz) -> {
			try {
				Setting setting = gameSettings.getSetting(clazz);

				if (setting == null) {
					Common.log("Setting is null for class " + clazz.getSimpleName());
					return;
				}

				this.registerButton(new Button(setting.getSlot()) {

					@Override
					public void onClickedInMenu(Player player, Menu menu, ClickType click) {
						try {
							SimplePrompt prompt = setting.getPrompt().newInstance();

							if (setting.getPrompt() != null) {
								prompt.show(player);
							}

							player.closeInventory();
						} catch (Throwable t) {
							player.closeInventory();
							Common.logFramed("Error while opening prompt for setting " + setting.getName(), "" + t);
							Messenger.error(player, "Ein Fehler ist aufgetreten.");
						}
					}

					@Override
					public ItemStack getItem() {
						Setting currentSetting = gameSettings.getSetting(clazz);
						Object value = currentSetting != null ? currentSetting.getValue() : "N/A";

						return ItemCreator.of(setting.getMaterial())
								.name("&8» &a" + setting.getName())
								.lore(
										"&7" + setting.getDescription(),
										"",
										"&7Aktueller Wert: &a" + value,
										"&7Klicke um zu ändern"
								)
								.make();
					}
				});
			} catch (Throwable t) {
				Common.logFramed("Error while registering setting " + clazz.getSimpleName(), "" + t);
			}
		});
	}

	/**
	 * Create a new menu instance
	 *
	 * @return the new menu instance
	 */
	@Override
	public Menu newInstance() {
		return new SettingsMenu(this.getViewer());
	}

}