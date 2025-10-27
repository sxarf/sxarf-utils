package me.sxarf.sxarfswords;

import java.util.*;

import org.bukkit.Material;
import org.bukkit.command.*;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.*;
import org.bukkit.util.Vector;

public final class Sxarfswords extends JavaPlugin implements Listener, CommandExecutor {

    private final Random random = new Random();
    private final Map<Player, Long> cooldowns = new HashMap<>();
    private final Map<Player, Long> effectCooldowns = new HashMap<Player, Long>();

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        PluginCommand cmd = getCommand("sxarfutils");
        if (cmd != null) {
            cmd.setExecutor(this);
            cmd.setTabCompleter(new SxarfswordsTabCompleter());
        } else {
            getLogger().warning("Command 'sxarfutils' not found in plugin.yml!");
        }
        util.log("                               _____                                  .___      \n" +
                "  _________  ________ ________/ ____\\   ________  _  _____________  __| _/______\n" +
                " /  ___/\\  \\/  /\\__  \\\\_  __ \\   __\\   /  ___/\\ \\/ \\/ /  _ \\_  __ \\/ __ |/  ___/\n" +
                " \\___ \\  >    <  / __ \\|  | \\/|  |     \\___ \\  \\     (  <_> )  | \\/ /_/ |\\___ \\ \n" +
                "/____  >/__/\\_ \\(____  /__|   |__|    /____  >  \\/\\_/ \\____/|__|  \\____ /____  >\n" +
                "     \\/       \\/     \\/                    \\/                          \\/    \\/ ");
        util.log("thanks for using sxarfutils! it helps a ton!");
        util.log("get sxarfutils at: ");
    }

    @Override
    public void onDisable() {
        getLogger().info("SxarfSwords disabled.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return false;
        }

        if (!(sender.hasPermission("operator"))) {
            sender.sendMessage("§cYou do not have permission to use this command.");
            return true;
        }


        if (args.length == 0) {
            player.sendMessage("§6Available sxarfswords commands:");
            player.sendMessage("§e/sxarfswords get electric §7- Receive the Electric Sword");
            player.sendMessage("§e/sxarfswords get blood §7- Receive the Blood Sword");
            player.sendMessage("§e/sxarfswords get executioner §7- Receive the Executioner Sword");
            player.sendMessage("§e/sxarfswords get dash §7- Receive the Dash Sword");
            return true;
        }

        if (args.length == 2 && args[0].equalsIgnoreCase("get")) {
            switch (args[1].toLowerCase()) {
                    case "electric":
                        player.getInventory().addItem(createElectricSword());
                        player.sendMessage("§b[sxarf-swords] You have received the Electric Sword!");
                        return true;
                    case "blood":
                        player.getInventory().addItem(createBloodSword());
                        player.sendMessage("§c[sxarf-swords] You have received the Blood Sword!");
                        return true;
                    case "executioner":
                        player.getInventory().addItem(createExecutionerSword());
                        player.sendMessage("§0[sxarf-swords] You have received the Executioner Sword!");
                        return true;
                    case "dash":
                        player.getInventory().addItem(createDashSword());
                        player.sendMessage("§a[sxarf-swords] You have received the Dash Sword!");
                        return true;
                    case "explosion":
                        player.getInventory().addItem(createExplosionSword());
                        player.sendMessage("§a[sxarf-swords] You have received the Explosion Sword!");
                        return true;
                    case "all":
                        player.getInventory().addItem(createExplosionSword());
                        player.getInventory().addItem(createBloodSword());
                        player.getInventory().addItem(createDashSword());
                        player.getInventory().addItem(createElectricSword());
                        player.getInventory().addItem(createExecutionerSword());
                        player.sendMessage("§a[sxarf-swords] You have received every Sword!");
                    default:
                        player.sendMessage("§cUnknown sword type. Use /sxarfswords for help.");
                        return true;
            }
        }

        return false;
    }

    public ItemStack createElectricSword() {
        ItemStack sword = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = sword.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§b🎇 Electric Sword");
            meta.setLore(List.of("§7Sharpness V", "§7Sweeping Edge III", "§7Fire Aspect II", "§eChance to strike lightning"));
            meta.addEnchant(Enchantment.SHARPNESS, 5, true);
            meta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
            meta.addEnchant(Enchantment.FIRE_ASPECT, 2, true);
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            sword.setItemMeta(meta);
        }
        return sword;
    }

    public ItemStack createBloodSword() {
        ItemStack sword = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = sword.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§c🩸 Blood Sword");
            meta.setLore(List.of("§7Sharpness V", "§7Sweeping Edge III", "§7Fire Aspect II", "§cChance to drain blood"));
            meta.addEnchant(Enchantment.SHARPNESS, 5, true);
            meta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
            meta.addEnchant(Enchantment.FIRE_ASPECT, 2, true);
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            sword.setItemMeta(meta);
        }
        return sword;
    }

    public ItemStack createExecutionerSword() {
        ItemStack sword = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = sword.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§0⚰ Executioner Sword");
            meta.setLore(List.of("§7Sharpness V", "§7Sweeping Edge III", "§7Fire Aspect II", "§cChance to Wither your opponent and regenerate your hearts!"));
            meta.addEnchant(Enchantment.SHARPNESS, 5, true);
            meta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
            meta.addEnchant(Enchantment.FIRE_ASPECT, 2, true);
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            sword.setItemMeta(meta);
        }
        return sword;
    }

    public ItemStack createDashSword() {
        ItemStack sword = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = sword.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§a🚀 Dash Sword");
            meta.setLore(List.of("§7Sharpness V", "§7Sweeping Edge III", "§7Fire Aspect II", "§aDash through the air!", "§aActivate by shift-right-clicking"));
            meta.addEnchant(Enchantment.SHARPNESS, 5, true);
            meta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
            meta.addEnchant(Enchantment.FIRE_ASPECT, 2, true);
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            sword.setItemMeta(meta);
        }
        return sword;
    }
    public ItemStack createExplosionSword() {
        ItemStack sword = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = sword.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§1🔥 Explosion Sword");
            meta.setLore(List.of("§7Sharpness V", "§7Sweeping Edge III", "§7Fire Aspect II", "§1Activate by Critting someone."));
            meta.addEnchant(Enchantment.SHARPNESS, 5, true);
            meta.addEnchant(Enchantment.SWEEPING_EDGE, 3, true);
            meta.addEnchant(Enchantment.FIRE_ASPECT, 2, true);
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            sword.setItemMeta(meta);
        }
        return sword;
    }

    @EventHandler
    public void onEntityHit(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player)) return;
        if (!(event.getEntity() instanceof LivingEntity target)) return;

        ItemStack weapon = player.getInventory().getItemInMainHand();
        if (!weapon.hasItemMeta() || !weapon.getItemMeta().hasDisplayName()) return;

        String name = weapon.getItemMeta().getDisplayName();

        // Check cooldown
        if (isEffectOnCooldown(player)) return;

        if (name.contains("Electric Sword") && random.nextDouble() < 0.15) {
            target.getWorld().strikeLightning(target.getLocation());
            player.sendMessage("§b⚡ You struck your enemy with lightning!");
            setEffectCooldown(player);
        }

        if (name != null && name.contains("Explosion Sword") && random.nextDouble() < 0.15) {
            target.getWorld().createExplosion(target.getLocation(), 6F, false, true);
            player.sendMessage("§b⚡ You struck your enemy with an explosion!");
            setEffectCooldown(player);
        }

        if (name.contains("Blood Sword") && random.nextDouble() < 0.15) {
            target.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 60, 1));
            player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 40, 1));
            player.sendMessage("§c🩸 You drained blood and healed yourself!");
            setEffectCooldown(player);
        }

        if (name.contains("Executioner Sword") && random.nextDouble() < 0.15) {
            target.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 60, 1));
            player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1));
            player.sendMessage("§0⚰ You Withered your opponent and regenerated your hearts!");
            setEffectCooldown(player);
        }
    }
    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();
        if (event.getAction().toString().contains("RIGHT_CLICK")
                && item.hasItemMeta() && item.getItemMeta().hasLore()) {
            List<String> lore = item.getItemMeta().getLore();
            if (lore.stream().anyMatch(line -> line.contains("Dash through the air"))) {
                if (isOnCooldown(player)) {
                    long elapsed = System.currentTimeMillis() - cooldowns.get(player);
                    long remaining = Math.max(0, (20000L - elapsed) / 1000L);
                    player.sendMessage("§7You must wait " + remaining + " second" + (remaining != 1 ? "s" : "") + " before dashing again.");
                } else {
                    Vector direction = player.getLocation().getDirection().normalize();
                    player.setVelocity(direction.multiply(2));
                    player.sendMessage("§a🚀 You dashed through the air!");
                    setCooldown(player);
                }
            }
        }
    }

    private boolean isOnCooldown(Player player) {
        return cooldowns.containsKey(player) && System.currentTimeMillis() - cooldowns.get(player) < 20000L;
    }

    private void setCooldown(Player player) {
        cooldowns.put(player, System.currentTimeMillis());
    }
    private boolean isEffectOnCooldown(Player player) {
        return effectCooldowns.containsKey(player) && System.currentTimeMillis() - effectCooldowns.get(player) < 1000L;
    }

    private void setEffectCooldown(Player player) {
        effectCooldowns.put(player, System.currentTimeMillis());
    }
}
