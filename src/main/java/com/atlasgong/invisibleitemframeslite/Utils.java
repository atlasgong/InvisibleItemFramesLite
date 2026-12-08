package com.atlasgong.invisibleitemframeslite;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemFrame;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Utils {

    private Utils() {
        throw new AssertionError("Utils should not be instantiated.");
    }

    /**
     * Checks if the given ItemStack represents one of this plugin’s invisible item-frame items.
     *
     * @param item           the ItemStack to test; may be null
     * @param isInvisibleKey the NamespacedKey used to mark invisibility in its PersistentDataContainer
     * @return true if the item is non-null, has metadata, and carries the invisibility marker; false otherwise
     */
    public static boolean isInvisibleItemFrame(ItemStack item, NamespacedKey isInvisibleKey) {
        return item != null && item.getPersistentDataContainer().has(isInvisibleKey, PersistentDataType.BYTE);
    }

    /**
     * Checks if the given Entity is an item frame (regular or glowing)
     * that has been marked as invisible by this plugin.
     *
     * @param entity         the Entity to test; may be null or of any type
     * @param isInvisibleKey the NamespacedKey used to mark invisibility in its PersistentDataContainer
     * @return true if the entity is an ItemFrame and carries the invisibility marker; false otherwise
     */
    public static boolean isInvisibleItemFrame(Entity entity, NamespacedKey isInvisibleKey) {
        return entity instanceof ItemFrame && entity.getPersistentDataContainer().has(isInvisibleKey,
                PersistentDataType.BYTE);
    }

    /**
     * Converts a string to title case (beware: only capitalizes the first letter of each word).
     *
     * @param input The input string.
     * @return A string with each word capitalized.
     */
    public static String toTitleCase(String input) {
        return Arrays.stream(input.split(" "))
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1))
                .collect(Collectors.joining(" "));
    }

}
