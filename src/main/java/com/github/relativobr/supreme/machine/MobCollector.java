package com.github.relativobr.supreme.machine;

import static com.github.relativobr.supreme.Supreme.getSupremeOptions;

import com.github.relativobr.supreme.generic.machine.SimpleItemWithLargeContainerMachine;
import com.github.relativobr.supreme.machine.recipe.MobCollectorMachineRecipe;
import com.github.relativobr.supreme.resource.SupremeComponents;
import com.github.relativobr.supreme.resource.magical.SupremeAttribute;
import com.github.relativobr.supreme.resource.magical.SupremeCetrus;
import com.github.relativobr.supreme.util.SupremeItemStack;
import com.github.relativobr.supreme.util.SupremeOptions;
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType;
import io.github.thebusybiscuit.slimefun4.core.attributes.MachineTier;
import io.github.thebusybiscuit.slimefun4.core.attributes.MachineType;
import io.github.thebusybiscuit.slimefun4.implementation.SlimefunItems;
import io.github.thebusybiscuit.slimefun4.libraries.commons.lang.Validate;
import io.github.thebusybiscuit.slimefun4.libraries.dough.inventory.InvUtils;
import io.github.thebusybiscuit.slimefun4.utils.ChestMenuUtils;
import io.github.thebusybiscuit.slimefun4.utils.LoreBuilder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import me.mrCookieSlime.CSCoreLibPlugin.Configuration.Config;
import me.mrCookieSlime.Slimefun.Objects.SlimefunItem.abstractItems.MachineRecipe;
import me.mrCookieSlime.Slimefun.Objects.handlers.BlockTicker;
import me.mrCookieSlime.Slimefun.api.BlockStorage;
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenu;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.*;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.springframework.scheduling.annotation.Async;

@Async
public class MobCollector extends SimpleItemWithLargeContainerMachine {

  public static final SlimefunItemStack MOB_COLLECTOR_MACHINE = new SupremeItemStack("SUPREME_MOB_COLLECTOR_MACHINE_I",
          Material.RESPAWN_ANCHOR, "&bMob Collector", "", "&fThis machine allows you to collect ",
          "&fitems from nearby mobs. (4 block)", "", LoreBuilder.machine(MachineTier.ADVANCED, MachineType.MACHINE),
          LoreBuilder.speed(1), LoreBuilder.powerBuffer(1000), LoreBuilder.powerPerSecond(20), "", "&3Supreme Machine");
  public static final ItemStack[] RECIPE_MOB_COLLECTOR_MACHINE = new ItemStack[]{SupremeComponents.RUSTLESS_MACHINE.item(),
          new ItemStack(Material.RESPAWN_ANCHOR), SupremeComponents.RUSTLESS_MACHINE.item(), SupremeComponents.INDUCTIVE_MACHINE.item(),
          SupremeComponents.SYNTHETIC_RUBY.item(), SupremeComponents.INDUCTIVE_MACHINE.item(), SupremeComponents.ADAMANTIUM_PLATE.item(),
          SlimefunItems.PROGRAMMABLE_ANDROID_3_BUTCHER.item(), SupremeComponents.ADAMANTIUM_PLATE.item()};

  public static final SlimefunItemStack MOB_COLLECTOR_MACHINE_II = new SupremeItemStack(
          "SUPREME_MOB_COLLECTOR_MACHINE_II", Material.RESPAWN_ANCHOR, "&bMob Collector II", "",
          "&fThis machine allows you to collect", "&f items from nearby mobs. (8 block)", "",
          LoreBuilder.machine(MachineTier.END_GAME, MachineType.MACHINE), LoreBuilder.speed(5),
          LoreBuilder.powerBuffer(5000), LoreBuilder.powerPerSecond(100), "", "&3Supreme Machine");
  public static final ItemStack[] RECIPE_MOB_COLLECTOR_MACHINE_II = new ItemStack[]{
          SupremeComponents.CONVEYANCE_MACHINE.item(), SupremeCetrus.CETRUS_LUMIUM.item(), SupremeComponents.CONVEYANCE_MACHINE.item(),
          SupremeComponents.INDUCTOR_MACHINE.item(), MobCollector.MOB_COLLECTOR_MACHINE.item(), SupremeComponents.INDUCTOR_MACHINE.item(),
          SupremeComponents.THORNERITE.item(), SupremeCetrus.CETRUS_IGNIS.item(), SupremeComponents.THORNERITE.item()};

