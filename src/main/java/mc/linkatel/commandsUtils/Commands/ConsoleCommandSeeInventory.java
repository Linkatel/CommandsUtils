package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ConsoleCommandSeeInventory implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "invsee")) return true;

        if (sender instanceof Player player) {
            if (args.length != 1) {
                player.sendMessage("§cTo use the command, type §o/invsee [player]");
            } else {
                for (Player players : Bukkit.getOnlinePlayers()) {
                    if (args[0].equals(players.getName())) {
                        player.openInventory(players.getInventory());
                    } else {
                        player.sendMessage("§cThis player does not exist.");
                    }
                }
            }
        }

        return true;
    }
}
