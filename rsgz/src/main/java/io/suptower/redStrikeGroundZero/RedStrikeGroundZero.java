package io.suptower.redStrikeGroundZero;

import io.suptower.redStrikeGroundZero.commands.CowCommand;
import io.suptower.redStrikeGroundZero.game.GameManager;
import io.suptower.redStrikeGroundZero.listener.EntityListener;
import io.suptower.redStrikeGroundZero.players.PlayerManager;
import io.suptower.redStrikeGroundZero.world.WorldManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;

public final class RedStrikeGroundZero extends JavaPlugin {
    private static RedStrikeGroundZero instance;
    private GameManager gameManager;
    private PlayerManager playerManager;
    private WorldManager worldManager;

    @Override
    public void onEnable() {
        // Plugin startup logic
        instance = this;
        this.gameManager = new GameManager(this);
        this.playerManager = new PlayerManager();
        this.worldManager = new WorldManager(this);

        getServer().getPluginManager().registerEvents(new EntityListener(), this);
        Objects.requireNonNull(getCommand("rsgz-cow")).setExecutor(new CowCommand());

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        getLogger().info("[RedStrikeGroundZero] Plugin has been disabled!");
    }

    public static RedStrikeGroundZero getInstance() {
        return instance;
    }

    public GameManager getGameManager() {
        return gameManager;
    }
}