  public static final SlimefunItemStack MOB_COLLECTOR_MACHINE_III = new SupremeItemStack(
          "SUPREME_MOB_COLLECTOR_MACHINE_III", Material.RESPAWN_ANCHOR, "&bMob Collector III", "",
          "&fThis machine allows you to collect", "&f items from nearby mobs. (16 block)", "",
          LoreBuilder.machine(MachineTier.END_GAME, MachineType.MACHINE), LoreBuilder.speed(15),
          LoreBuilder.powerBuffer(15000), LoreBuilder.powerPerSecond(300), "", "&3Supreme Machine");
  public static final ItemStack[] RECIPE_MOB_COLLECTOR_MACHINE_III = new ItemStack[]{SupremeComponents.THORNERITE.item(),
          SupremeAttribute.getBomb().item(), SupremeComponents.THORNERITE.item(), SupremeComponents.SUPREME.item(),
          MobCollector.MOB_COLLECTOR_MACHINE_II.item(), SupremeComponents.SUPREME.item(), SupremeComponents.CRYSTALLIZER_MACHINE.item(),
          SupremeCetrus.CETRUS_LUMIUM.item(), SupremeComponents.CRYSTALLIZER_MACHINE.item()};

  // FIX: Merubah static map menjadi instance field (non-static) untuk memperbaiki bug
  private final Map<Block, MachineRecipe> processing = new HashMap<>();
  private final Map<Block, Integer> progress = new HashMap<>();
  private final Set<MobCollectorMachineRecipe> mobCollectorMachineRecipes = new HashSet();
  private int mobRange = 4;

  // --- OPTIMIZATION START ---
  private static final String TICK_COUNT_KEY = "supreme_tick_count";
  // Menjalankan logika mesin setiap 10 tick (0.5 detik) daripada setiap tick
  private static final int MACHINE_TICK_RATE = 10;
  // --- OPTIMIZATION END ---

  @ParametersAreNonnullByDefault
  public MobCollector(ItemGroup category, SlimefunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
    super(category, item, recipeType, recipe);
  }


