package com.github.relativobr.supreme.machine;

import com.github.relativobr.supreme.generic.machine.SimpleItemWithLargeContainerMachine;
import com.github.relativobr.supreme.machine.recipe.VirtualAquariumMachineRecipe;
import com.github.relativobr.supreme.resource.SupremeComponents;
import com.github.relativobr.supreme.resource.magical.SupremeAttribute;
import com.github.relativobr.supreme.resource.magical.SupremeCetrus;
import com.github.relativobr.supreme.util.SupremeItemStack;
import com.github.relativobr.supreme.util.UtilMachine;
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType;
import io.github.thebusybiscuit.slimefun4.core.attributes.MachineTier;
import io.github.thebusybiscuit.slimefun4.core.attributes.MachineType;
import io.github.thebusybiscuit.slimefun4.implementation.SlimefunItems;
import io.github.thebusybiscuit.slimefun4.libraries.dough.inventory.InvUtils;
import io.github.thebusybiscuit.slimefun4.utils.ChestMenuUtils;
import io.github.thebusybiscuit.slimefun4.utils.LoreBuilder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import me.mrCookieSlime.CSCoreLibPlugin.Configuration.Config;
import me.mrCookieSlime.Slimefun.Objects.SlimefunItem.abstractItems.MachineRecipe;
import me.mrCookieSlime.Slimefun.Objects.handlers.BlockTicker;
import me.mrCookieSlime.Slimefun.api.BlockStorage;
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenu;
import io.github.thebusybiscuit.slimefun4.libraries.commons.lang.Validate;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.springframework.scheduling.annotation.Async;

@Async
public class VirtualAquarium extends SimpleItemWithLargeContainerMachine {

  public static final SlimefunItemStack VIRTUAL_AQUARIUM_MACHINE = new SupremeItemStack("SUPREME_VIRTUAL_AQUARIUM_I",
          Material.DARK_PRISMARINE, "&bVirtual Aquarium", "", "&fThis machine allows you to collect ",
          "&f items that are collected at sea.", "", LoreBuilder.machine(MachineTier.ADVANCED, MachineType.MACHINE),
          LoreBuilder.speed(1), LoreBuilder.powerBuffer(1000), LoreBuilder.powerPerSecond(20), "", "&3Supreme Machine");
  public static final ItemStack[] RECIPE_VIRTUAL_AQUARIUM_MACHINE = new ItemStack[]{SupremeComponents.SYNTHETIC_RUBY.item(),
          new ItemStack(Material.FISHING_ROD), SupremeComponents.SYNTHETIC_RUBY.item(), SupremeComponents.INDUCTIVE_MACHINE.item(),
          SupremeComponents.PETRIFIER_MACHINE.item(), SupremeComponents.INDUCTIVE_MACHINE.item(), SupremeComponents.ADAMANTIUM_PLATE.item(),
          SlimefunItems.PROGRAMMABLE_ANDROID_2_FISHERMAN.item(), SupremeComponents.ADAMANTIUM_PLATE.item()};

  public static final SlimefunItemStack VIRTUAL_AQUARIUM_MACHINE_II = new SupremeItemStack(
          "SUPREME_VIRTUAL_AQUARIUM_II", Material.DARK_PRISMARINE, "&bVirtual Aquarium II", "",
          "&fThis machine allows you to collect", "&f items that are collected at sea.", "",
          LoreBuilder.machine(MachineTier.END_GAME, MachineType.MACHINE), LoreBuilder.speed(5),
          LoreBuilder.powerBuffer(5000), LoreBuilder.powerPerSecond(100), "", "&3Supreme Machine");
  public static final ItemStack[] RECIPE_VIRTUAL_AQUARIUM_MACHINE_II = new ItemStack[]{
          SupremeComponents.CONVEYANCE_MACHINE.item(), SupremeCetrus.CETRUS_LUMIUM.item(), SupremeComponents.CONVEYANCE_MACHINE.item(),
          SupremeComponents.INDUCTOR_MACHINE.item(), VirtualAquarium.VIRTUAL_AQUARIUM_MACHINE.item(), SupremeComponents.INDUCTOR_MACHINE.item(),
          SupremeComponents.THORNERITE.item(), SupremeCetrus.CETRUS_IGNIS.item(), SupremeComponents.THORNERITE.item()};

  public static final SlimefunItemStack VIRTUAL_AQUARIUM_MACHINE_III = new SupremeItemStack(
          "SUPREME_VIRTUAL_AQUARIUM_III", Material.DARK_PRISMARINE, "&bVirtual Aquarium III", "",
          "&fThis machine allows you to collect", "&f items that are collected at sea.", "",
          LoreBuilder.machine(MachineTier.END_GAME, MachineType.MACHINE), LoreBuilder.speed(15),
          LoreBuilder.powerBuffer(15000), LoreBuilder.powerPerSecond(300), "", "&3Supreme Machine");
  public static final ItemStack[] RECIPE_VIRTUAL_AQUARIUM_MACHINE_III = new ItemStack[]{SupremeComponents.THORNERITE.item(),
          SupremeAttribute.getMagic().item(), SupremeComponents.THORNERITE.item(), SupremeComponents.SUPREME.item(),
          VirtualAquarium.VIRTUAL_AQUARIUM_MACHINE_II.item(), SupremeComponents.SUPREME.item(), SupremeComponents.CRYSTALLIZER_MACHINE.item(),
          SupremeCetrus.CETRUS_LUMIUM.item(), SupremeComponents.CRYSTALLIZER_MACHINE.item()};

  // FIX: Merubah static map menjadi instance field (non-static) untuk memperbaiki bug
  private final Map<Block, MachineRecipe> processing = new HashMap<>();
  private final Map<Block, Integer> progress = new HashMap<>();
  private final Set<VirtualAquariumMachineRecipe> virtualAquariumMachineRecipe = new HashSet();

