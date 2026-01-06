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
                if(task != null) break;
                task = new BukkitRunnable() {
                    @Override
                    public void run() {
                        plugin.getLogger().info("Randomizing inventories...");
                        for (Player player : Bukkit.getOnlinePlayers()) {
                            for (int slot = 0; slot < player.getInventory().getSize(); slot++) {
                                ItemStack existingItem = player.getInventory().getItem(slot);

                                if (existingItem != null && existingItem.getItemMeta() != null) {
                                    //plugin.getLogger().warning(existingItem.getItemMeta().getPersistentDataContainer().getKeys().toString());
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
                    }
                };
                task.runTaskTimer(plugin, 100L, delay);
                sender.sendMessage(ChatColor.GREEN+"Started InventoryRandomizer with delay of "+delay+" ticks");
                break;
            case "manual":
                plugin.getLogger().info("Randomizing inventories...");
                for (Player player : Bukkit.getOnlinePlayers()) {
                    for (int slot = 0; slot < player.getInventory().getSize(); slot++) {
                        ItemStack existingItem = player.getInventory().getItem(slot);

                        if (existingItem != null && existingItem.getItemMeta() != null) {
                            //plugin.getLogger().warning(existingItem.getItemMeta().getPersistentDataContainer().getKeys().toString());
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
