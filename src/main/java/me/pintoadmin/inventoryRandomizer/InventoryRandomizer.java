package me.pintoadmin.inventoryRandomizer;

import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;
import java.util.logging.Logger;

public final class InventoryRandomizer extends JavaPlugin {

    @Override
    public void onEnable() {
        RandomInventoryCommand command = new RandomInventoryCommand(this);
        RandomInventoryCompleter completer = new RandomInventoryCompleter();
        RandomDrops randomDrops = new RandomDrops();
        RandomDropsCommand randomDropsCommand = new RandomDropsCommand(randomDrops, this);
        getCommand("inventoryrandomizer").setExecutor(command);
        getCommand("inventoryrandomizer").setTabCompleter(completer);
        getCommand("randomdrops").setExecutor(randomDropsCommand);
        getServer().getPluginManager().registerEvents(randomDrops, this);
    }

    @Override
    public void onDisable() {}

    // Source - https://stackoverflow.com/a
    // Posted by Eldelshell, modified by community. See post 'Timeline' for change history
    // Retrieved 2026-01-06, License - CC BY-SA 3.0

    public static <T extends Enum<?>> T randomEnum(Class<T> clazz){
        int x = new Random().nextInt(clazz.getEnumConstants().length);
        return clazz.getEnumConstants()[x];
    }

    public static Material getRandomItem(){
        Material randomType = InventoryRandomizer.randomEnum(Material.class);
        int attempts = 0;
        while (randomType.toString().contains("LEGACY") && attempts++ < 10)
            randomType = InventoryRandomizer.randomEnum(Material.class);

        return randomType;
    }
}
