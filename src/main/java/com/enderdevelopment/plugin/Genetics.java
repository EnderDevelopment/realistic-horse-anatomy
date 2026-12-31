package com.enderdevelopment.plugin;

import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Holds the genetic profile of a horse in its PersistentDataContainer:
 * inherited speed, jump and health traits plus parent names for lineage.
 */
public final class Genetics {

    private final NamespacedKey speedKey;
    private final NamespacedKey jumpKey;
    private final NamespacedKey healthKey;
    private final NamespacedKey motherKey;
    private final NamespacedKey fatherKey;

    public Genetics(JavaPlugin plugin) {
        this.speedKey = new NamespacedKey(plugin, "genetics_speed");
        this.jumpKey = new NamespacedKey(plugin, "genetics_jump");
        this.healthKey = new NamespacedKey(plugin, "genetics_health");
        this.motherKey = new NamespacedKey(plugin, "genetics_mother");
        this.fatherKey = new NamespacedKey(plugin, "genetics_father");
    }

    /** Writes a full genetic profile. Values are percentages (e.g. 110 = 110% of vanilla average). */
    public void write(PersistentDataContainer c, int speed, int jump, int health, String mother, String father) {
        c.set(speedKey, PersistentDataType.INTEGER, speed);
        c.set(jumpKey, PersistentDataType.INTEGER, jump);
        c.set(healthKey, PersistentDataType.INTEGER, health);
        c.set(motherKey, PersistentDataType.STRING, mother);
        c.set(fatherKey, PersistentDataType.STRING, father);
    }

    /** Returns the inherited speed trait, or 100 when the horse has no profile yet. */
    public int speed(PersistentDataContainer c) {
        Integer v = c.get(speedKey, PersistentDataType.INTEGER);
        return v == null ? 100 : v;
    }

    /** Returns the inherited jump trait, or 100 when the horse has no profile yet. */
    public int jump(PersistentDataContainer c) {
        Integer v = c.get(jumpKey, PersistentDataType.INTEGER);
        return v == null ? 100 : v;
    }

    /** Returns the inherited health trait, or 100 when the horse has no profile yet. */
    public int health(PersistentDataContainer c) {
        Integer v = c.get(healthKey, PersistentDataType.INTEGER);
        return v == null ? 100 : v;
    }

    /** Returns the recorded mother name, or an empty string. */
    public String mother(PersistentDataContainer c) {
        String v = c.get(motherKey, PersistentDataType.STRING);
        return v == null ? "" : v;
    }

    /** Returns the recorded father name, or an empty string. */
    public String father(PersistentDataContainer c) {
        String v = c.get(fatherKey, PersistentDataType.STRING);
        return v == null ? "" : v;
    }

    /** True when this container carries a genetics profile. */
    public boolean hasProfile(PersistentDataContainer c) {
        return c.has(speedKey, PersistentDataType.INTEGER);
    }

    /** Random trait value: the average of both parents plus mutation, clamped 50..150. */
    public static int inherit(int parentA, int parentB) {
        int avg = (parentA + parentB) / 2;
        int mutation = (int) (Math.random() * 21) - 10; // -10 .. +10
        return Math.max(50, Math.min(150, avg + mutation));
    }

    /** Natural variation for wild-born horses, clamped 70..130. */
    public static int wildTrait() {
        return 70 + (int) (Math.random() * 61);
    }

    @SuppressWarnings("unused")
    private static void unusedAdapterHelper(PersistentDataAdapterContext ctx) {
        // Kept off the hot path; exists only to document the PDC API surface.
    }
}
