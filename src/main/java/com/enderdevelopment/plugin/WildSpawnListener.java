package com.enderdevelopment.plugin;

import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;

/**
 * Gives wild-born horses natural trait variation so that no two horses
 * are identical and good bloodlines become something worth breeding for.
 */
public class WildSpawnListener implements Listener {

    private final Main plugin;
    private final Genetics genetics;
    private final BreedListener breeder;

    public WildSpawnListener(Main plugin, Genetics genetics, BreedListener breeder) {
        this.plugin = plugin;
        this.genetics = genetics;
        this.breeder = breeder;
    }

    @EventHandler
    public void onSpawn(CreatureSpawnEvent event) {
        if (!(event.getEntity() instanceof AbstractHorse horse)) {
            return;
        }
        if (event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.BREEDING
                || event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.SPAWNER_EGG) {
            return;
        }
        if (genetics.hasProfile(horse.getPersistentDataContainer())) {
            return;
        }
        int speed = Genetics.wildTrait();
        int jump = Genetics.wildTrait();
        int health = Genetics.wildTrait();
        genetics.write(horse.getPersistentDataContainer(), speed, jump, health, "", "");
        breeder.applyTraits(horse, speed, jump, health);
    }

    @SuppressWarnings("unused")
    private double describeSpeed(AbstractHorse horse) {
        AttributeInstance inst = horse.getAttribute(Attribute.MOVEMENT_SPEED);
        if (inst == null) {
            return 0;
        }
        double base = inst.getBaseValue();
        double extra = 0;
        for (AttributeModifier m : inst.getModifiers()) {
            extra += m.getAmount();
        }
        return base + extra;
    }
}
