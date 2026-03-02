package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ConsoleCommandEffect_Clear implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "efclear")) return true;

        if (sender instanceof Player player){
            String playername = player.getName();
            CommandsUtils.getInstance().getServer().dispatchCommand(Bukkit.getConsoleSender(), "effect clear " + playername);
        }
        return true;
    }

}