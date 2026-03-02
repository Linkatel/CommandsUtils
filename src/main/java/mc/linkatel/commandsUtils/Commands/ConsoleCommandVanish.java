package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.Bukkit;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class ConsoleCommandVanish implements CommandExecutor, Listener {

    private final JavaPlugin plugin;
    private final Set<UUID> vanished = new HashSet<>();

    public ConsoleCommandVanish(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "vanish")) return true;

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Command only for players");
            return true;
        }

        UUID id = player.getUniqueId();
        boolean currentlyVanished = vanished.contains(id);

        if (args.length == 0) {
            if (currentlyVanished) {
                // VANISH OFF
                vanished.remove(id);
                // Montre-le à tout le monde
                for (Player p : Bukkit.getOnlinePlayers()) {
                    p.showPlayer(plugin, player);
                }
                player.setInvisible(false);
                player.setCollidable(true);
                player.setCanPickupItems(true);
                player.sendMessage("§cVanish off.");
            } else {
                // VANISH ON
                vanished.add(id);
                // Cache-le à tout le monde
                for (Player p : Bukkit.getOnlinePlayers()) {
                    if (!p.equals(player)) {
                        p.hidePlayer(plugin, player);
                    }
                }
                player.setInvisible(true);
                player.setCollidable(false);
                player.setCanPickupItems(false);
                player.sendMessage("§aVanish on.");
            }
        } else {
            player.sendMessage("§cThis player does not exist.");
        }

        return true;
    }

    @EventHandler
    public void onEntityTarget(EntityTargetEvent event) {
        if (event.getTarget() instanceof Player player) {
            if (vanished.contains(player.getUniqueId())) {
                event.setCancelled(true);
                event.setTarget(null);
            }
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player joiner = event.getPlayer();
        for (UUID id : vanished) {
            Player v = Bukkit.getPlayer(id);
            if (v != null && v.isOnline()) {
                joiner.hidePlayer(plugin, v);
            }
        }
    }

    public boolean isVanished(Player player) {
        return vanished.contains(player.getUniqueId());
    }
}
