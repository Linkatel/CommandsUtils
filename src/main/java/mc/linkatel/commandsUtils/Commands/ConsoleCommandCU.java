package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class ConsoleCommandCU implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "cu_rl")) return true;

        if (args.length == 1 && args[0].equalsIgnoreCase("rl")) {
            CommandsUtils.getInstance().reloadConfig();
            CommandsUtils.getInstance().getLogger().info("Configuration reloaded!");
            sender.sendMessage("§aConfiguration reloaded!");
            return true;
        }
        sender.sendMessage("§cUsage: /cu rl");
        return true;
    }
}
