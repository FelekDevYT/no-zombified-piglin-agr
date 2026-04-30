package me.felek.antipigzombyagr;

import me.felek.antipigzombyagr.listener.NoAgrListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class Antipigzombyagr extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new NoAgrListener(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
