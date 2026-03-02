package mc.linkatel.commandsUtils;

import mc.linkatel.commandsUtils.Commands.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

public final class CommandsUtils extends JavaPlugin {

    public static CommandsUtils instance;

    ConsoleCommandRL consoleCommandRL;
    ConsoleCommandHelp consoleCommandHelp;
    ConsoleCommandHeal consoleCommandHeal;
    ConsoleCommandFeed consoleCommandFeed;
    ConsoleCommandEffect_Clear consoleCommandEffectClear;
    ConsoleCommandDay consoleCommandDay;
    ConsoleCommandNight consoleCommandNight;
    ConsoleCommandSun consoleCommandSun;
    ConsoleCommandRain consoleCommandRain;
    ConsoleCommandStorm consoleCommandStorm;
    ConsoleCommandGamemode consoleCommandGamemode;
    ConsoleCommandFly consoleCommandFly;
    ConsoleCommandGod consoleCommandGod;
    ConsoleCommandRepair consoleCommandRepair;
    ConsoleCommandSeeInventory consoleCommandSeeInventory;
    ConsoleCommandVanish consoleCommandVanish;
    ConsoleCommandFreeze consoleCommandFreeze;
    ConsoleCommandAnnounce consoleCommandAnnounce;

    List<CommandInfos> commands = new ArrayList<>();

    @Override
    public void onEnable() {
        getLogger().info("--- CommandsUtils version : 1.0.0 ---");
        getLogger().info("--- Compatible for Minecraft 1.21.1 ---");

        instance = this;

        saveDefaultConfig();

        consoleCommandLoader();
        commandsDescriptionLoader();
        commandsLoader();
        tabCompletorLoader();
        registerEventsLoader();

        resetVanishAndGodmode();
    }

    @Override
    public void onDisable() {

    }


    private void commandsDescriptionLoader() {
        Map<String, Map<String, Object>> commands = this.getDescription().getCommands();

        for (Map.Entry<String, Map<String, Object>> entry : commands.entrySet()) {
            String cmdName = entry.getKey();
            Map<String, Object> data = entry.getValue();

            String usage = (String) data.get("usage");
            String description = (String) data.get("description");
            String permission = (String) data.get("permission");

            if (getConfig().contains("commands." + cmdName + ".usage")) {
                usage = getConfig().getString("commands." + cmdName + ".usage");
            }
            if (getConfig().contains("commands." + cmdName + ".description")) {
                description = getConfig().getString("commands." + cmdName + ".description");
            }
            if (getConfig().contains("commands." + cmdName + ".permission")) {
                permission = getConfig().getString("commands." + cmdName + ".permission");
            }

            this.commands.add(new CommandInfos(usage, description, permission));
        }
    }

    public boolean canUseCommand(CommandSender sender, String commandName) {
        if (!getConfig().getBoolean("commands." + commandName + ".active", true)) {
            sender.sendMessage("§cCommand disable !");
            return false;
        }

        String perm = getConfig().getString("commands." + commandName + ".permission", "op");

        if (perm.equalsIgnoreCase("op") && !sender.isOp()) {
            sender.sendMessage("§cOnly admins can use this command !");
            return false;
        }

        return true;
    }



    private void consoleCommandLoader() {
        consoleCommandRL = new ConsoleCommandRL();
        consoleCommandHelp = new ConsoleCommandHelp();
        consoleCommandHeal = new ConsoleCommandHeal();
        consoleCommandFeed = new ConsoleCommandFeed();
        consoleCommandEffectClear = new ConsoleCommandEffect_Clear();
        consoleCommandDay = new ConsoleCommandDay();
        consoleCommandNight = new ConsoleCommandNight();
        consoleCommandSun = new ConsoleCommandSun();
        consoleCommandRain = new ConsoleCommandRain();
        consoleCommandStorm = new ConsoleCommandStorm();
        consoleCommandGamemode = new ConsoleCommandGamemode();
        consoleCommandFly = new ConsoleCommandFly();
        consoleCommandGod = new ConsoleCommandGod();
        consoleCommandRepair = new ConsoleCommandRepair();
        consoleCommandSeeInventory = new ConsoleCommandSeeInventory();
        consoleCommandVanish = new ConsoleCommandVanish(this);
        consoleCommandFreeze = new ConsoleCommandFreeze();
        consoleCommandAnnounce = new ConsoleCommandAnnounce();
    }

    private void commandsLoader() {
        registerCommand("rl", consoleCommandRL);
        registerCommand("helputils", consoleCommandHelp);
        registerCommand("heal", consoleCommandHeal);
        registerCommand("feed", consoleCommandFeed);
        registerCommand("efclear", consoleCommandEffectClear);
        registerCommand("day", consoleCommandDay);
        registerCommand("night", consoleCommandNight);
        registerCommand("sun", consoleCommandSun);
        registerCommand("rain", consoleCommandRain);
        registerCommand("storm", consoleCommandStorm);
        registerCommand("gm", consoleCommandGamemode);
        registerCommand("fly", consoleCommandFly);
        registerCommand("god", consoleCommandGod);
        registerCommand("repair", consoleCommandRepair);
        registerCommand("invsee", consoleCommandSeeInventory);
        registerCommand("vanish", consoleCommandVanish);
        registerCommand("freeze", consoleCommandFreeze);
        registerCommand("announce", consoleCommandAnnounce);
        registerCommand("cu", new ConsoleCommandCU());

    }

    private void registerCommand(String name, Object executor) {
        boolean active = getConfig().getBoolean("commands." + name + ".active", true);
        if (!active) {
            getLogger().warning("Command /" + name + " disabled via config.yml");
            return;
        }

        if (getCommand(name) == null) {
            getLogger().warning("Command /" + name + " not defined in plugin.yml !");
            return;
        }

        getCommand(name).setExecutor((org.bukkit.command.CommandExecutor) executor);
        getLogger().info("Command /" + name + " saved !");
    }


    private void tabCompletorLoader() {
        Objects.requireNonNull(getCommand("gm")).setTabCompleter(consoleCommandGamemode);
    }

    private void registerEventsLoader() {
        getServer().getPluginManager().registerEvents(consoleCommandGod, this);
        getServer().getPluginManager().registerEvents(consoleCommandVanish, this);
        getServer().getPluginManager().registerEvents(consoleCommandFreeze, this);
    }

    private void resetVanishAndGodmode() {
        for (Player player : getServer().getOnlinePlayers()) {
            player.setInvulnerable(false);
            player.setAllowFlight(false);
            player.setFlying(false);

            player.setInvisible(false);
        }
    }

    public List<CommandInfos> getCommands() {
        return this.commands;
    }

    public static CommandsUtils getInstance() {
        return instance;
    }
}
