package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ConsoleCommandGamemode implements CommandExecutor, TabCompleter {
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "gm")) return true;

        if (sender instanceof Player player){
            if (args.length == 0) {
                if (player.getGameMode() == GameMode.CREATIVE){
                    player.setGameMode(GameMode.SURVIVAL);
                } else if (player.getGameMode() == GameMode.SURVIVAL) {
                    player.setGameMode(GameMode.CREATIVE);
                } else {
                    String playerGamemode = player.getGameMode().toString().toLowerCase();
                    player.sendMessage(
                            "§cYou are in " + playerGamemode + ". To use /gm, you have to be in creative or survival."
                    );
                }
            } else {
                switch (args[0].toLowerCase()) {
                    case "spec" -> player.setGameMode(GameMode.SPECTATOR);
                    case "c" -> player.setGameMode(GameMode.CREATIVE);
                    case "s" -> player.setGameMode(GameMode.SURVIVAL);
                    case "a" -> player.setGameMode(GameMode.ADVENTURE);
                    case "help" ->gmHelpCommand(player);
                    default ->
                            player.sendMessage("§4This command does not exist. Type §c§l§o/gm help §r§4to see the available options.");
                }
            }
        }
        return true;
    }

    private void gmHelpCommand(Player player) {
        List<String> list = new ArrayList<>();

        list.add("§6--- Available commands ---\n");
        list.add("§e/gm      : Switch from Creative to Survival. Only works when gamemode is one of them.\n");
        list.add("§e/gm c    : Set gamemode to creative\n");
        list.add("§e/gm s    : Set gamemode to survival\n");
        list.add("§e/gm a    : Set gamemode to adventure\n");
        list.add("§e/gm spec : Set gamemode to spectator");

        player.sendMessage(String.join("\n", list));
    }

    @Override
    public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] strings) {
        if (strings.length == 1) {
            return Arrays.asList("c", "s", "a", "spec", "help");
        }
        return new ArrayList<>();
    }
}
