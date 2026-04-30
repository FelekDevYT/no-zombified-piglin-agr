package me.felek.antipigzombyagr.listener;

import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;

public class NoAgrListener implements Listener {
    @EventHandler
    public void onTarget(EntityTargetLivingEntityEvent event) {
        if (event.getEntityType() == EntityType.ZOMBIFIED_PIGLIN && event.getTarget() instanceof Player) {
            event.setCancelled(true);
        }
    }
}
