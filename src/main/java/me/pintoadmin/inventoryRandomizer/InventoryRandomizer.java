package me.pintoadmin.inventoryRandomizer;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

public final class InventoryRandomizer extends JavaPlugin {

    @Override
    public void onEnable() {
        RandomInventoryCommand command = new RandomInventoryCommand(this);
        RandomInventoryCompleter completer = new RandomInventoryCompleter();

        getCommand("inventoryrandomizer").setExecutor(command);
        getCommand("inventoryrandomizer").setTabCompleter(completer);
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

}
