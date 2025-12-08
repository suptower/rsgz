package io.suptower.redStrikeGroundZero.commands;

import io.suptower.redStrikeGroundZero.RedStrikeGroundZero;
import org.bukkit.command.CommandExecutor;

public class StartCommand implements CommandExecutor {

    @Override
    public boolean onCommand(org.bukkit.command.CommandSender sender, org.bukkit.command.Command command, String label, String[] args) {
        // Command logic to start the game would go here
        RedStrikeGroundZero.getInstance().getGameManager().startGame();
        sender.sendMessage("§aRSGZ gestartet!");
        return true;
    }
}
