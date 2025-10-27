package me.sxarf.sxarfswords;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class SxarfswordsTabCompleter implements TabCompleter {
    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return Arrays.asList("get", "help");
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("get")) {
            return Arrays.asList("electric", "blood", "executioner", "dash", "explosion", "all");
        }
        return Collections.emptyList();
    }
}
