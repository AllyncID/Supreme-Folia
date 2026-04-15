package com.github.relativobr.supreme.machine.recipe;

import static com.github.relativobr.supreme.Supreme.getSupremeOptions;

import com.github.relativobr.supreme.Supreme;
import com.github.relativobr.supreme.util.SupremeOptions;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.implementation.SlimefunItems;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import me.mrCookieSlime.Slimefun.Objects.SlimefunItem.abstractItems.MachineRecipe;
import io.github.thebusybiscuit.slimefun4.libraries.commons.lang.Validate;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.ItemStack;

public class MobCollectorMachineRecipe extends MachineRecipe implements Predicate<LivingEntity> {

  private final Predicate<LivingEntity> predicate;

  @ParametersAreNonnullByDefault
  public MobCollectorMachineRecipe(ItemStack input, ItemStack result, Predicate<LivingEntity> predicate) {
    super(Supreme.getSupremeOptions().getBaseTimeMobCollector(), new ItemStack[]{input}, new ItemStack[]{result});
    Validate.notNull(predicate, "The Predicate must not be null");
    this.predicate = predicate;
  }

  public static List<ItemStack> getAllRecipe() {

    SupremeOptions supremeOptions = getSupremeOptions();

    List<ItemStack> displayRecipes = new ArrayList();
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_1", Material.GLASS_BOTTLE, (String) null, "&fRequires &bBee &fnearby").item());
    displayRecipes.add(new ItemStack(Material.HONEY_BOTTLE));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_2", Material.GLASS_BOTTLE, (String) null, "&fRequires &bSquid &fnearby").item());
    displayRecipes.add(new ItemStack(Material.INK_SAC));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_3", Material.GLASS_BOTTLE, (String) null, "&fRequires &bGlowSquid &fnearby").item());
    displayRecipes.add(new ItemStack(Material.GLOW_INK_SAC));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_4", Material.GLASS_BOTTLE, (String) null, "&fRequires &bWither &fnearby").item());
    displayRecipes.add(new ItemStack(Material.EXPERIENCE_BOTTLE));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_5", Material.GLASS_BOTTLE, (String) null, "&fRequires &bEnderDragon &fnearby").item());
    displayRecipes.add(new ItemStack(Material.DRAGON_BREATH));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_6", Material.SHEARS, (String) null, "&fRequires &bBee &fnearby").item());
    displayRecipes.add(new ItemStack(Material.HONEYCOMB));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_7", Material.SHEARS, (String) null, "&fRequires &bSheep &fnearby (with color)").item());
    displayRecipes.add(new ItemStack(Material.WHITE_WOOL));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_8", Material.SHEARS, (String) null, "&fRequires &bCow &fnearby").item());
    displayRecipes.add(new ItemStack(Material.LEATHER));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_9", Material.SHEARS, (String) null, "&fRequires &bChicken &fnearby").item());
    displayRecipes.add(new ItemStack(Material.FEATHER));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_10", Material.SHEARS, (String) null, "&fRequires &bGuardian &fnearby").item());
    displayRecipes.add(new ItemStack(Material.SPONGE));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_11", Material.SHEARS, (String) null, "&fRequires &bSpider &fnearby").item());
    displayRecipes.add(new ItemStack(Material.SPIDER_EYE));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_12", Material.SHEARS, (String) null, "&fRequires &bWither Skeleton &fnearby").item());
    displayRecipes.add(new ItemStack(Material.COAL));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_13", Material.SHEARS, (String) null, "&fRequires &bWither &fnearby").item());
    displayRecipes.add(SlimefunItems.COMPRESSED_CARBON.item());
    if (!supremeOptions.isCustomBc()) {
      displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_14", Material.SHEARS, (String) null, "&fRequires &bIronGolem &fnearby").item());
      displayRecipes.add(SlimefunItems.BASIC_CIRCUIT_BOARD.item());
    }
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_15", Material.IRON_SWORD, (String) null, "&fRequires &bPhantom &fnearby").item());
    displayRecipes.add(new ItemStack(Material.PHANTOM_MEMBRANE));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_16", Material.IRON_SWORD, (String) null, "&fRequires &bZombie &fnearby").item());
    displayRecipes.add(new ItemStack(Material.ROTTEN_FLESH));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_17", Material.IRON_SWORD, (String) null, "&fRequires &bSkeleton &fnearby").item());
    displayRecipes.add(new ItemStack(Material.BONE));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_18", Material.IRON_SWORD, (String) null, "&fRequires &bCreeper &fnearby").item());
    displayRecipes.add(new ItemStack(Material.GUNPOWDER));
    if (!supremeOptions.isCustomBc()) {
      displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_19", Material.IRON_SWORD, (String) null, "&fRequires &bSlime &fnearby").item());
      displayRecipes.add(new ItemStack(Material.SLIME_BALL));
    }
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_20", Material.IRON_SWORD, (String) null, "&fRequires &bSpider &fnearby").item());
    displayRecipes.add(new ItemStack(Material.STRING));
    if (!supremeOptions.isCustomBc()) {
      displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_21", Material.IRON_SWORD, (String) null, "&fRequires &bWither Skeleton &fnearby").item());
      displayRecipes.add(new ItemStack(Material.WITHER_SKELETON_SKULL));
    }
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_22", Material.IRON_SWORD, (String) null, "&fRequires &bEnderman &fnearby").item());
    displayRecipes.add(new ItemStack(Material.ENDER_PEARL));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_23", Material.IRON_SWORD, (String) null, "&fRequires &bBlaze &fnearby").item());
    displayRecipes.add(new ItemStack(Material.BLAZE_ROD));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_24", Material.IRON_SWORD, (String) null, "&fRequires &bMagmaCube &fnearby").item());
    displayRecipes.add(new ItemStack(Material.MAGMA_CREAM));
    if (!supremeOptions.isCustomBc()) {
      displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_25", Material.IRON_SWORD, (String) null, "&fRequires &bWither &fnearby").item());
      displayRecipes.add(new ItemStack(Material.NETHER_STAR));
      displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_26", Material.IRON_SWORD, (String) null, "&fRequires &bGhast &fnearby").item());
      displayRecipes.add(new ItemStack(Material.GHAST_TEAR));
      displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_27", Material.IRON_SWORD, (String) null, "&fRequires &bRavager &fnearby").item());
      displayRecipes.add(new ItemStack(Material.TOTEM_OF_UNDYING));
    }
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_28", Material.IRON_SWORD, (String) null, "&fRequires &bCow &fnearby").item());
    displayRecipes.add(new ItemStack(Material.BEEF));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_29", Material.IRON_SWORD, (String) null, "&fRequires &bPig &fnearby").item());
    displayRecipes.add(new ItemStack(Material.PORKCHOP));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_30", Material.IRON_SWORD, (String) null, "&fRequires &bChicken &fnearby").item());
    displayRecipes.add(new ItemStack(Material.CHICKEN));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_31", Material.IRON_SWORD, (String) null, "&fRequires &bSheep &fnearby").item());
    displayRecipes.add(new ItemStack(Material.MUTTON));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_32", Material.IRON_SWORD, (String) null, "&fRequires &bSnowman &fnearby").item());
    displayRecipes.add(new ItemStack(Material.SNOWBALL));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_33", Material.IRON_SWORD, (String) null, "&fRequires &bIronGolem &fnearby").item());
    displayRecipes.add(new ItemStack(Material.IRON_INGOT));
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_34", Material.IRON_SWORD, (String) null, "&fRequires &bDrowned &fnearby").item());
    displayRecipes.add(new ItemStack(Material.NAUTILUS_SHELL));
    if (!supremeOptions.isCustomBc()) {
      displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_35", Material.IRON_SWORD, (String) null, "&fRequires &bGuardian &fnearby").item());
      displayRecipes.add(new ItemStack(Material.PRISMARINE_SHARD));
      displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_36", Material.IRON_SWORD, (String) null, "&fRequires &bElderGuardian &fnearby").item());
      displayRecipes.add(new ItemStack(Material.PRISMARINE_CRYSTALS));
    }
    displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_37", Material.IRON_SWORD, (String) null, "&fRequires &bWitch &fnearby").item());
    displayRecipes.add(new ItemStack(Material.GLASS_BOTTLE));
    if (!supremeOptions.isCustomBc()) {
      displayRecipes.add(new SlimefunItemStack("MOB_COLLECTOR_RECIPE_DISPLAY_38", Material.GOLD_INGOT, (String) null, "&fRequires &bPiglin &fnearby").item());
      displayRecipes.add(SlimefunItems.STRANGE_NETHER_GOO.item());
    }
    return displayRecipes;
  }

  @Override
  public boolean test(@Nonnull LivingEntity entity) {
    return this.predicate.test(entity);
  }

}
