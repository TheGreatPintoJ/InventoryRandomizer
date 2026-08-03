package me.pintoadmin.inventoryRandomizer;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class RandomDropsCommand implements CommandExecutor {
    private final RandomDrops randomDrops;
    private final InventoryRandomizer plugin;

    public RandomDropsCommand(RandomDrops randomDrops, InventoryRandomizer plugin) {
        this.randomDrops = randomDrops;
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        randomDrops.staticDrops = args[0].equalsIgnoreCase("static");
        sender.sendMessage("Changed random drop type to: "+ (randomDrops.staticDrops ? "STATIC" : "RANDOM"));
        return true;
    }
}
