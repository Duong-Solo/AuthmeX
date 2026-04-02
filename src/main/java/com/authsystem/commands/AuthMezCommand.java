package com.authsystem.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class AuthMezCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player) sender;
            if (command.getName().equalsIgnoreCase("forcelogin")) {
                // Logic to force a player to login
                // This is a placeholder example
                player.sendMessage("You have been forced to login!");
                // Add login logic here
                return true;
            }
        }
        return false;
    }
}