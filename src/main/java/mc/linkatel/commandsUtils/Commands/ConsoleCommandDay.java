package mc.linkatel.commandsUtils.Commands;


import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class ConsoleCommandDay implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "day")) return true;

        CommandsUtils.getInstance().getServer().dispatchCommand(Bukkit.getConsoleSender(), "time set day");

        return true;
    }
}
