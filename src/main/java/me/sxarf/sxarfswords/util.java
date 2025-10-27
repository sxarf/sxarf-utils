package me.sxarf.sxarfswords;

import org.bukkit.Bukkit;

public class util {
    private static final String[] COLORS = {
            "§c", // Red
            "§6", // Gold
            "§e", // Yellow
            "§a", // Green
            "§b", // Aqua
            "§9", // Blue
            "§d"  // Light Purple
    };

    public static void log(String msg) {
        StringBuilder rainbow = new StringBuilder("§7[§bSxarf§fLogger§7] §r");
        int colorIndex = 0;

        for (char c : msg.toCharArray()) {
            rainbow.append(COLORS[colorIndex % COLORS.length]).append(c);
            colorIndex++;
        }

        Bukkit.getConsoleSender().sendMessage(rainbow.toString() + msg);
    }
}