  @Override
  protected void registerDefaultRecipes() {
    SupremeOptions supremeOptions = getSupremeOptions();
    boolean customBc = supremeOptions.isCustomBc();
    this.recipes.clear();
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.GLASS_BOTTLE, this.getSpeed()),
                    new ItemStack(Material.HONEY_BOTTLE, this.getSpeed()),
                    (n) -> n.getType() == EntityType.BEE));
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.GLASS_BOTTLE, this.getSpeed()),
                    new ItemStack(Material.INK_SAC, this.getSpeed()),
                    (n) -> n.getType() == EntityType.SQUID));
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.GLASS_BOTTLE, this.getSpeed()),
                    new ItemStack(Material.GLOW_INK_SAC, this.getSpeed()),
                    (n) -> n.getType() == EntityType.GLOW_SQUID));
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.GLASS_BOTTLE, this.getSpeed()),
                    new SlimefunItemStack(SlimefunItems.FILLED_FLASK_OF_KNOWLEDGE, this.getSpeed()).item(),
                    (n) -> n.getType() == EntityType.WITHER));
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.GLASS_BOTTLE, this.getSpeed()),
                    new ItemStack(Material.DRAGON_BREATH, this.getSpeed()),
                    (n) -> n.getType() == EntityType.ENDER_DRAGON));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.HONEYCOMB, this.getSpeed()), (n) -> n.getType() == EntityType.BEE));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.WHITE_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.WHITE));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.ORANGE_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.ORANGE));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.MAGENTA_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.MAGENTA));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.LIGHT_BLUE_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.LIGHT_BLUE));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.YELLOW_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.YELLOW));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.LIME_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.LIME));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.PINK_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.PINK));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.GRAY_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.GRAY));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.LIGHT_GRAY_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.LIGHT_GRAY));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.CYAN_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.CYAN));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.PURPLE_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.PURPLE));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.BLUE_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.BLUE));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.BROWN_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.BROWN));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.GREEN_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.GREEN));
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
                    new ItemStack(Material.RED_WOOL, this.getSpeed()),
                    (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.RED));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.BLACK_WOOL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SHEEP && ((Sheep) n).getColor() == DyeColor.BLACK));
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
                    new ItemStack(Material.LEATHER, this.getSpeed()),
                    (n) -> n.getType() == EntityType.COW));
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
                    new ItemStack(Material.FEATHER, this.getSpeed()),
                    (n) -> n.getType() == EntityType.CHICKEN));
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
                    new ItemStack(Material.SPONGE, this.getSpeed()),
                    (n) -> n.getType() == EntityType.GUARDIAN));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new ItemStack(Material.SPIDER_EYE, this.getSpeed()),
            (n) -> n.getType() == EntityType.SPIDER));
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
                    new ItemStack(Material.COAL, this.getSpeed()),
                    (n) -> n.getType() == EntityType.WITHER_SKELETON));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
            new SlimefunItemStack(SlimefunItems.COMPRESSED_CARBON, this.getSpeed()).item(),
            (n) -> n.getType() == EntityType.WITHER));
    if (!customBc) {
      this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.SHEARS),
              new SlimefunItemStack(SlimefunItems.BASIC_CIRCUIT_BOARD, this.getSpeed()).item(),
              (n) -> n.getType() == EntityType.IRON_GOLEM));
    }
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.PHANTOM_MEMBRANE, this.getSpeed()),
            (n) -> n.getType() == EntityType.PHANTOM));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.ROTTEN_FLESH, this.getSpeed()),
            (n) -> n.getType() == EntityType.ZOMBIE));
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
                    new ItemStack(Material.BONE, this.getSpeed()),
                    (n) -> n.getType() == EntityType.SKELETON));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.GUNPOWDER, this.getSpeed()),
            (n) -> n.getType() == EntityType.CREEPER));
    if (!customBc) {
      this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
              new ItemStack(Material.SLIME_BALL, this.getSpeed()),
              (n) -> n.getType() == EntityType.SLIME));
    }
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.STRING, this.getSpeed()), (n) -> n.getType() == EntityType.SPIDER));
    if (!customBc) {
      this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
              new ItemStack(Material.WITHER_SKELETON_SKULL, this.getSpeed()),
              (n) -> n.getType() == EntityType.WITHER_SKELETON));
    }
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.ENDER_PEARL, this.getSpeed()),
            (n) -> n.getType() == EntityType.ENDERMAN));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.BLAZE_ROD, this.getSpeed()),
            (n) -> n.getType() == EntityType.BLAZE));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.MAGMA_CREAM, this.getSpeed()),
            (n) -> n.getType() == EntityType.MAGMA_CUBE));
    if (!customBc) {
      this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
              new ItemStack(Material.NETHER_STAR, this.getSpeed()),
              (n) -> n.getType() == EntityType.WITHER));
      this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
              new ItemStack(Material.GHAST_TEAR, this.getSpeed()),
              (n) -> n.getType() == EntityType.GHAST));
      this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
              new ItemStack(Material.TOTEM_OF_UNDYING, this.getSpeed()),
              (n) -> n.getType() == EntityType.RAVAGER));
    }
    this.addProduce(
            new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
                    new ItemStack(Material.BEEF, this.getSpeed()),
                    (n) -> n.getType() == EntityType.COW));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.PORKCHOP, this.getSpeed()), (n) -> n.getType() == EntityType.PIG));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.CHICKEN, this.getSpeed()),
            (n) -> n.getType() == EntityType.CHICKEN));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.MUTTON, this.getSpeed()), (n) -> n.getType() == EntityType.SHEEP));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.SNOWBALL, this.getSpeed()),
            (n) -> n.getType() == EntityType.SNOW_GOLEM));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.IRON_INGOT, this.getSpeed()),
            (n) -> n.getType() == EntityType.IRON_GOLEM));
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.NAUTILUS_SHELL, this.getSpeed()),
            (n) -> n.getType() == EntityType.DROWNED));
    if (!customBc) {
      this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
              new ItemStack(Material.PRISMARINE_SHARD, this.getSpeed()),
              (n) -> n.getType() == EntityType.GUARDIAN));
      this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
              new ItemStack(Material.PRISMARINE_CRYSTALS, this.getSpeed()),
              (n) -> n.getType() == EntityType.ELDER_GUARDIAN));
    }
    this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.IRON_SWORD),
            new ItemStack(Material.GLASS_BOTTLE, this.getSpeed()),
            (n) -> n.getType() == EntityType.WITCH));
    if (!customBc) {
      this.addProduce(new MobCollectorMachineRecipe(new ItemStack(Material.GOLD_INGOT),
              new SlimefunItemStack(SlimefunItems.STRANGE_NETHER_GOO, this.getSpeed()).item(),
              (n) -> n.getType() == EntityType.PIGLIN));
    }
  }


  public void addProduce(@Nonnull MobCollectorMachineRecipe produce) {
    Validate.notNull(produce, "A produce cannot be null");
    this.mobCollectorMachineRecipes.add(produce);
  }

  @Override
  public void preRegister() {
    this.addItemHandler(new BlockTicker() {
      public void tick(Block b, SlimefunItem sf, Config data) {
        // --- OPTIMIZATION START ---
        // Logika tick-skipping
        String counterStr = data.getString(TICK_COUNT_KEY); // Ambil sebagai String
        int counter = 0;
        if (counterStr != null) {
          try {
            counter = Integer.parseInt(counterStr); // Parse ke int
          } catch (NumberFormatException e) {
            counter = 0; // Reset jika bukan angka
          }
        }

        if (counter < MACHINE_TICK_RATE) {
          data.setValue(TICK_COUNT_KEY, String.valueOf(counter + 1)); // Simpan sebagai String
          return;
        }
        // Jika sudah waktunya, reset counter dan jalankan logika mesin
        data.setValue(TICK_COUNT_KEY, "0"); // Simpan sebagai String
        MobCollector.this.machineTick(b, MACHINE_TICK_RATE); // Panggil logika mesin yang sebenarnya
        // --- OPTIMIZATION END ---
      }

      public boolean isSynchronized() {
        // FIX: Diubah kembali ke true (synchronous) untuk memperbaiki error 'main thread check'
        // Ini mungkin mengembalikan sedikit lag, tapi akan menghentikan block menghilang.
        return true;
      }
    });
  }

  @Nonnull
  @Override
  public List<ItemStack> getDisplayRecipes() {
    return MobCollectorMachineRecipe.getAllRecipe();
  }

  @Nonnull
  @Override
  public String getRecipeSectionLabel(@Nonnull Player p) {
    return "&7Collects:";
  }


  @Override
  protected MachineRecipe findNextRecipe(@Nonnull BlockMenu inv) {
    int[] inputSlots = this.getInputSlots();

    for (int i = 0; i < inputSlots.length; ++i) {
      int slot = inputSlots[i];
      Iterator iterator = this.mobCollectorMachineRecipes.iterator();

      while (iterator.hasNext()) {
        MobCollectorMachineRecipe produce = (MobCollectorMachineRecipe) iterator.next();
        ItemStack itemInSlot = inv.getItemInSlot(slot);
        final ItemStack itemInInput = produce.getInput()[0];

        // --- OPTIMIZATION START ---
        // Mengganti InvUtils.fits(inv.toInventory(), ...) dengan inv.fits(...)
        if (itemInSlot != null && itemInInput != null && (itemInSlot.getType() == itemInInput.getType())
                && inv.fits(produce.getOutput()[0], this.getOutputSlots())) {
          // --- OPTIMIZATION END ---

          Block invBlock = inv.getBlock();
          produce.getClass();
          if (this.isAnimalNearby(invBlock, produce::test)) {
            if (itemInSlot.getType() == Material.GLASS_BOTTLE) {
              inv.consumeItem(slot, this.getSpeed());
              return produce; // Valid: Consumed bottle
            } else {
              ItemMeta itemMeta = itemInSlot.getItemMeta();

              // FIX: Periksa apakah meta adalah instance dari Damageable SEBELUM melakukan cast
              if(itemMeta != null && itemMeta instanceof Damageable) {
                Damageable durability = (Damageable) itemMeta;

                // FIX: Periksa apakah item unbreakable. Jika ya, jangan proses.
                if (itemMeta.isUnbreakable()) {
                  continue; // Item ini tidak valid (unbreakable), periksa resep berikutnya
                }

                // Item ini Damageable dan tidak unbreakable, lanjutkan
                int current = durability.getDamage();
                if (current + 2 >= itemInSlot.getType().getMaxDurability()) {
                  inv.consumeItem(slot);
                } else { //reduce
                  ((Damageable) itemMeta).setDamage(current + 2);
                  itemInSlot.setItemMeta(itemMeta);
                  inv.replaceExistingItem(slot, itemInSlot); // Pastikan inventory di-update
                }
                return produce; // Valid: Item telah didamage/dikonsumsi
              } else {
                // Item ini bukan Damageable (mungkin item custom), jadi ini input yang tidak valid
                continue; // Periksa resep berikutnya
              }
            }
            // Baris 'return produce;' yang asli ada di sini, itu salah.
          }
        }
      }
    }

    return null;
  }

  @ParametersAreNonnullByDefault
  private boolean isAnimalNearby(Block b, Predicate<LivingEntity> predicate) {
    return !b.getWorld().getNearbyEntities(b.getLocation(), mobRange, mobRange, mobRange, (n) -> {
      return this.isValidAnimal(n, predicate);
    }).isEmpty();
  }

  @ParametersAreNonnullByDefault
  private boolean isValidAnimal(Entity n, Predicate<LivingEntity> predicate) {
    return n instanceof LivingEntity && predicate.test((LivingEntity) n);
  }

  public final MobCollector setMobRange(int value) {
    this.mobRange = value;
    return this;
  }

  // Mengganti nama metode tick(b) menjadi machineTick(b, tickRate)
  protected void machineTick(Block b, int tickRate) {
    BlockMenu inv = BlockStorage.getInventory(b);
    if (inv == null) {
      return;
    }

    if (isProcessing(b)) {

      var recipeOutput = processing.get(b).getOutput();
      if (notHasSpaceOutput(inv, recipeOutput)) {
        updateStatusOutputFull(inv);
        return;
      }

      // --- OPTIMIZATION START ---
      // Hitung total energi yang dibutuhkan untuk tick yang dilewati
      int energyNeeded = getEnergyConsumption() * tickRate;
      if (getCharge(b.getLocation()) < energyNeeded) {
        updateStatusConnectEnergy(inv, recipeOutput[0]);
        return;
      }

      // Gunakan removeCharge untuk mengurangi total energi yang dibutuhkan
      removeCharge(b.getLocation(), energyNeeded);
      // --- OPTIMIZATION END ---

      int timeleft = progress.get(b);
      if (timeleft > 0) {
        ChestMenuUtils.updateProgressbar(inv, getStatusSlot(), timeleft, processing.get(b).getTicks(), getProgressBar());

        // --- OPTIMIZATION START ---
        // Kurangi progress berdasarkan kecepatan DAN tick rate
        int time = timeleft - (getSpeed() * tickRate);
        // --- OPTIMIZATION END ---

        if (time < 0) {
          time = 0;
        }
        progress.put(b, time);
      } else {
        for (ItemStack output : recipeOutput) {
          if(output != null){
            ItemStack clone = output.clone();
            clone.setAmount(1);
            inv.pushItem(clone, getOutputSlots());
          }
        }
        progress.remove(b);
        processing.remove(b);
        updateStatusReset(inv);
      }
    } else {
      MachineRecipe next = findNextRecipe(inv);
      if (next != null) {
        processing.put(b, next);
        progress.put(b, next.getTicks());
      } else {
        updateStatusReset(inv);
      }
    }
  }

  // Kita perlu override tick(b) agar tidak memanggil implementasi dari GenericMachine,
  // karena BlockTicker kita sekarang memanggil machineTick(b, tickRate)
  @Override
  protected void tick(Block b) {
    // Kosongkan. Logika dipindahkan ke machineTick(b, tickRate)
  }

  @Nonnull
  @Override
  public String getMachineIdentifier() {
    return "MOB_COLLECTOR";
  }

  @Override
  public ItemStack getProgressBar() {
    return new ItemStack(Material.IRON_SWORD);
  }

  public MachineRecipe getProcessing(Block b) {
    return processing.get(b);
  }

  public boolean isProcessing(Block b) {
    return getProcessing(b) != null;
  }

}