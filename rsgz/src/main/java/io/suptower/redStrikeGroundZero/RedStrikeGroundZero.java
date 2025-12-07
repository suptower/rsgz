package io.suptower.redStrikeGroundZero;

import org.bukkit.plugin.java.JavaPlugin;

public final class RedStrikeGroundZero extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getLogger().info("[RedStrikeGroundZero] Plugin has been enabled!");

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        getLogger().info("[RedStrikeGroundZero] Plugin has been disabled!");
    }
}
