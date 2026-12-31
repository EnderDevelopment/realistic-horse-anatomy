package com.enderdevelopment.plugin;

import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityBreedEvent;
import org.bukkit.persistence.PersistentDataContainer;

/**
 * When two horses breed, the foal inherits blended traits from both parents
 * with a small mutation, and its name is recorded in the foal's lineage.
 */
public class BreedListener implements Listener {

    private final Main plugin;
    private final Genetics genetics;

    public BreedListener(Main plugin, Genetics genetics) {
        this.plugin = plugin;
        this.genetics = genetics;
    }

    @EventHandler
    public void onBreed(EntityBreedEvent event) {
        Entity child = event.getEntity();
        if (!(child instanceof AbstractHorse foal)) {
            return;
        }
        if (!(event.getMother() instanceof AbstractHorse mother)
                || !(event.getFather() instanceof AbstractHorse father)) {
            return;
        }

        PersistentDataContainer mc = mother.getPersistentDataContainer();
        PersistentDataContainer fc = father.getPersistentDataContainer();
        PersistentDataContainer cc = foal.getPersistentDataContainer();

        int speed = Genetics.inherit(genetics.speed(mc), genetics.speed(fc));
        int jump = Genetics.inherit(genetics.jump(mc), genetics.jump(fc));
        int health = Genetics.inherit(genetics.health(mc), genetics.health(fc));

        genetics.write(cc, speed, jump, health, motherName(mother, mc), fatherName(father, fc));
        applyTraits(foal, speed, jump, health);
    }

    private String motherName(AbstractHorse mother, PersistentDataContainer c) {
        String custom = mother.customName() == null ? "" : mother.customName().toString();
        return custom.isEmpty() ? genetics.mother(c) : custom;
    }

    private String fatherName(AbstractHorse father, PersistentDataContainer c) {
        String custom = father.customName() == null ? "" : father.customName().toString();
        return custom.isEmpty() ? genetics.father(c) : custom;
    }

    /** Applies trait percentages to the horse's actual attributes. */
    public void applyTraits(AbstractHorse horse, int speed, int jump, int health) {
        applyModifier(horse, Attribute.MOVEMENT_SPEED, "horsetraits_speed", (speed - 100) / 500.0);
        applyModifier(horse, Attribute.JUMP_STRENGTH, "horsetraits_jump", (jump - 100) / 1000.0);
        applyModifier(horse, Attribute.MAX_HEALTH, "horsetraits_health", (health - 100) / 100.0);
    }

    private void applyModifier(AbstractHorse horse, Attribute attribute, String key, double amount) {
        AttributeInstance inst = horse.getAttribute(attribute);
        if (inst == null) {
            return;
        }
        org.bukkit.NamespacedKey nk = new org.bukkit.NamespacedKey(plugin, key);
        // Remove an existing modifier with the same key before adding a new one.
        for (AttributeModifier existing : inst.getModifiers()) {
            if (existing.getKey() != null && existing.getKey().equals(nk)) {
                inst.removeModifier(existing);
            }
        }
        inst.addModifier(new AttributeModifier(nk, amount, AttributeModifier.Operation.ADD_NUMBER));
    }
}
