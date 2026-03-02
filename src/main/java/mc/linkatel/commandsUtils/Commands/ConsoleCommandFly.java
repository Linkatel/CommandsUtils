package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ConsoleCommandFly implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "fly")) return true;

        if (sender instanceof Player player) {
            if (player.getGameMode() == GameMode.CREATIVE) return false;

            if (!player.getAllowFlight()) {
                player.setAllowFlight(true);
            } else {
                player.setFlying(false);
                player.setAllowFlight(false);
            }
        }

        return true;
    }
}
