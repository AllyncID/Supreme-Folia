package com.github.relativobr.supreme.util;

import com.github.relativobr.supreme.Supreme;
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.api.items.groups.NestedItemGroup;
import io.github.thebusybiscuit.slimefun4.api.items.groups.SubItemGroup;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;

public class ItemGroups {

  public static NestedItemGroup MULTI_CATEGORY = new NestedItemGroup(new NamespacedKey(Supreme.inst(), "SUPREME_MAIN"),
      new SlimefunItemStack("SUPREME_MAIN_ITEM", "c69e3e6e5b2b92f0beb368b738b993d7ba225bf9bb2758bfc9fc2daba4a5a7d",
          Supreme.getLocalization().getCategoryName("main")).item());

  public static ItemGroup RESOURCE_CATEGORY = new SubItemGroup(new NamespacedKey(Supreme.inst(), "SUPREME_RESOURCE"),
      MULTI_CATEGORY,
      new SlimefunItemStack("SUPREME_RESOURCE_ICON", Material.GOLDEN_APPLE, Supreme.getLocalization().getCategoryName("resource"), new String[0]).item());

  public static ItemGroup COMPONENTS_CATEGORY = new SubItemGroup(
      new NamespacedKey(Supreme.inst(), "SUPREME_COMPONENTS"), MULTI_CATEGORY,
      new SlimefunItemStack("SUPREME_COMPONENTS_ICON", Material.NETHERITE_INGOT, Supreme.getLocalization().getCategoryName("components"), new String[0]).item());

  public static ItemGroup CARDS_CATEGORY = new SubItemGroup(new NamespacedKey(Supreme.inst(), "SUPREME_CARDS"),
      MULTI_CATEGORY,
      new SlimefunItemStack("SUPREME_CARDS_ICON", Material.MUSIC_DISC_PIGSTEP, Supreme.getLocalization().getCategoryName("cards"), new String[0]).item());

  public static ItemGroup TECHMOB_CATEGORY = new SubItemGroup(new NamespacedKey(Supreme.inst(), "SUPREME_TECHMOB"),
      MULTI_CATEGORY, new SlimefunItemStack("SUPREME_TECHMOB_ICON", Material.HONEYCOMB, Supreme.getLocalization().getCategoryName("techmob"), new String[0]).item());

  public static ItemGroup MACHINES_CATEGORY = new SubItemGroup(new NamespacedKey(Supreme.inst(), "SUPREME_MACHINES"),
      MULTI_CATEGORY, new SlimefunItemStack("SUPREME_MACHINES_ICON", Material.OBSERVER, Supreme.getLocalization().getCategoryName("machines"), new String[0]).item());

  public static ItemGroup ELECTRIC_CATEGORY = new SubItemGroup(new NamespacedKey(Supreme.inst(), "SUPREME_ELECTRIC"),
      MULTI_CATEGORY,
      new SlimefunItemStack("SUPREME_ELECTRIC_ITEM", "77400ea19dbd84f75c39ad6823ac4ef786f39f48fc6f84602366ac29b837422",
          Supreme.getLocalization().getCategoryName("electric")).item());

  public static ItemGroup TOOLS_CATEGORY = new SubItemGroup(new NamespacedKey(Supreme.inst(), "SUPREME_TOOLS"),
      MULTI_CATEGORY,
      new SlimefunItemStack("SUPREME_TOOLS_ICON", Material.NETHERITE_PICKAXE, Supreme.getLocalization().getCategoryName("tools"), new String[0]).item());

  public static ItemGroup ARMOR_CATEGORY = new SubItemGroup(new NamespacedKey(Supreme.inst(), "SUPREME_ARMOR"),
      MULTI_CATEGORY,
      new SlimefunItemStack("SUPREME_ARMOR_ICON", Material.NETHERITE_CHESTPLATE, Supreme.getLocalization().getCategoryName("armor"), new String[0]).item());

  public static ItemGroup WEAPONS_CATEGORY = new SubItemGroup(new NamespacedKey(Supreme.inst(), "SUPREME_WEAPONS"),
      MULTI_CATEGORY,
      new SlimefunItemStack("SUPREME_WEAPONS_ICON", Material.NETHERITE_SWORD, Supreme.getLocalization().getCategoryName("weapons"), new String[0]).item());

}