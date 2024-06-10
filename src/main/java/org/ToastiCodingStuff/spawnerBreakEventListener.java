package org.ToastiCodingStuff;

import com.jeff_media.customblockdata.CustomBlockData;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static com.jeff_media.customblockdata.CustomBlockData.hasCustomBlockData;

public class spawnerBreakEventListener implements Listener {

    private final spawnerMain spawnerMain;

    public spawnerBreakEventListener(org.ToastiCodingStuff.spawnerMain spawnerMain){
        this.spawnerMain = spawnerMain;
    }

    @EventHandler
    public void onBlockBreakEvent(BlockBreakEvent event){
        NamespacedKey key = new NamespacedKey(spawnerMain, "uses-left");
        if(event.getBlock().getBlockData().getMaterial() == Material.SPAWNER){
            PersistentDataContainer container = new CustomBlockData(event.getBlock(), spawnerMain);
            event.getPlayer().sendMessage("" + container.isEmpty());
            if (container.isEmpty()) {
                Random r = new Random();
                int randomInt = r.nextInt(100) + 1;
                if (randomInt < 50) {
                    ItemStack is = new ItemStack(Material.SPAWNER);
                    ItemMeta im = is.getItemMeta();
                    List<String> uses = Arrays.asList("Uses Left:", "5");
                    im.setLore(uses);
                    im.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, 5);
                    is.setItemMeta(im);
                    event.getPlayer().getWorld().dropItem(event.getBlock().getLocation().add(0, 0.5, 0), is);
                }
            }else {
                int usesLeft = container.get(key, PersistentDataType.INTEGER);
                if (usesLeft == 0){
                    event.getPlayer().sendMessage(ChatColor.LIGHT_PURPLE + "Spawner: Sorry your Spawner broke.");
                }else {
                    ItemStack is = new ItemStack(Material.SPAWNER);
                    ItemMeta im = is.getItemMeta();
                    String usesss = String.valueOf(usesLeft - 1);
                    List<String> uses = Arrays.asList("Uses Left:", usesss);
                    im.setLore(uses);
                    im.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, usesLeft - 1);
                    is.setItemMeta(im);
                    event.getPlayer().getWorld().dropItem(event.getBlock().getLocation().add(0, 0.5, 0), is);
                }
            }
        }
    }

    @EventHandler
    public void onBlockPlaceEvent(BlockPlaceEvent event){
        if (event.getBlock().getBlockData().getMaterial() == Material.SPAWNER){
            NamespacedKey key = new NamespacedKey(spawnerMain, "uses-left");
            ItemStack is = event.getItemInHand();
            PersistentDataContainer usesLeft = is.getItemMeta().getPersistentDataContainer();
            int usesLeftT = usesLeft.get(key, PersistentDataType.INTEGER);
            PersistentDataContainer container = new CustomBlockData(event.getBlockPlaced(), spawnerMain);
            container.set(key, PersistentDataType.INTEGER, usesLeftT);
        }
    }
}
