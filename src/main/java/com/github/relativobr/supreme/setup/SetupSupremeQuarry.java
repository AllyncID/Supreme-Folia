package com.github.relativobr.supreme.setup;

import static com.github.relativobr.supreme.util.ItemUtil.getOutputQuarry;

import com.github.relativobr.supreme.Supreme;
import com.github.relativobr.supreme.machine.AbstractQuarry;
import com.github.relativobr.supreme.machine.SupremeQuarry;
import com.github.relativobr.supreme.util.ItemGroups;
import com.github.relativobr.supreme.util.ItemUtil;
import com.github.relativobr.supreme.util.SupremeQuarryOutput;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;

public class SetupSupremeQuarry {

  public static void setup(Supreme sup) {

    SupremeQuarryOutput stoneOutput = getOutputQuarry(SupremeQuarry.STONE_QUARRY);
    SlimefunItemStack stoneQuarryItem = ItemUtil.createQuarryDisplayItem(SupremeQuarry.STONE_QUARRY, stoneOutput);
    AbstractQuarry quarryCobblestone = new AbstractQuarry(ItemGroups.MACHINES_CATEGORY, stoneQuarryItem,
        SupremeQuarry.RECIPE_STONE_QUARRY).setOutput(stoneOutput).setCapacity(1000).setEnergyConsumption(10);
    ItemUtil.addLoreQuarry(quarryCobblestone);
    quarryCobblestone.register(sup);

    SupremeQuarryOutput coalOutput = getOutputQuarry(SupremeQuarry.COAL_QUARRY);
    SlimefunItemStack coalQuarryItem = ItemUtil.createQuarryDisplayItem(SupremeQuarry.COAL_QUARRY, coalOutput);
    AbstractQuarry quarryCoal = new AbstractQuarry(ItemGroups.MACHINES_CATEGORY, coalQuarryItem,
        SupremeQuarry.RECIPE_COAL_QUARRY).setOutput(coalOutput).setCapacity(1000).setEnergyConsumption(10);
    ItemUtil.addLoreQuarry(quarryCoal);
    quarryCoal.register(sup);

    SupremeQuarryOutput ironOutput = getOutputQuarry(SupremeQuarry.IRON_QUARRY);
    SlimefunItemStack ironQuarryItem = ItemUtil.createQuarryDisplayItem(SupremeQuarry.IRON_QUARRY, ironOutput);
    AbstractQuarry quarryIron = new AbstractQuarry(ItemGroups.MACHINES_CATEGORY, ironQuarryItem,
        SupremeQuarry.RECIPE_IRON_QUARRY).setOutput(ironOutput).setCapacity(1000).setEnergyConsumption(10);
    ItemUtil.addLoreQuarry(quarryIron);
    quarryIron.register(sup);

    SupremeQuarryOutput goldOutput = getOutputQuarry(SupremeQuarry.GOLD_QUARRY);
    SlimefunItemStack goldQuarryItem = ItemUtil.createQuarryDisplayItem(SupremeQuarry.GOLD_QUARRY, goldOutput);
    AbstractQuarry quarryGold = new AbstractQuarry(ItemGroups.MACHINES_CATEGORY, goldQuarryItem,
        SupremeQuarry.RECIPE_GOLD_QUARRY).setOutput(goldOutput).setCapacity(1000).setEnergyConsumption(10);
    ItemUtil.addLoreQuarry(quarryGold);
    quarryGold.register(sup);

    SupremeQuarryOutput diamondOutput = getOutputQuarry(SupremeQuarry.DIAMOND_QUARRY);
    SlimefunItemStack diamondQuarryItem = ItemUtil.createQuarryDisplayItem(SupremeQuarry.DIAMOND_QUARRY, diamondOutput);
    AbstractQuarry quarryDiamond = new AbstractQuarry(ItemGroups.MACHINES_CATEGORY, diamondQuarryItem,
        SupremeQuarry.RECIPE_DIAMOND_QUARRY).setOutput(diamondOutput).setCapacity(1000).setEnergyConsumption(10);
    ItemUtil.addLoreQuarry(quarryDiamond);
    quarryDiamond.register(sup);

    SupremeQuarryOutput thorniumOutput = getOutputQuarry(SupremeQuarry.THORNIUM_QUARRY);
    SlimefunItemStack thorniumQuarryItem = ItemUtil.createQuarryDisplayItem(SupremeQuarry.THORNIUM_QUARRY, thorniumOutput);
    AbstractQuarry quarryThornium = new AbstractQuarry(ItemGroups.MACHINES_CATEGORY, thorniumQuarryItem,
        SupremeQuarry.RECIPE_THORNIUM_QUARRY).setOutput(thorniumOutput).setCapacity(1000).setEnergyConsumption(10);
    ItemUtil.addLoreQuarry(quarryThornium);
    quarryThornium.register(sup);

    SupremeQuarryOutput supremeNuggetsOutput = getOutputQuarry(SupremeQuarry.SUPREME_NUGGETS_QUARRY);
    SlimefunItemStack supremeNuggetsQuarryItem = ItemUtil.createQuarryDisplayItem(SupremeQuarry.SUPREME_NUGGETS_QUARRY,
        supremeNuggetsOutput);
    AbstractQuarry quarrySupremeNuggets = new AbstractQuarry(ItemGroups.MACHINES_CATEGORY,
        supremeNuggetsQuarryItem, SupremeQuarry.RECIPE_SUPREME_NUGGETS_QUARRY).setOutput(
        supremeNuggetsOutput).setCapacity(1000).setEnergyConsumption(10);
    ItemUtil.addLoreQuarry(quarrySupremeNuggets);
    quarrySupremeNuggets.register(sup);
  }
}
