package me.pintoadmin.inventoryRandomizer;

import org.bukkit.*;
import org.bukkit.command.*;
import org.bukkit.entity.*;
import org.jetbrains.annotations.*;

import java.util.*;

public class RandomInventoryCompleter implements TabCompleter {
    @Nullable
    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        List<String> options = new ArrayList<>();
        if(args.length == 1){
            options = List.of("start", "stop", "delay", "manual");
        } else {
            if(args[0].equalsIgnoreCase("start") || args[0].equalsIgnoreCase("manual")){
                for (Player player : Bukkit.getOnlinePlayers()) {
                    options.add(player.getName());
                }
            } else if(args[0].equalsIgnoreCase("delay")) options = List.of("<ticks>");
        }
        return options.stream()
                .filter(s -> s.toLowerCase().startsWith(args[args.length - 1].toLowerCase()))
                .toList();
    }
}
