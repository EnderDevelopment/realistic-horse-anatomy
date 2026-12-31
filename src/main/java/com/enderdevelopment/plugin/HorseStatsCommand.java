package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;

import java.util.List;

/** /horsestats - shows the genetic traits and lineage of your ridden horse. */
public class HorseStatsCommand implements CommandExecutor {

    private final Genetics genetics;

    public HorseStatsCommand(Genetics genetics) {
        this.genetics = genetics;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command.").color(NamedTextColor.RED));
            return true;
        }
        Entity vehicle = player.getVehicle();
        if (!(vehicle instanceof AbstractHorse horse)) {
            player.sendMessage(Component.text("You must be riding a horse to check its stats.").color(NamedTextColor.RED));
            return true;
        }
        PersistentDataContainer c = horse.getPersistentDataContainer();
        if (!genetics.hasProfile(c)) {
            player.sendMessage(Component.text("This horse has no recorded lineage (wild-born).").color(NamedTextColor.GRAY));
            return true;
        }

        player.sendMessage(Component.text("--- Horse Pedigree ---", NamedTextColor.GOLD));
        sendTrait(player, "Speed", genetics.speed(c));
        sendTrait(player, "Jump", genetics.jump(c));
        sendTrait(player, "Health", genetics.health(c));

        String mother = genetics.mother(c);
        String father = genetics.father(c);
        player.sendMessage(Component.text("Dam: ", NamedTextColor.YELLOW)
                .append(Component.text(mother.isEmpty() ? "unknown" : mother, NamedTextColor.WHITE)));
        player.sendMessage(Component.text("Sire: ", NamedTextColor.YELLOW)
                .append(Component.text(father.isEmpty() ? "unknown" : father, NamedTextColor.WHITE)));
        return true;
    }

    private void sendTrait(Player player, String name, int value) {
        NamedTextColor colour = value >= 120 ? NamedTextColor.GREEN
                : value >= 90 ? NamedTextColor.YELLOW : NamedTextColor.RED;
        String stars = "*".repeat(Math.max(1, Math.min(5, value / 30)));
        player.sendMessage(Component.text(name + ": ", NamedTextColor.YELLOW)
                .append(Component.text(value + "% ", colour))
                .append(Component.text(stars, NamedTextColor.GRAY)));
    }

    @SuppressWarnings("unused")
    private List<String> tabComplete() {
        return List.of();
    }
}
