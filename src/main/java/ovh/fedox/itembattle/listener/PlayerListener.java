package ovh.fedox.itembattle.listener;


import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.*;
import org.bukkit.potion.PotionEffectType;
import org.mineacademy.fo.Common;
import org.mineacademy.fo.Messenger;
import org.mineacademy.fo.annotation.AutoRegister;
import org.mineacademy.fo.debug.Debugger;
import ovh.fedox.itembattle.config.GameSettings;
import ovh.fedox.itembattle.config.settings.impl.JokerSetting;
import ovh.fedox.itembattle.config.settings.impl.JumpBoostSetting;
import ovh.fedox.itembattle.config.settings.impl.PVPSetting;
import ovh.fedox.itembattle.config.settings.impl.SpeedSetting;
import ovh.fedox.itembattle.model.Teams;
import ovh.fedox.itembattle.task.AnimationTask;
import ovh.fedox.itembattle.task.TimerTask;
import ovh.fedox.itembattle.util.JokerUtil;

import java.util.UUID;

/**
 * PlayerListener.java - The player listener for the itembattle
 * <p>
 * Created on 3/19/2025 at 11:36 AM by Fedox.
 * Copyright © 2025 Fedox. All rights reserved.
 */

@AutoRegister
public final class PlayerListener implements Listener {

	/**
	 * Handle player joins {@link PlayerJoinEvent}
	 *
	 * @param event the player join event
	 */
	@EventHandler
	public void onPlayerJoin(PlayerJoinEvent event) {
		event.setJoinMessage(null);

		final Player player = event.getPlayer();

		player.setGameMode(GameMode.SURVIVAL);

		final UUID uuid = player.getUniqueId();

		Bukkit.broadcastMessage(Common.colorize("&8&l[&a+&8&l] &7" + player.getName()));


		Teams.Team team = Teams.getInstance().fromPlayer(uuid);

		if (team == null) {
			Teams.getInstance().createDefaultTeam(player);
			Messenger.info(player, "Du hast das Spiel betreten. Ein Standardteam wurde für dich erstellt.");
			Debugger.debug("team", "Default team created for player " + player.getName());
		} else {
			if (team.isDefaultTeam()) {
				Messenger.info(player, "Du hast das Spiel betreten. Ein Standardteam wurde für dich erstellt.");
			} else {
				Messenger.info(player, "Du hast das Spiel betreten. Du bist in Team " + team.getName() + ".");
			}
		}


		if (TimerTask.isGameRunning()) {
			Teams.Team teamFromPlayer = Teams.getInstance().fromPlayer(player.getUniqueId());

			if (teamFromPlayer != null) {
				String itemImage = AnimationTask.getInstance().getIcon(teamFromPlayer.getItemToCollect());
				BossBar bossBar = Bukkit.createBossBar(
						"§8» §7Suche nach: §a" + teamFromPlayer.getItemToCollect().name() + " §f" + itemImage + " §8«",
						BarColor.GREEN, BarStyle.SEGMENTED_10
				);
				bossBar.addPlayer(player);
				AnimationTask.getPlayerBossBar().put(player, bossBar);

				if (player.getInventory().contains(Material.BARRIER)) {
					return;
				}

				int maxJokers = (int) GameSettings.getInstance().getSetting(JokerSetting.class).getValue();
				int usedJokers = teamFromPlayer.getUsedJokers();

				if (usedJokers < maxJokers) {
					player.getInventory().addItem(JokerUtil.createJoker(maxJokers - usedJokers));
				}
			}
		}

		if (!TimerTask.isGameRunning()) {
			int x = (int) (Math.random() * 20);
			int z = (int) (Math.random() * 20);

			player.teleport(player.getWorld().getSpawnLocation().add(x, 0, z));
			player.getInventory().clear();

			player.setHealth(20);
			player.setFoodLevel(20);
		}

		int speedMultiplier = (int) GameSettings.getInstance().getSetting(SpeedSetting.class).getValue();

		player.removePotionEffect(PotionEffectType.SPEED);
		if (speedMultiplier != 0) {
			player.addPotionEffect(PotionEffectType.SPEED.createEffect(Integer.MAX_VALUE, speedMultiplier));
		}

		int jumpMultiplier = (int) GameSettings.getInstance().getSetting(JumpBoostSetting.class).getValue();

		player.removePotionEffect(PotionEffectType.JUMP_BOOST);
		if (jumpMultiplier != 0) {
			player.addPotionEffect(PotionEffectType.JUMP_BOOST.createEffect(Integer.MAX_VALUE, jumpMultiplier));
		}
	}

