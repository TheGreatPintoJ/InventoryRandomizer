package me.pintoadmin.inventoryRandomizer;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockType;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Item;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import static org.bukkit.Bukkit.getLogger;

public class RandomDrops implements Listener {
    private final int maxDrops = 999;
    public boolean staticDrops = true;
    private final Random rand;
    public RandomDrops(){
        rand = new Random();
    }

    private Map<EntityType, Material> entityDrops = new HashMap<>();
    private Map<Material, Material> blockDrops = new HashMap<>();

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event){
        Location loc = event.getBlock().getLocation();
        event.setDropItems(false);
        Material m;
        getLogger().warning("Event details: "+staticDrops+":"+event.getBlock().getType()+":"+blockDrops);
        if(staticDrops && blockDrops.containsKey(event.getBlock().getType()))
            m = blockDrops.get(event.getBlock().getType());
        else {
            m = InventoryRandomizer.getRandomItem();
            blockDrops.put(event.getBlock().getType(), m);
        }

        int amnt = rand.nextInt(1, maxDrops);
        for (int i = 0; i <= amnt; i++)
            loc.getWorld().spawn(loc, Item.class, (e) -> e.setItemStack(new ItemStack(m)));
    }
    @EventHandler
    public void onMobDeath(EntityDeathEvent event) {
        event.getDrops().clear();
        Location loc = event.getEntity().getLocation();
        Material m;
        getLogger().warning("Event details: "+staticDrops+":"+event.getEntityType()+":"+entityDrops);
        if(staticDrops && entityDrops.containsKey(event.getEntityType()))
            m = entityDrops.get(event.getEntityType());
        else {
            m = InventoryRandomizer.getRandomItem();
            entityDrops.put(event.getEntityType(), m);
        }

        int amnt = rand.nextInt(1, maxDrops);
        for (int i = 0; i <= amnt; i++)
            loc.getWorld().spawn(loc, Item.class, (e) -> e.setItemStack(new ItemStack(m)));
    }
}