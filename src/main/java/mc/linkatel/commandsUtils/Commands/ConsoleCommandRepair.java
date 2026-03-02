package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;

public class ConsoleCommandRepair implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] strings) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "repair")) return true;

        if (sender instanceof Player player) {
            ItemStack item = player.getInventory().getItemInMainHand();
            if (item != null && item.getType() != Material.AIR) {
                if (item.getItemMeta() instanceof Damageable) {
                    Damageable itemMeta = (Damageable) item.getItemMeta();
                    if (itemMeta.hasDamage()) {
                        itemMeta.setDamage(0);
                        item.setItemMeta(itemMeta);
                    } else {
                        player.sendMessage("§cYour item has already been repaired or cannot be repaired.");
                    }

                }
            } else {
                player.sendMessage("§cThere is no item in your main hand.");
            }
        }
        return true;
    }
}