	/**
	 * Handle player quits {@link PlayerQuitEvent}
	 *
	 * @param event the player quit event
	 */
	@EventHandler
	public void onPlayerQuit(PlayerQuitEvent event) {
		event.setQuitMessage(null);

		final Player player = event.getPlayer();
		final UUID uuid = player.getUniqueId();

		Bukkit.broadcastMessage(Common.colorize("&8&l[&c-&8&l] &7" + player.getName()));

		Teams.Team team = Teams.getInstance().fromPlayer(uuid);

		if (!TimerTask.isGameRunning() && team != null) {
			if (team.isDefaultTeam()) {
				Teams.getTeams().remove(team);
				Teams.getPlayerTeams().remove(uuid);
				Debugger.debug("team", "Default team removed for player " + player.getName());
			}
		} else {
			if (TimerTask.isGameRunning()) {
				BossBar bossBar = AnimationTask.getPlayerBossBar().remove(player);
				if (bossBar != null) {
					bossBar.removePlayer(player);
				}
			}
		}
	}

	/**
	 * Handle player drops item {@link PlayerDropItemEvent}
	 *
	 * @param event the player drop item event
	 */
	@EventHandler
	public void onPlayerDropItem(PlayerDropItemEvent event) {
		if (!TimerTask.isGameRunning() && !event.getPlayer().hasPermission("itembattle.admin")) {
			event.setCancelled(true);
		}

		if (event.getItemDrop().getItemStack().getType() == Material.BARRIER) {
			event.setCancelled(true);
		}
	}

	/**
	 * Handle player trying to empty a bucket. {@link BlockPlaceEvent}
	 */
	@EventHandler
	public void onPlayerBucketEmpty(PlayerBucketEmptyEvent event) {
		if (event.getBucket() != Material.LAVA_BUCKET)
			return;

		Player player = event.getPlayer();

		Location location = event.getBlock().getLocation();
		for (Player nearbyPlayer : event.getPlayer().getWorld().getPlayers()) {
			if (nearbyPlayer.equals(event.getPlayer()))
				continue;

			if (nearbyPlayer.getLocation().distance(location) < 5) {
				event.setCancelled(true);
				player.sendMessage("§cDu kannst keine Lava in der Nähe von anderen Spielern ausleeren!");
				Common.log("Player " + player.getName() + " tried to empty lava near player " + nearbyPlayer.getName());
				return;
			}
		}

		Common.log("Player " + player.getName() + " emptied lava at " + location);
	}

	/**
	 * Handle player damage event. {@link EntityDamageEvent}
	 */
	@EventHandler
	public void onPlayerDamage(EntityDamageEvent event) {
		if (!TimerTask.isGameRunning() && event.getEntity().getType() == EntityType.PLAYER) {
			event.setCancelled(true);
		}
	}

	/**
	 * Handle entity damage by entity event. {@link EntityDamageByEntityEvent}
	 *
	 * @param event the entity damage by entity event
	 */
	@EventHandler
	public void onDamage(EntityDamageByEntityEvent event) {
		if (event.getEntity().getType() == EntityType.PLAYER && event.getDamager().getType() == EntityType.PLAYER) {
			boolean pvp = (boolean) GameSettings.getInstance().getSetting(PVPSetting.class).getValue();
			if (!pvp) {
				event.setCancelled(true);
			}
		}
	}

	/**
	 * Handle player respawns {@link PlayerRespawnEvent}
	 *
	 * @param event the player respawn event
	 */
	@EventHandler
	public void onPlayerRespawn(PlayerRespawnEvent event) {
		final Player player = event.getPlayer();

		JokerUtil.resetJoker(player);
	}

	/**
	 * Prevent players from moving {@link PlayerMoveEvent}
	 *
	 * @param event the player move event
	 */
	@EventHandler
	public void onPlayerMove(PlayerMoveEvent event) {
		if (!TimerTask.isGameRunning() && !event.getPlayer().hasPermission("itembattle.admin")) {
			Location to = event.getTo();
			Location from = event.getFrom();

			if (to.getBlockX() != from.getBlockX() || to.getBlockZ() != from.getBlockZ()) {
				event.setCancelled(true);
				Common.tellTimedNoPrefix(5, event.getPlayer(), "&8&l➽ &a&lItemBattle &8&l•&7 Du kannst dich nicht bewegen, wenn das Spiel nicht läuft!");
			}
		}
	}

	/**
	 * Handle player right click event. {@link PlayerInteractEvent}
	 *
	 * @param event the player interact event
	 */
	@EventHandler
	public void onPlayerRightClick(PlayerInteractEvent event) {
		if (event.getAction() == Action.RIGHT_CLICK_AIR) {
			if (event.getItem() != null && event.getItem().getType() == Material.BARRIER) {

				JokerUtil.useJoker(event.getPlayer());
			}
		}
	}

}
