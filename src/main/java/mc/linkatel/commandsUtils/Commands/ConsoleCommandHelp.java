package mc.linkatel.commandsUtils.Commands;

import mc.linkatel.commandsUtils.CommandInfos;
import mc.linkatel.commandsUtils.CommandsUtils;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ConsoleCommandHelp implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (!CommandsUtils.getInstance().canUseCommand(sender, "help")) return true;

        sender.sendMessage("§6--- Commands ---");
        for (CommandInfos infos : CommandsUtils.getInstance().getCommands()) {
            sender.sendMessage(
                    String.format(
                            "§6Command : §e%s \n§6Description :  §e%s \n§6Permission : §e%s \n ",
                            infos.usage(),
                            infos.description(),
                            getPermissionName(infos.permission())
                    )
            );
        }

        return true;
    }

    private String getPermissionName(String permission){
        return switch (permission){
            case "all" -> "Everybody";
            case "op" -> "Admin";
            default -> permission;
        };
    }

}
