package me.pintoadmin.inventoryRandomizer;

import org.bukkit.*;
import org.bukkit.command.*;
import org.bukkit.entity.*;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.*;
import org.bukkit.persistence.*;
import org.bukkit.scheduler.*;
import org.jetbrains.annotations.*;

import javax.xml.stream.events.*;
import java.util.*;

public class RandomInventoryCommand implements CommandExecutor {
    private final InventoryRandomizer plugin;
    private int delay = 2400;
    private BukkitRunnable task;

    private final NamespacedKey randomKey;

    public RandomInventoryCommand(InventoryRandomizer plugin) {
        this.plugin = plugin;
        randomKey = new NamespacedKey(plugin, "isRandomItem");
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(args.length < 1){
            sender.sendMessage("Usage: /ri [start|stop|delay]");
            return true;
        }
        switch(args[0]){
            case "start":
                if(task != null && !task.isCancelled()) break;

                List<Player> playersList;
                if(args.length > 1){
                    playersList = new ArrayList<>();
                    for(int i = 1; i < args.length; i++){
                        if(Bukkit.getPlayer(args[i]) != null){
                            playersList.add(Bukkit.getPlayer(args[i]));
                        }
                    }
                } else {
                    playersList = (List<Player>) Bukkit.getOnlinePlayers();
                }

                task = new BukkitRunnable() {
                    @Override
                    public void run() {
                        plugin.getLogger().info("Randomizing inventories...");
                        for (Player player : playersList) {
                            for (int slot = 0; slot < player.getInventory().getSize(); slot++) {
                                ItemStack existingItem = player.getInventory().getItem(slot);

                                if (existingItem != null && existingItem.getItemMeta() != null) {
                                    if (!Boolean.TRUE.equals(existingItem.getItemMeta().getPersistentDataContainer().get(randomKey, PersistentDataType.BOOLEAN)))
                                        continue;
                                }

                                Material randomType = InventoryRandomizer.randomEnum(Material.class);
                                int attempts = 0;
                                while (randomType.toString().contains("LEGACY") && attempts++ < 10) {
                                    randomType = InventoryRandomizer.randomEnum(Material.class);
                                }
                                if (randomType == null) randomType = Material.AIR;

                                int randomAmount = 1;
                                try {
                                    randomAmount = new Random().nextInt(randomType.getMaxStackSize());
                                } catch (Exception ignored) {}

                                if (existingItem == null) {
                                    existingItem = new ItemStack(randomType, randomAmount);
                                    if (existingItem.getItemMeta() != null) {
                                        ItemMeta meta = existingItem.getItemMeta();
                                        meta.getPersistentDataContainer().set(randomKey, PersistentDataType.BOOLEAN, true);
                                        existingItem.setItemMeta(meta);
                                    }
                                    player.getInventory().setItem(slot, existingItem);
                                } else {
                                    existingItem.setType(randomType);
                                    if (existingItem.getItemMeta() != null) {
                                        ItemMeta meta = existingItem.getItemMeta();
                                        meta.getPersistentDataContainer().set(randomKey, PersistentDataType.BOOLEAN, true);
                                        existingItem.setItemMeta(meta);
                                    }
                                    if(existingItem.getType() != Material.AIR) existingItem.setAmount(randomAmount);
                                }
                            }
                        }
                    }
                };
                task.runTaskTimer(plugin, 100L, delay);
                sender.sendMessage(ChatColor.GREEN+"Started InventoryRandomizer with delay of "+delay+" ticks");
                sender.sendMessage(ChatColor.YELLOW+"Players: ");
                playersList.forEach(p -> sender.sendMessage(ChatColor.YELLOW+" - "+p.getName()));
                break;
            case "manual":
                List<Player> manualPlayersList;
                if(args.length > 1){
                    manualPlayersList = new ArrayList<>();
                    for(int i = 1; i < args.length; i++){
                        if(Bukkit.getPlayer(args[i]) != null){
                            manualPlayersList.add(Bukkit.getPlayer(args[i]));
                        }
                    }
                } else {
                    manualPlayersList = (List<Player>) Bukkit.getOnlinePlayers();
                }
                plugin.getLogger().info("Randomizing inventories...");
                for (Player player : manualPlayersList) {
                    for (int slot = 0; slot < player.getInventory().getSize(); slot++) {
                        ItemStack existingItem = player.getInventory().getItem(slot);

                        if (existingItem != null && existingItem.getItemMeta() != null) {
                            if (!Boolean.TRUE.equals(existingItem.getItemMeta().getPersistentDataContainer().get(randomKey, PersistentDataType.BOOLEAN)))
                                continue;
                        }

                        Material randomType = InventoryRandomizer.randomEnum(Material.class);
                        int attempts = 0;
                        while (randomType.toString().contains("LEGACY") && attempts++ < 10) {
                            randomType = InventoryRandomizer.randomEnum(Material.class);
                        }
                        if (randomType == null) randomType = Material.AIR;

                        int randomAmount = 1;
                        try {
                            randomAmount = new Random().nextInt(randomType.getMaxStackSize());
                        } catch (Exception ignored) {}

                        if (existingItem == null) {
                            existingItem = new ItemStack(randomType, randomAmount);
                            if (existingItem.getItemMeta() != null) {
                                ItemMeta meta = existingItem.getItemMeta();
                                meta.getPersistentDataContainer().set(randomKey, PersistentDataType.BOOLEAN, true);
                                existingItem.setItemMeta(meta);
                            }
                            player.getInventory().setItem(slot, existingItem);
                        } else {
                            existingItem.setType(randomType);
                            if (existingItem.getItemMeta() != null) {
                                ItemMeta meta = existingItem.getItemMeta();
                                meta.getPersistentDataContainer().set(randomKey, PersistentDataType.BOOLEAN, true);
                                existingItem.setItemMeta(meta);
                            }
                            existingItem.setAmount(randomAmount);
                        }
                    }
                }
                sender.sendMessage(ChatColor.YELLOW+"Randomized players inventories: ");
                manualPlayersList.forEach(p -> sender.sendMessage(ChatColor.YELLOW+" - "+p.getName()));
                break;
            case "stop":
                if(task == null) break;
                task.cancel();
                sender.sendMessage(ChatColor.GREEN+"Stopped InventoryRandomizer");
                break;
            case "delay":
                if(args.length != 2){
                    sender.sendMessage("Usage: /ri [start|stop|delay]");
                    return true;
                }
                delay = Integer.parseInt(args[1]);
                sender.sendMessage(ChatColor.GREEN+"Set InventoryRandomizer delay to "+delay+" ticks");
                break;
            default:
                sender.sendMessage("Usage: /ri [start|stop|delay]");
                return true;
        }
        return true;
    }
}
