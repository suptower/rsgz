package io.suptower.redStrikeGroundZero.listener;

import org.bukkit.Material;
import org.bukkit.entity.Cow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;

public class EntityListener implements Listener {
    @EventHandler
    public void onEntityRightClick(PlayerInteractEntityEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) return;
        Player player = event.getPlayer();
        Entity entity = event.getRightClicked();

        if (entity instanceof Cow cow && entity.hasMetadata("rsgz-cow") && player.getInventory().getItemInMainHand().getType() == Material.BUCKET) {
            cow.getWorld().strikeLightning(cow.getLocation());
        }
    }
}
