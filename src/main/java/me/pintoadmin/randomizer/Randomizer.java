package me.pintoadmin.randomizer;

import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

public final class Randomizer extends JavaPlugin {

    @Override
    public void onEnable() {
        RandomInventoryCommand randomInventoryCommand = new RandomInventoryCommand(this);
        RandomInventoryCompleter randomInventoryCompleter = new RandomInventoryCompleter();
        RandomDrops randomDrops = new RandomDrops();
        RandomDropsCommand randomDropsCommand = new RandomDropsCommand(randomDrops);
        getCommand("randominventory").setExecutor(randomInventoryCommand);
        getCommand("randominventory").setTabCompleter(randomInventoryCompleter);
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
        Material randomType = Randomizer.randomEnum(Material.class);
        int attempts = 0;
        while (randomType.toString().contains("LEGACY") && attempts++ < 10)
            randomType = Randomizer.randomEnum(Material.class);

        return randomType;
    }
}
