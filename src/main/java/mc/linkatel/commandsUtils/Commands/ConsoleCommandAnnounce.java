package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ConsoleCommandAnnounce implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "announce")) return true;

        for (Player player : Bukkit.getOnlinePlayers()) {
            if (!args[0].equalsIgnoreCase("scoreboard")) {
                String message = String.join(" ", java.util.Arrays.copyOfRange(args, 0, args.length));
                message = message.replace("&", "§");
                player.sendMessage("§6--- Announcement ---§r\n" + message);
            } else {
                String fullMessage = String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length));

                String[] parts = fullMessage.split("\\|", 2);
                String title = parts[0].trim();
                String subtitle = parts.length > 1 ? parts[1].trim() : "";

                title = title.replace("&", "§");
                subtitle = subtitle.replace("&", "§");
                player.sendTitle(title, subtitle);
            }
        }
        return true;
    }
}
