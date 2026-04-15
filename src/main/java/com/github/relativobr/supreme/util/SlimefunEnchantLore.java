package com.github.relativobr.supreme.util;

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.ChatColor;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;

public final class SlimefunEnchantLore {

    private static final String HEADER = ChatColor.GREEN + "" + ChatColor.BOLD + "Slimefun Enchants";
    private static final String SOULBOUND = ChatColor.GRAY + "Soulbound";
    private static final String LEGACY_SOULBOUND = ChatColor.AQUA + "Soulbound";

    private SlimefunEnchantLore() {}

    public static void applyEnchantments(SlimefunItemStack item, LinkedHashMap<Enchantment, Integer> enchants) {
        for (Map.Entry<Enchantment, Integer> entry : enchants.entrySet()) {
            item.addUnsafeEnchantment(entry.getKey(), entry.getValue());
        }

        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return;
        }

        applyEnchantLore(meta, false, enchants);
        item.setItemMeta(meta);
    }

    public static void applyEnchantments(ItemStack item, LinkedHashMap<Enchantment, Integer> enchants) {
        for (Map.Entry<Enchantment, Integer> entry : enchants.entrySet()) {
            item.addUnsafeEnchantment(entry.getKey(), entry.getValue());
        }

        applyEnchantLore(item, false, enchants);
    }

    public static void applyEnchantLore(ItemStack item, boolean soulbound, Map<Enchantment, Integer> enchants) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return;
        }

        applyEnchantLore(meta, soulbound, enchants);
        item.setItemMeta(meta);
    }

    public static void applyEnchantLore(ItemMeta meta, boolean soulbound, Map<Enchantment, Integer> enchants) {
        List<String> lore = meta.hasLore() ? new ArrayList<>(meta.getLore()) : new ArrayList<>();
        stripEnchantSection(lore);
        lore.removeIf(line -> SOULBOUND.equals(line) || LEGACY_SOULBOUND.equals(line));

        List<String> enchantLines = new ArrayList<>();
        if (soulbound) {
            enchantLines.add(SOULBOUND);
        }

        if (enchants != null) {
            for (Map.Entry<Enchantment, Integer> entry : enchants.entrySet()) {
                if (isCustomEnchant(entry.getKey())) {
                    enchantLines.add(formatEnchant(entry.getKey(), entry.getValue()));
                }
            }
        }

        if (enchantLines.isEmpty()) {
            meta.setLore(lore.isEmpty() ? null : lore);
            return;
        }

        if (!lore.isEmpty() && !lore.get(lore.size() - 1).isEmpty()) {
            lore.add("");
        }

        lore.add(HEADER);
        lore.addAll(enchantLines);
        meta.setLore(lore);
    }

    public static void syncEnchantLore(ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        syncEnchantLore(item, hasSoulboundLore(meta));
    }

    public static void syncEnchantLore(ItemStack item, boolean soulbound) {
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return;
        }

        applyEnchantLore(meta, soulbound, orderedEnchantments(getEnchantments(meta)));
        item.setItemMeta(meta);
    }

    public static boolean hasSoulboundLore(ItemMeta meta) {
        if (meta == null || !meta.hasLore()) {
            return false;
        }

        List<String> lore = meta.getLore();
        return lore.contains(SOULBOUND) || lore.contains(LEGACY_SOULBOUND);
    }

    public static LinkedHashMap<Enchantment, Integer> orderedEnchantments(Map<Enchantment, Integer> enchants) {
        List<Map.Entry<Enchantment, Integer>> entries = new ArrayList<>(enchants.entrySet());
        entries.sort((left, right) -> formatEnchant(left.getKey(), left.getValue()).compareTo(formatEnchant(right.getKey(), right.getValue())));

        LinkedHashMap<Enchantment, Integer> ordered = new LinkedHashMap<>();
        for (Map.Entry<Enchantment, Integer> entry : entries) {
            ordered.put(entry.getKey(), entry.getValue());
        }

        return ordered;
    }

    private static Map<Enchantment, Integer> getEnchantments(ItemMeta meta) {
        if (meta instanceof EnchantmentStorageMeta storageMeta && storageMeta.hasStoredEnchants()) {
            return storageMeta.getStoredEnchants();
        }

        return meta.getEnchants();
    }

    private static void stripEnchantSection(List<String> lore) {
        int headerIndex = lore.indexOf(HEADER);
        while (headerIndex != -1) {
            int removeFrom = headerIndex;
            if (removeFrom > 0 && lore.get(removeFrom - 1).isEmpty()) {
                removeFrom--;
            }

            int removeTo = lore.size();
            for (int index = headerIndex + 1; index < lore.size(); index++) {
                if (HEADER.equals(lore.get(index)) || isHiveSurvivalManagedEnchantHeader(lore.get(index))) {
                    removeTo = index;
                    break;
                }
            }

            lore.subList(removeFrom, removeTo).clear();
            headerIndex = lore.indexOf(HEADER);
        }
    }

    private static boolean isCustomEnchant(Enchantment enchantment) {
        return enchantment != null
                && enchantment.getKey() != null
                && !"minecraft".equals(enchantment.getKey().getNamespace());
    }

    private static boolean isHiveSurvivalManagedEnchantHeader(String line) {
        String plain = ChatColor.stripColor(line);
        return plain != null && (plain.startsWith("Custom Enchants") || plain.startsWith("Vanilla Enchants"));
    }

    private static String formatEnchant(Enchantment enchantment, int level) {
        return ChatColor.GRAY + getDisplayName(enchantment) + " " + toRoman(level);
    }

    private static String getDisplayName(Enchantment enchantment) {
        String key = enchantment.getKey().getKey();
        StringBuilder builder = new StringBuilder();

        for (String part : key.split("_")) {
            if (part.isEmpty()) {
                continue;
            }

            if (builder.length() > 0) {
                builder.append(' ');
            }

            builder.append(Character.toUpperCase(part.charAt(0)));
            builder.append(part.substring(1).toLowerCase(Locale.ROOT));
        }

        return builder.toString();
    }

    private static String toRoman(int value) {
        if (value <= 0) {
            return "0";
        }

        if (value > 3999) {
            return Integer.toString(value);
        }

        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] numerals = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder builder = new StringBuilder();
        int remaining = value;

        for (int i = 0; i < values.length; i++) {
            while (remaining >= values[i]) {
                builder.append(numerals[i]);
                remaining -= values[i];
            }
        }

        return builder.toString();
    }
}