  // --- OPTIMIZATION START ---
  private static final String TICK_COUNT_KEY = "supreme_tick_count";
  // Menjalankan logika mesin setiap 10 tick (0.5 detik) daripada setiap tick
  private static final int MACHINE_TICK_RATE = 10;
  // --- OPTIMIZATION END ---

  @ParametersAreNonnullByDefault
  public VirtualAquarium(ItemGroup category, SlimefunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
    super(category, item, recipeType, recipe);
  }

  @Override
  protected void registerDefaultRecipes() {
    this.recipes.clear();
    this.addProduce(new VirtualAquariumMachineRecipe(new ItemStack(Material.FISHING_ROD),
            new ItemStack[]{new ItemStack(Material.SPONGE, 2), new ItemStack(Material.SEA_LANTERN, 2),
                    new ItemStack(Material.COD, 20), new ItemStack(Material.SALMON, 20),
                    new ItemStack(Material.TROPICAL_FISH, 20), new ItemStack(Material.INK_SAC, 20),
                    new ItemStack(Material.NAUTILUS_SHELL, 6), new ItemStack(Material.STICK, 5),
                    new ItemStack(Material.STRING, 5)}));
    this.addProduce(new VirtualAquariumMachineRecipe(new ItemStack(Material.TRIDENT),
            new ItemStack[]{new ItemStack(Material.SPONGE, 10), new ItemStack(Material.SEA_LANTERN, 10),
                    new ItemStack(Material.COD, 5), new ItemStack(Material.SALMON, 5), new ItemStack(Material.TROPICAL_FISH, 5),
                    new ItemStack(Material.INK_SAC, 5), new ItemStack(Material.NAUTILUS_SHELL, 20),
                    new ItemStack(Material.STICK, 20), new ItemStack(Material.STRING, 20)}));
    this.addProduce(new VirtualAquariumMachineRecipe(new ItemStack(Material.GOLDEN_HOE),
            new ItemStack[]{new ItemStack(Material.SPONGE, 1), new ItemStack(Material.SEA_LANTERN, 1),
                    new ItemStack(Material.COD, 3), new ItemStack(Material.SALMON, 3), new ItemStack(Material.TROPICAL_FISH, 2),
                    new ItemStack(Material.INK_SAC, 2), new ItemStack(Material.NAUTILUS_SHELL, 5),
                    new ItemStack(Material.STICK, 50), new ItemStack(Material.STRING, 33)}));

  }


  public void addProduce(@Nonnull VirtualAquariumMachineRecipe produce) {
    Validate.notNull(produce, "A produce cannot be null");
    this.virtualAquariumMachineRecipe.add(produce);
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
        VirtualAquarium.this.machineTick(b, MACHINE_TICK_RATE); // Panggil logika mesin yang sebenarnya
        // --- OPTIMIZATION END ---
      }

      public boolean isSynchronized() {
        // FIX: Diubah ke false (asynchronous) untuk menghilangkan lag
        return false;
      }
    });
  }

  @Nonnull
  @Override
  public List<ItemStack> getDisplayRecipes() {
    return VirtualAquariumMachineRecipe.getAllRecipe();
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
      Iterator iterator = this.virtualAquariumMachineRecipe.iterator();

      while (iterator.hasNext()) {
        VirtualAquariumMachineRecipe produce = (VirtualAquariumMachineRecipe) iterator.next();
        ItemStack itemInSlot = inv.getItemInSlot(slot);
        final ItemStack itemInInput = produce.getInput()[0];

        // --- OPTIMIZATION START ---
        // Mengganti InvUtils.fits(inv.toInventory(), ...) dengan inv.fits(...)
        // inv.toInventory() tidak thread-safe dan tidak diperlukan di sini
        if (itemInSlot != null && itemInInput != null && (itemInSlot.getType() == itemInInput.getType())
                && inv.fits(produce.getOutput()[0], this.getOutputSlots())) {
          // --- OPTIMIZATION END ---

          ItemMeta itemMeta = itemInSlot.getItemMeta();

          if(itemMeta != null && !itemMeta.isUnbreakable()){
            Damageable durability = (Damageable) itemMeta;
            int current = durability.getDamage();
            if (current + 2 >= itemInSlot.getType().getMaxDurability()) {
              inv.consumeItem(slot);
            } else {
              ((Damageable) itemMeta).setDamage(current + 2);
              itemInSlot.setItemMeta(itemMeta);
              inv.replaceExistingItem(slot, itemInSlot);
            }
          }
          return produce;
        }
      }
    }

    return null;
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
        ChestMenuUtils.updateProgressbar(inv, this.getStatusSlot(), timeleft, processing.get(b).getTicks(), getProgressBar());

        // --- OPTIMIZATION START ---
        // Kurangi progress berdasarkan kecepatan DAN tick rate
        int time = timeleft - (getSpeed() * tickRate);
        // --- OPTIMIZATION END ---

        if (time < 0) {
          time = 0;
        }
        progress.put(b, time);
      } else {
        ItemStack material = UtilMachine.getMaterial(recipeOutput, UtilMachine.getRandomInt());
        if (material != null) {
          final ItemStack itemStack = material.clone();
          itemStack.setAmount(1);
          inv.pushItem(itemStack, getOutputSlots());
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
    return "VIRTUAL_AQUARIUM";
  }

  @Override
  public ItemStack getProgressBar() {
    return new ItemStack(Material.FISHING_ROD);
  }


  public MachineRecipe getProcessing(Block b) {
    return processing.get(b);
  }

  public boolean isProcessing(Block b) {
    return getProcessing(b) != null;
  }


}