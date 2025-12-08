package io.suptower.redStrikeGroundZero.world;

import io.suptower.redStrikeGroundZero.RedStrikeGroundZero;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.WorldType;

public class WorldManager {

    private final RedStrikeGroundZero plugin;

    public WorldManager(RedStrikeGroundZero plugin) {
        this.plugin = plugin;
    }

    public World createNewWorld(String name) {
        WorldCreator worldCreator = new WorldCreator(name);
        worldCreator.environment(World.Environment.NORMAL);
        worldCreator.type(WorldType.NORMAL);

        return Bukkit.createWorld(worldCreator);
    }
}
