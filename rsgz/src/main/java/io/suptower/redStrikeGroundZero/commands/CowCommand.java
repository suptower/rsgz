package io.suptower.redStrikeGroundZero.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Cow;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CowCommand implements CommandExecutor, TabExecutor {
    @Override
    public boolean onCommand(@org.jetbrains.annotations.NotNull CommandSender sender, @org.jetbrains.annotations.NotNull Command command, @org.jetbrains.annotations.NotNull String label, @org.jetbrains.annotations.NotNull String @org.jetbrains.annotations.NotNull [] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cDieser Befehl kann nur von einem Spieler ausgeführt werden.");
            return true;
        }
        if (args.length > 1) {
            sender.sendMessage("§cVerwendung: /cow [baby]");
            return true;
        }

        boolean isBaby = args.length > 0 && args[0].equalsIgnoreCase("baby");

        Cow cow = player.getWorld().spawn(player.getLocation(), Cow.class);

        if (isBaby) {
            cow.setBaby();
        }

        cow.setMetadata("rsgz-cow", new FixedMetadataValue(io.suptower.redStrikeGroundZero.RedStrikeGroundZero.getInstance(), true));

        cow.setCustomName(ChatColor.RED + "RSGZ Kuh");
        cow.setCustomNameVisible(true);

        sender.sendMessage("§aEine Kuh wurde gespawnt" + (isBaby ? " (Baby)" : "") + "!");

        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@org.jetbrains.annotations.NotNull CommandSender sender, @org.jetbrains.annotations.NotNull Command command, @org.jetbrains.annotations.NotNull String label, @org.jetbrains.annotations.NotNull String @org.jetbrains.annotations.NotNull [] args) {
        if (args.length == 1) {
            List<String> completions = new ArrayList<>();
            if ("baby".startsWith(args[0].toLowerCase())) {
                completions.add("baby");
            }
            return completions;
        }
        return new ArrayList<>();
    }
}
