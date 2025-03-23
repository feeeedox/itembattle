package ovh.fedox.itembattle.menu;


import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.mineacademy.fo.menu.MenuPagged;
import org.mineacademy.fo.menu.model.ItemCreator;
import org.mineacademy.fo.remain.CompMaterial;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.model.Teams;

/**
 * TeamsMenu.java - Menu for teams
 * <p>
 * Created on 3/19/2025 at 11:59 AM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class TeamsMenu extends MenuPagged<Teams.Team> {

	/**
	 * Create a new menu
	 */
	public TeamsMenu() {
		super(9 * 4, Teams.getTeams());
		setSize(9 * 4);
		setTitle("Teams");
	}

	/**
	 * Convert the given object into an item
	 *
	 * @param item the given object, for example Arena
	 * @return the item. {@link ItemStack}
	 */
	@Override
	protected ItemStack convertToItemStack(Teams.Team item) {

		String playersInTeam = item.getMembers().stream().map(member -> Remain.getOfflinePlayerByUUID(member).getName()).reduce((a, b) -> a + ", " + b).orElse("");

		return ItemCreator.of(CompMaterial.PLAYER_HEAD)
				.skullOwner(Remain.getOfflinePlayerByUUID(item.getLeader()).getName())
				.name("&7" + item.getIdentifier())
				.lore(
						"&8&m------------------------",
						"&7Name: &f" + item.getName(),
						"&7Teamleader: &f" + Remain.getOfflinePlayerByUUID(item.getLeader()).getName(),
						"&7Derzeitiges Item: &f" + item.getItemToCollect().name(),
						"&7Punkte: &f" + item.getCollectedItems(),
						"&7Genutzte Joker: &f" + item.getUsedJokers(),
						"&8&m------------------------",
						"&7Mitglieder: &f" + playersInTeam
				)
				.make();
	}

	/**
	 * What happens when a player clicks on an item
	 *
	 * @param player the player who clicked
	 * @param item   the clicked item
	 * @param click  the click type
	 */
	@Override
	protected void onPageClick(Player player, Teams.Team item, ClickType click) {
	}

	/**
	 * Can the player go to the next page?
	 *
	 * @return true if can go to the next page
	 */
	@Override
	protected boolean canShowNextButton() {
		return true;
	}

	/**
	 * Can the player go to the previous page?
	 *
	 * @return true if can go to the previous page
	 */
	@Override
	protected boolean canShowPreviousButton() {
		return true;
	}

}
