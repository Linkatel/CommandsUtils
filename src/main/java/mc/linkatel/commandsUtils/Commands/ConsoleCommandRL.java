package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ConsoleCommandRL implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "rl")) return true;

        CommandsUtils.getInstance().getServer().dispatchCommand(Bukkit.getConsoleSender(), "reload confirm");
        CommandsUtils.getInstance().getLogger().info("Reload complete");
        return true;
    }
}
