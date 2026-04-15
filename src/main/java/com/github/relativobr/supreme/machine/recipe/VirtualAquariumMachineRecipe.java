package com.github.relativobr.supreme.machine.recipe;

import com.github.relativobr.supreme.Supreme;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import me.mrCookieSlime.Slimefun.Objects.SlimefunItem.abstractItems.MachineRecipe;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class VirtualAquariumMachineRecipe extends MachineRecipe {

  @ParametersAreNonnullByDefault
  public VirtualAquariumMachineRecipe(ItemStack input, ItemStack[] result) {
    super(Supreme.getSupremeOptions().getBaseTimeVirtualAquarium(), new ItemStack[]{input}, result);
  }

  public static List<ItemStack> getAllRecipe() {
    List<ItemStack> displayRecipes = new ArrayList();
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_1", Material.FISHING_ROD, (String) null, "&fGive &bSponge &f2%").item());
    displayRecipes.add(new ItemStack(Material.SPONGE));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_2", Material.FISHING_ROD, (String) null, "&fGive &bSea Lantern &f2%").item());
    displayRecipes.add(new ItemStack(Material.SEA_LANTERN));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_3", Material.FISHING_ROD, (String) null, "&fGive &bCod &f20%").item());
    displayRecipes.add(new ItemStack(Material.COD));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_4", Material.FISHING_ROD, (String)null, "&fGive &bSalmon &f20%").item());
    displayRecipes.add(new ItemStack(Material.SALMON));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_5", Material.FISHING_ROD, (String)null, "&fGive &bTropical Fish &f20%").item());
    displayRecipes.add(new ItemStack(Material.TROPICAL_FISH));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_6", Material.FISHING_ROD, (String)null, "&fGive &bInk Sac &f20%").item());
    displayRecipes.add(new ItemStack(Material.INK_SAC));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_7", Material.FISHING_ROD, (String)null, "&fGive &bNautilus &f6%").item());
    displayRecipes.add(new ItemStack(Material.NAUTILUS_SHELL));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_8", Material.FISHING_ROD, (String)null, "&fGive &bStick &f5%").item());
    displayRecipes.add(new ItemStack(Material.STICK));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_9", Material.FISHING_ROD, (String)null, "&fGive &bString &f5%").item());
    displayRecipes.add(new ItemStack(Material.STRING));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_10", Material.TRIDENT, (String)null, "&fGive &bSponge &f10%").item());
    displayRecipes.add(new ItemStack(Material.SPONGE));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_11", Material.TRIDENT, (String)null, "&fGive &bSea Lantern &f10%").item());
    displayRecipes.add(new ItemStack(Material.SEA_LANTERN));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_12", Material.TRIDENT, (String)null, "&fGive &bCod &f5%").item());
    displayRecipes.add(new ItemStack(Material.COD));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_13", Material.TRIDENT, (String)null, "&fGive &bSalmon &f5%").item());
    displayRecipes.add(new ItemStack(Material.SALMON));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_14", Material.TRIDENT, (String)null, "&fGive &bTropical Fish &f5%").item());
    displayRecipes.add(new ItemStack(Material.TROPICAL_FISH));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_15", Material.TRIDENT, (String)null, "&fGive &bInk Sac &f5%").item());
    displayRecipes.add(new ItemStack(Material.INK_SAC));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_16", Material.TRIDENT, (String)null, "&fGive &bNautilus &f20%").item());
    displayRecipes.add(new ItemStack(Material.NAUTILUS_SHELL));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_17", Material.TRIDENT, (String)null, "&fGive &bStick &f20%").item());
    displayRecipes.add(new ItemStack(Material.STICK));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_18", Material.TRIDENT, (String)null, "&fGive &bString &f20%").item());
    displayRecipes.add(new ItemStack(Material.STRING));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_19", Material.GOLDEN_HOE, (String)null, "&fGive &bSponge &f1%").item());
    displayRecipes.add(new ItemStack(Material.SPONGE));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_20", Material.GOLDEN_HOE, (String)null, "&fGive &bSea Lantern &f1%").item());
    displayRecipes.add(new ItemStack(Material.SEA_LANTERN));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_21", Material.GOLDEN_HOE, (String)null, "&fGive &bCod &f3%").item());
    displayRecipes.add(new ItemStack(Material.COD));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_22", Material.GOLDEN_HOE, (String)null, "&fGive &bSalmon &f3%").item());
    displayRecipes.add(new ItemStack(Material.SALMON));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_23", Material.GOLDEN_HOE, (String)null, "&fGive &bTropical Fish &f2%").item());
    displayRecipes.add(new ItemStack(Material.TROPICAL_FISH));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_24", Material.GOLDEN_HOE, (String)null, "&fGive &bInk Sac &f2%").item());
    displayRecipes.add(new ItemStack(Material.INK_SAC));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_25", Material.GOLDEN_HOE, (String)null, "&fGive &bNautilus &f5%").item());
    displayRecipes.add(new ItemStack(Material.NAUTILUS_SHELL));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_26", Material.GOLDEN_HOE, (String)null, "&fGive &bStick &f50%").item());
    displayRecipes.add(new ItemStack(Material.STICK));
    displayRecipes.add(new SlimefunItemStack("VIRTUAL_AQUARIUM_RECIPE_DISPLAY_27", Material.GOLDEN_HOE, (String)null, "&fGive &bString &f33%").item());
    displayRecipes.add(new ItemStack(Material.STRING));
    return displayRecipes;
  }

}