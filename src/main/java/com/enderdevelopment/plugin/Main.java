package com.enderdevelopment.plugin;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

/** Main class of the HorseRealism breeding/genetics plugin. */
public final class Main extends JavaPlugin {

    private Genetics genetics;

    @Override
    public void onEnable() {
        genetics = new Genetics(this);
        BreedListener breeder = new BreedListener(this, genetics);
        getServer().getPluginManager().registerEvents(breeder, this);
        getServer().getPluginManager().registerEvents(new WildSpawnListener(this, genetics, breeder), this);

        PluginCommand cmd = getCommand("horsestats");
        if (cmd != null) {
            cmd.setExecutor(new HorseStatsCommand(genetics));
        }
        getLogger().info("HorseRealism enabled: trait genetics and lineage are active.");
    }

    @Override
    public void onDisable() {
        getLogger().info("HorseRealism disabled.");
    }
}
