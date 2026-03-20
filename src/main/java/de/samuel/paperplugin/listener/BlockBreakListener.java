package de.samuel.paperplugin.listener;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

public class BlockBreakListener implements Listener {

    private final Map<Material, Material> dropMap;

    public BlockBreakListener(Map<Material, Material> dropMap) {
        this.dropMap = dropMap;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent blockBreakEvent) {

        Material blockType = blockBreakEvent.getBlock().getType();
        Material dropType = dropMap.get(blockType);
        /* var itemInHand = blockBreakEvent.getPlayer().getInventory().getItemInMainHand();

        if(blockBreakEvent.getBlock().getDrops(itemInHand).isEmpty()){
            blockBreakEvent.setDropItems(false);
            return;
        }
        */

        blockBreakEvent.setDropItems(false);

        Location dropLocation = blockBreakEvent.getBlock().getLocation().add(0.5, 0.2, 0.5);
        blockBreakEvent.getBlock().getWorld().dropItem(dropLocation, new ItemStack(dropType));
    }
}
