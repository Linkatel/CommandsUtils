package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ConsoleCommandFeed implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "feed")) return true;

        if (sender instanceof Player player){
            player.setFoodLevel(20);
        }
        return true;
    }

}
