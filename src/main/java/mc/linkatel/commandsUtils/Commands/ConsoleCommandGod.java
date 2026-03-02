package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.FoodLevelChangeEvent;

import java.util.EventListener;
import java.util.HashSet;
import java.util.Set;

public class ConsoleCommandGod implements CommandExecutor, Listener {

    private static final Set<Player> godPlayers = new HashSet<>();

    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] strings) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "god")) return true;

        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cCommand only for players!");
            return true;
        }

        if (godPlayers.contains(player)) {
            godPlayers.remove(player);
            player.setInvulnerable(false);
            player.setFlying(false);
            player.setAllowFlight(false);
            player.sendMessage("§cGodmode off");
        } else {
            godPlayers.add(player);
            player.setInvulnerable(true);
            player.setAllowFlight(true);
            player.sendMessage("§aGodmode on");
        }


        return true;
    }

    @EventHandler
    public void cancelFood(FoodLevelChangeEvent e) {
        if (e.getEntity() instanceof Player player && godPlayers.contains(player)) {
            e.setCancelled(true);
            player.setFoodLevel(20);
        }
    }
}
