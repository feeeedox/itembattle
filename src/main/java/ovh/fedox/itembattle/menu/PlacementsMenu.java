package ovh.fedox.itembattle.menu;

import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.mineacademy.fo.menu.Menu;
import org.mineacademy.fo.menu.MenuPagged;
import org.mineacademy.fo.menu.button.Button;
import org.mineacademy.fo.menu.button.ButtonMenu;
import org.mineacademy.fo.menu.button.annotation.Position;
import org.mineacademy.fo.menu.model.ItemCreator;
import org.mineacademy.fo.remain.CompMaterial;
import org.mineacademy.fo.remain.Remain;
import ovh.fedox.itembattle.model.Teams;

/**
 * PlacementsMenu.java -
 * <p>
 * Created on 3/23/2025 at 4:13 PM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

public class PlacementsMenu extends Menu {

	@Position(9 + 3)
	private final Button top3Button;

	@Position(9 + 5)
	private final Button topOtherButton;

	/**
	 * Create a new menu
	 *
	 * @param player the player viewing the menu.
	 */
	public PlacementsMenu(Player player) {
		this.setTitle("Platzierungen");
		this.setSize(9 * 3);
		this.setViewer(player);

		this.top3Button = new Button() {
			@Override
			public void onClickedInMenu(Player player, Menu menu, ClickType click) {
				new Top3PlacementsMenu().displayTo(player);
			}

			@Override
			public ItemStack getItem() {
				return ItemCreator.of(CompMaterial.PLAYER_HEAD, "&8» &aTop 3 Teams")
						.skullUrl("http://textures.minecraft.net/texture/d9b30303f94e7c785a31e5727a9381535daf4753449ea41db746e1234e9dd2b5")
						.make();
			}
		};

		this.topOtherButton = new ButtonMenu(new OtherPlacementsMenu(), ItemCreator.of(CompMaterial.PLAYER_HEAD, "&8» &aAndere Teams")
				.skullUrl("http://textures.minecraft.net/texture/1896d392d3bee2697453ad12a300db9735d9accfb7e3492c25a86627590479f5")
				.make());
	}

	/**
	 * Create a new menu instance
	 *
	 * @return the new menu
	 */
	@Override
	public Menu newInstance() {
		return new PlacementsMenu(getViewer());
	}

	public class Top3PlacementsMenu extends Menu {

		/**
		 * Create a new menu
		 */
		public Top3PlacementsMenu() {
			super(
					PlacementsMenu.this
			);
			setTitle("Top 3 Teams");
			setSize(9 * 3);

			Teams.Team[] topTeams = Teams.getTeams().stream()
					.sorted((team1, team2) -> Integer.compare(team2.getCollectedItems(), team1.getCollectedItems()))
					.limit(3)
					.toArray(Teams.Team[]::new);

			for (int i = 0; i < topTeams.length; i++) {
				final int placement = i + 1;
				final Teams.Team team = topTeams[i];
				final OfflinePlayer leader = Remain.getOfflinePlayerByUUID(team.getLeader());
				final String playersInTeam = team.getMembers().stream()
						.map(member -> Remain.getOfflinePlayerByUUID(member).getName())
						.reduce((a, b) -> a + ", " + b)
						.orElse("");

				String placementPrefix = "";
				String headUrl = "";
				CompMaterial material = CompMaterial.PLAYER_HEAD;

				if (placement == 1) {
					placementPrefix = "&e#1 &6";
					headUrl = "http://textures.minecraft.net/texture/a8432a5756a04ebf062d72a6f31bd62e8f4d82a92120336ae1972fe18d3870ba";
				} else if (placement == 2) {
					placementPrefix = "&7#2 &f";
					headUrl = "http://textures.minecraft.net/texture/7e50c7097994313d9432142da7651dc6dd633587e2e1dd9a562abbc7878efb65";
				} else if (placement == 3) {
					placementPrefix = "&6#3 &c";
					headUrl = "http://textures.minecraft.net/texture/5dd22db8c6e238fb8cc0819d02a65403297d63b67c6c7ce6b43bc829189837f4";
				}

				int slot = 9 + (i + 1) * 2;

				String finalPlacementPrefix = placementPrefix;

				String finalHeadUrl = headUrl;
				registerButton(new Button(slot) {
					@Override
					public void onClickedInMenu(Player player, Menu menu, ClickType click) {
					}

					@Override
					public ItemStack getItem() {
						return ItemCreator.of(material)
								.skullUrl(finalHeadUrl)
								.name(finalPlacementPrefix + team.getName() + " &8»")
								.lore(
										"&8&m------------------------",
										"&7Name: &f" + team.getName(),
										"&7Platzierung: &f" + placement + ". Platz",
										"&7Punkte: &f" + team.getCollectedItems(),
										"&7Genutzte Joker: &f" + team.getUsedJokers(),
										"&8&m------------------------",
										"&7Mitglieder: &f" + playersInTeam
								)
								.make();
					}
				});
			}
		}

		/**
		 * Create a new menu instance
		 *
		 * @return the new menu
		 */
		@Override
		public Menu newInstance() {
			return new Top3PlacementsMenu();
		}
	}

	public class OtherPlacementsMenu extends MenuPagged<Teams.Team> {
		private final Teams.Team[] sortedTeams;

		/**
		 * Create a new menu
		 */
		public OtherPlacementsMenu() {
			super(9 * 4,
					PlacementsMenu.this,
					Teams.getTeams().stream()
							.sorted((team1, team2) -> Integer.compare(team2.getCollectedItems(), team1.getCollectedItems()))
							.skip(3)
							.toArray(Teams.Team[]::new)
			);
			setSize(9 * 4);
			setTitle("Teams");

			this.sortedTeams = Teams.getTeams().stream()
					.sorted((team1, team2) -> Integer.compare(team2.getCollectedItems(), team1.getCollectedItems()))
					.toArray(Teams.Team[]::new);
		}

		/**
		 * Convert the given object into an item
		 *
		 * @param item the given object, for example Arena
		 * @return the item. {@link ItemStack}
		 */
		@Override
		protected ItemStack convertToItemStack(Teams.Team item) {
			final OfflinePlayer leader = Remain.getOfflinePlayerByUUID(item.getLeader());
			final String playersInTeam = item.getMembers().stream()
					.map(member -> Remain.getOfflinePlayerByUUID(member).getName())
					.reduce((a, b) -> a + ", " + b)
					.orElse("");

			int placement = 0;
			for (int i = 0; i < sortedTeams.length; i++) {
				if (sortedTeams[i].equals(item)) {
					placement = i + 1;
					break;
				}
			}

			String placementPrefix = "&8#" + placement + " &7";

			return ItemCreator.of(CompMaterial.PLAYER_HEAD)
					.name(placementPrefix + item.getName() + " &8»")
					.lore(
							"&8&m------------------------",
							"&7Name: &f" + item.getName(),
							"&7Platzierung: &f" + placement + ". Platz",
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
	}
}

