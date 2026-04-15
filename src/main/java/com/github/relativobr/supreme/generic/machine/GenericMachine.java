package com.github.relativobr.supreme.generic.machine;

import static java.util.Objects.nonNull;

import com.github.relativobr.supreme.Supreme;
import com.github.relativobr.supreme.generic.recipe.AbstractItemRecipe;
import com.github.relativobr.supreme.generic.recipe.InventoryRecipe;
import io.github.thebusybiscuit.slimefun4.api.items.ItemGroup;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.api.recipes.RecipeType;
import io.github.thebusybiscuit.slimefun4.core.attributes.NotHopperable;
import io.github.thebusybiscuit.slimefun4.core.attributes.RecipeDisplayItem;
import io.github.thebusybiscuit.slimefun4.core.handlers.BlockBreakHandler;
import io.github.thebusybiscuit.slimefun4.implementation.Slimefun;
import io.github.thebusybiscuit.slimefun4.implementation.handlers.SimpleBlockBreakHandler;
import io.github.thebusybiscuit.slimefun4.libraries.dough.protection.Interaction;
// Keep this import just in case, though we might not use it directly here.
import io.github.thebusybiscuit.slimefun4.libraries.dough.inventory.InvUtils;
import io.github.thebusybiscuit.slimefun4.utils.ChestMenuUtils;
import io.github.thebusybiscuit.slimefun4.utils.SlimefunUtils;

import java.util.*;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
// --- TAMBAHAN IMPORT ---
import java.util.Set;
import java.util.HashSet;
// --------------------
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ChestMenu;
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ClickAction;
import me.mrCookieSlime.Slimefun.Objects.SlimefunItem.abstractItems.AContainer;
import me.mrCookieSlime.Slimefun.Objects.SlimefunItem.abstractItems.MachineRecipe;
import me.mrCookieSlime.Slimefun.api.BlockStorage;
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenu;
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenuPreset;
import me.mrCookieSlime.Slimefun.api.inventory.DirtyChestMenu;
import me.mrCookieSlime.Slimefun.api.item_transport.ItemTransportFlow;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GenericMachine extends AContainer implements NotHopperable, RecipeDisplayItem {

  // Define constant uppercase IDs for display panes
  private static final String DISPLAY_INFO_ID = "SUPREME_DISPLAY_INFO";
  private static final String DISPLAY_WARN_ID = "SUPREME_DISPLAY_WARN";

  // Note: Changed processing and progressTime to non-static as they should be instance-specific per block
  private final Map<Block, MachineRecipe> processing = new HashMap<>();
  private final Map<Block, Integer> progressTime = new HashMap<>();
  // Removed consumedItemsMap and attemptCount as the new logic consumes upfront
  // private final Map<Block, Map<ItemStack, Integer>> consumedItemsMap = new HashMap<>();
  // private final Map<Block, Integer> attemptCount = new HashMap<>();
  public List<AbstractItemRecipe> machineRecipes = new ArrayList<>();
  private Integer timeProcess;
  private String machineIdentifier = "MediumContainerMachine";

  @ParametersAreNonnullByDefault
  public GenericMachine(ItemGroup category, SlimefunItemStack item, RecipeType recipeType,
                        ItemStack[] recipe) {
    super(category, item, recipeType, recipe);

    addItemHandler(onBlockBreak());

    new BlockMenuPreset(getId(), getItemName()) {

      @Override
      public void init() {
        constructMenu(this);
      }

      @Override
      public boolean canOpen(Block b, Player p) {
        return p.hasPermission("slimefun.inventory.bypass") || Slimefun.getProtectionManager()
                .hasPermission(p, b.getLocation(), Interaction.INTERACT_BLOCK);
      }

      @Override
      public int[] getSlotsAccessedByItemTransport(ItemTransportFlow flow) {
        if (flow == ItemTransportFlow.WITHDRAW) {
          return getOutputSlots();
        }
        // Allow insertion only into designated input slots
        return getInputSlots(); // Changed from empty array
      }

      // --- PERBAIKAN LOGIKA PUSHER ---
      @Override
      public int[] getSlotsAccessedByItemTransport(DirtyChestMenu menu, ItemTransportFlow flow,
                                                   ItemStack item) {
        if (flow == ItemTransportFlow.WITHDRAW) {
          return getOutputSlots();
        }

        // 'item' adalah item yang datang dari Pusher (misal: Kayu)
        if (item == null || item.getType() == Material.AIR) {
          return new int[0];
        }

        // 1. Buat daftar slot yang VALID untuk item ini berdasarkan SEMUA resep
        Set<Integer> validSlotsForThisItem = new HashSet<>();
        int[] allInputSlots = getInputSlots(); // Ini adalah slot inventory (misal: 10, 11, 12, 19, 20, 21, 28, 29, 30)

        // Periksa semua resep yang terdaftar di mesin ini
        for (AbstractItemRecipe recipe : machineRecipes) {
          if (recipe == null || recipe.getInput() == null) continue;

          ItemStack[] recipeInputs = recipe.getInput(); // Ini adalah item resep (index 0-8)

          // Pastikan jumlah slot input mesin = jumlah slot input resep
          if (allInputSlots.length != recipeInputs.length) {
            continue;
          }

          for (int i = 0; i < recipeInputs.length; i++) {
            ItemStack recipeItem = recipeInputs[i]; // Item yang DIHARAPKAN di slot resep 'i'

            if (recipeItem != null && SlimefunUtils.isItemSimilar(item, recipeItem, false, false)) {
              // Jika item dari Pusher SAMA TIPE-nya dengan item di resep ini
              // Tandai slot inventory yang sesuai (allInputSlots[i]) sebagai valid
              validSlotsForThisItem.add(allInputSlots[i]);
            }
          }
        }

        // 2. Jika item ini bukan bagian dari resep MANAPUN, kita jalankan logika lama
        // (biarkan masuk ke slot kosong manapun di input)
        if (validSlotsForThisItem.isEmpty()) {
          List<Integer> possibleSlots = new LinkedList<>();
          boolean hasPartialStack = false;
          for (int slot : allInputSlots) {
            ItemStack stack = menu.getItemInSlot(slot);
            if (stack == null || stack.getType() == Material.AIR) {
              possibleSlots.add(slot);
            } else if (SlimefunUtils.isItemSimilar(stack, item, false, true) && stack.getAmount() < stack.getMaxStackSize()) {
              possibleSlots.add(slot);
              hasPartialStack = true;
            }
          }

          if (possibleSlots.isEmpty()) return new int[0];
          return sortAndConvert(possibleSlots, hasPartialStack, menu, item);
        }

        // 3. Jika item ini ADALAH bagian dari resep (misal: Kayu atau Daun):
        // Kita HANYA izinkan masuk ke slot yang sudah kita tandai valid.
        // Kita filter lagi: hanya ambil yang kosong atau bisa di-stack.
        List<Integer> possibleSlots = new LinkedList<>();
        boolean hasPartialStack = false;

        for (int slot : validSlotsForThisItem) {
          ItemStack stack = menu.getItemInSlot(slot);
          if (stack == null || stack.getType() == Material.AIR) {
            possibleSlots.add(slot); // Slot ini valid DAN kosong
          } else if (SlimefunUtils.isItemSimilar(stack, item, false, true) && stack.getAmount() < stack.getMaxStackSize()) {
            possibleSlots.add(slot); // Slot ini valid DAN bisa di-stack
            hasPartialStack = true;
          }
        }

        // 4. Jika tidak ada slot yang bisa diisi (misal: slot kayu sudah penuh), kembalikan array kosong
        if (possibleSlots.isEmpty()) {
          return new int[0];
        }

        // 5. Sortir dan kembalikan slot yang memungkinkan (prioritaskan stack parsial)
        return sortAndConvert(possibleSlots, hasPartialStack, menu, item);
      }

      // Helper method baru untuk sorting (diekstrak dari logika lama)
      private int[] sortAndConvert(List<Integer> possibleSlots, boolean hasPartialStack, DirtyChestMenu menu, ItemStack item) {
        if (hasPartialStack) {
          possibleSlots.sort(Comparator.comparingInt(slot -> {
            ItemStack stack = menu.getItemInSlot(slot);
            // Sortir berdasarkan jumlah, yang paling sedikit duluan untuk mengisi stack parsial
            return (stack != null && SlimefunUtils.isItemSimilar(stack, item, false, true)) ? stack.getAmount() : Integer.MAX_VALUE;
          }));
        }
        // else: semua kosong, urutan tidak masalah

        // Konversi List<Integer> ke int[]
        int[] array = new int[possibleSlots.size()];
        for (int i = 0; i < possibleSlots.size(); i++) {
          array[i] = possibleSlots.get(i);
        }
        return array;
      }
      // --- AKHIR PERBAIKAN ---

    };
  }

  @Nonnull
  @Override
  protected BlockBreakHandler onBlockBreak() {
    return new SimpleBlockBreakHandler() {
      public void onBlockBreak(Block b) {
        BlockMenu inv = BlockStorage.getInventory(b);
        if (inv != null) {
          // No need to revert consumed items with the new logic
          // revertConsumedItem(b, inv);
          inv.dropItems(b.getLocation(), getInputSlots());
          inv.dropItems(b.getLocation(), getOutputSlots());
        }
        removeMapBlock(b);
      }
    };
  }

  // --- Status Update Methods ---
  protected void updateStatusReset(BlockMenu menu) {
    menu.replaceExistingItem(getStatusSlot(), getDisplayOrInfo(null, " "));
  }

  protected void updateStatusInvalidInput(BlockMenu menu) {
    menu.replaceExistingItem(getStatusSlot(),getDisplayOrWarn(null,"&cInput a valid material to start"));
  }

  protected void updateStatusOutputFull(BlockMenu menu) {
    menu.replaceExistingItem(getStatusSlot(), getDisplayOrWarn(null,"&cOutput is full"));
  }

  protected void updateStatusConnectEnergy(BlockMenu menu, ItemStack itemStack) {
    menu.replaceExistingItem(getStatusSlot(), getDisplayOrWarn(itemStack, "&cConnect energy to continue"));
  }

  // Removed updateStatusLoadMaterial as consumption is now upfront

  // --- Setters and Getters ---
  public GenericMachine setMachineRecipes(@Nonnull List<AbstractItemRecipe> machineRecipes) {
    this.machineRecipes = machineRecipes;
    return this;
  }

  public GenericMachine setTimeProcess(int timeProcess) {
    this.timeProcess = timeProcess;
    return this;
  }

  public int getTimeProcess() {
    if(timeProcess == null){
      timeProcess = 15;
    }
    return this.timeProcess;
  }

  // Removed compareSlots as the new transport logic handles sorting differently

  // --- Menu Construction ---
  @Override
  protected void constructMenu(BlockMenuPreset preset) {
    for (int i : getBorderSlots()) {
      preset.addItem(i, new SlimefunItemStack("GENERIC_MACHINE_BORDER_GRAY", Material.GRAY_STAINED_GLASS_PANE, " ").item(),
              ChestMenuUtils.getEmptyClickHandler());
    }

    for (int i : getInputBorderSlots()) {
      preset.addItem(i, new SlimefunItemStack("GENERIC_MACHINE_BORDER_CYAN", Material.CYAN_STAINED_GLASS_PANE, " ").item(),
              ChestMenuUtils.getEmptyClickHandler());
    }

    for (int i : getOutputBorderSlots()) {
      preset.addItem(i, new SlimefunItemStack("GENERIC_MACHINE_BORDER_ORANGE", Material.ORANGE_STAINED_GLASS_PANE, " ").item(),
              ChestMenuUtils.getEmptyClickHandler());
    }

    preset.addItem(getStatusSlot(),
            new SlimefunItemStack("GENERIC_MACHINE_BORDER_BLACK", Material.BLACK_STAINED_GLASS_PANE, " ").item(),
            ChestMenuUtils.getEmptyClickHandler());

    for (int i : getOutputSlots()) {
      preset.addMenuClickHandler(i, new ChestMenu.AdvancedMenuClickHandler() {

        @Override
        public boolean onClick(Player p, int slot, ItemStack cursor, ClickAction action) {
          return false; // Allow taking items out
        }

        @Override
        public boolean onClick(InventoryClickEvent e, Player p, int slot, ItemStack cursor,
                               ClickAction action) {
          // Prevent placing items into output slots
          return cursor == null || cursor.getType() == Material.AIR;
        }
      });
    }
  }

  // --- ProgressBar and Slot Definitions ---
  @Override
  public ItemStack getProgressBar() {
    return new ItemStack(Material.PISTON);
  }

  @Override
  public int[] getInputSlots() {
    return InventoryRecipe.MEDIUM_INPUT;
  }

  @Override
  public int[] getOutputSlots() {
    return InventoryRecipe.MEDIUM_OUTPUT;
  }

  public int getStatusSlot(){
    return InventoryRecipe.MEDIUM_STATUS_SLOT;
  }

  public int[] getBorderSlots(){
    return InventoryRecipe.MEDIUM_BORDER;
  }

  public int[] getInputBorderSlots(){
    return InventoryRecipe.MEDIUM_INPUT_BORDER;
  }

  public int[] getOutputBorderSlots(){
    return InventoryRecipe.MEDIUM_OUTPUT_BORDER;
  }

  @Nonnull
  @Override
  public String getMachineIdentifier() {
    return nonNull(this.machineIdentifier) ? this.machineIdentifier : "MachineIdentifier";
  }

  public GenericMachine setMachineIdentifier(@Nonnull String machineIdentifier) {
    this.machineIdentifier = machineIdentifier;
    return this;
  }

  // --- Core Processing Logic ---
  @Override
  protected void tick(Block b) {
    BlockMenu inv = BlockStorage.getInventory(b);
    if (inv == null) {
      return;
    }

    if (this.isProcessing(b)) {
      doProcessing(b, inv);
    } else {
      nextProcessing(b, inv);
    }
  }

  @Nonnull
  @Override
  public List<ItemStack> getDisplayRecipes() {
    List<ItemStack> displayRecipes = new ArrayList();
    machineRecipes.forEach(recipe -> {
      // Using a generic ID for display purposes
      displayRecipes.add(new SlimefunItemStack("GENERIC_MACHINE_DISPLAY_RECIPE", Material.GRAY_STAINED_GLASS_PANE, " ").item());
      if (recipe != null && recipe.getFirstItemOutput() != null) {
        displayRecipes.add(recipe.getFirstItemOutput());
      } else {
        // Add a placeholder if the recipe output is missing for some reason
        displayRecipes.add(new ItemStack(Material.BARRIER));
      }
    });
    return displayRecipes;
  }


  @Override
  protected MachineRecipe findNextRecipe(BlockMenu inv) {
    for (AbstractItemRecipe recipe : machineRecipes) {
      if (recipe != null && recipe.getInputNotNull() != null && recipe.getOutputNotNull() != null && matchingRecipe(recipe.getInputNotNull(), inv)) {
        return new MachineRecipe(getTimeProcess(), recipe.getInputNotNull(), recipe.getOutputNotNull());
      }
    }
    return null;
  }

  // --- Processing State Management ---
  protected int getProgressTime(Block b) {
    // Return default time if not present, but ensure it's initialized correctly when starting
    return progressTime.getOrDefault(b, getTimeProcess());
  }

  protected MachineRecipe getProcessing(Block b) {
    return processing.get(b);
  }

  // Removed getConsumedItems as it's no longer needed for incremental consumption

  protected boolean isProcessing(Block b) {
    return processing.containsKey(b); // Check if a recipe is currently assigned
  }

  protected boolean notHasSpaceOutput(BlockMenu inv, ItemStack[] result) {
    if (result == null || result.length == 0) return false;

    int[] outputSlots = getOutputSlots();

    // Check each item in the result array individually
    for (ItemStack outputItem : result) {
      if (outputItem == null || outputItem.getType() == Material.AIR) continue; // Skip null or air items

      // Use the fits method from BlockMenu for a single ItemStack
      // If even one item does not fit, return true (output is full)
      if (!inv.fits(outputItem.clone(), outputSlots)) {
        return true; // Not enough space for this item
      }
      // Note: This doesn't simulate placing the item before checking the next.
      // It checks if each item *could* fit based on the current state.
      // This is usually sufficient for most Slimefun machines.
    }

    return false; // All items could potentially fit (individually)
  }


  // --- Processing Step Logic ---

  /**
   * Called when the machine is idle and checks for a new recipe to start.
   * If a valid recipe is found and inputs can be consumed, starts the process.
   */
  private void nextProcessing(Block b, BlockMenu inv) {
    MachineRecipe next = this.findNextRecipe(inv);
    if (next != null) {
      // Attempt to consume items required by the recipe BEFORE starting the process
      if (consumptionRecipe(b, inv, next)) { // Pass the recipe to consumptionRecipe
        // Consumption successful, start the process
        processing.put(b, next);
        progressTime.put(b, next.getTicks()); // Use recipe's ticks
        // No need to manage consumedItemsMap or attemptCount anymore
      } else {
        // Consumption failed (not enough items, even though matchingRecipe passed?)
        // This case should ideally not happen if matchingRecipe is correct,
        // but good to handle. Update status.
        removeMapBlock(b); // Ensure state is clean
        updateStatusInvalidInput(inv); // Indicate lack of input
      }
    } else {
      // No matching recipe found
      removeMapBlock(b); // Clear any potential lingering state
      updateStatusReset(inv); // Set to idle status
    }
  }


  private void removeMapBlock(Block b) {
    progressTime.remove(b);
    processing.remove(b);
    // consumedItemsMap.remove(b); // No longer needed
    // attemptCount.remove(b); // No longer needed
  }

  /**
   * Called every tick when a recipe is actively processing.
   * Handles energy consumption, progress decrement, and output production.
   */
  private void doProcessing(Block b, BlockMenu inv) {
    MachineRecipe currentRecipe = getProcessing(b);
    if (currentRecipe == null) {
      removeMapBlock(b);
      updateStatusReset(inv);
      return;
    }

    var result = currentRecipe.getOutput();
    if (result == null || result.length == 0) {
      removeMapBlock(b);
      updateStatusReset(inv);
      return;
    }

    // Check for energy *before* ticking down progress
    if (getCharge(b.getLocation()) < getEnergyConsumption()) {
      updateStatusConnectEnergy(inv, result.length > 0 ? result[0] : null);
      return; // Stop processing if not enough energy
    }

    // Consume energy for this tick
    removeCharge(b.getLocation(), getEnergyConsumption());

    int ticksRemaining = getProgressTime(b);

    if (ticksRemaining <= 0) { // Should not be <= 0 here if logic is correct, maybe just check == 1? Let's keep <= 0 for safety.
      // This tick completes the process
      endProcessTicks(b, inv, result);
    } else {
      // This tick progresses the process
      doProcessTicks(b, inv, currentRecipe.getTicks(), ticksRemaining, result[0]);
    }
  }


  // Removed startProcessTicks as consumption is now upfront

  // Removed revertConsumedItem as consumption is now upfront

  /**
   * Called when the processing timer reaches zero.
   * Pushes the output items to the output slots if space is available.
   */
  private void endProcessTicks(Block b, BlockMenu inv, ItemStack[] result) {
    if (notHasSpaceOutput(inv, result)) {
      updateStatusOutputFull(inv);
      // Don't reset processing yet, wait for space
      // Keep progress at 0 or 1? Let's keep it as is (<=0) and re-check space next tick.
      // Important: Ensure energy isn't consumed while waiting for output space.
      // The energy check in doProcessing handles this.
      return;
    }

    // Push output items
    for (ItemStack itemStack : result) {
      if (itemStack != null) { // Check if the output item is not null
        inv.pushItem(itemStack.clone(), getOutputSlots());
      }
    }

    // Process finished, reset state
    removeMapBlock(b);
    updateStatusReset(inv);
  }

  /**
   * Called each tick while processing is active (and timer > 0).
   * Decrements the progress timer and updates the progress bar.
   */
  private void doProcessTicks(Block b, BlockMenu inv, int totalTicks, int ticksRemaining, ItemStack displayItem) {
    // Decrement progress time by the machine's speed
    int timeToDecrease = this.getSpeed(); // Assuming getSpeed() returns ticks processed per machine tick
    int newProgress = Math.max(0, ticksRemaining - timeToDecrease);
    progressTime.put(b, newProgress);

    // Update progress bar
    // Ensure displayItem is not null for the progress bar
    ItemStack progressBarItem = displayItem != null ? displayItem : new ItemStack(Material.BARRIER);
    ChestMenuUtils.updateProgressbar(inv, getStatusSlot(), ticksRemaining, totalTicks, progressBarItem);
  }


  /**
   * Attempts to consume the required input items for a given recipe from the inventory.
   * This is called BEFORE processing starts.
   * @param b The machine block
   * @param inv The machine's inventory menu
   * @param recipe The recipe to consume inputs for
   * @return true if all items were successfully consumed, false otherwise.
   */
  private boolean consumptionRecipe(Block b, BlockMenu inv, MachineRecipe recipe) {
    // Method now takes the recipe directly
    if (recipe == null || recipe.getInput() == null) return false;

    Map<ItemStackWrapper, Integer> requiredItems = new HashMap<>();
    for (ItemStack item : recipe.getInput()) {
      if (item != null && item.getAmount() > 0) { // Ensure item is valid and needs consumption
        requiredItems.merge(new ItemStackWrapper(item), item.getAmount(), Integer::sum);
      }
    }

    if (requiredItems.isEmpty()) {
      return true; // No items to consume
    }

    // Map to track consumption plan <Slot Index, Amount to Take>
    Map<Integer, Integer> consumptionPlan = new HashMap<>();
    boolean canConsumeAll = true;

    // Phase 1: Check availability and plan consumption
    for (Map.Entry<ItemStackWrapper, Integer> entry : requiredItems.entrySet()) {
      ItemStackWrapper requiredWrapper = entry.getKey();
      int totalRequired = entry.getValue();
      int foundInInventory = 0;

      // Check only input slots
      for (int slot : this.getInputSlots()) {
        ItemStack itemInSlot = inv.getItemInSlot(slot);
        if (itemInSlot != null && SlimefunUtils.isItemSimilar(itemInSlot, requiredWrapper.getItemStack(), false, false)) {
          // Calculate how much we still need vs how much is available in this slot (minus already planned)
          int alreadyPlannedForSlot = consumptionPlan.getOrDefault(slot, 0);
          int availableInSlot = itemInSlot.getAmount() - alreadyPlannedForSlot;
          int neededForThisItem = totalRequired - foundInInventory;
          int canTakeFromSlot = Math.min(availableInSlot, neededForThisItem);

          if (canTakeFromSlot > 0) {
            consumptionPlan.merge(slot, canTakeFromSlot, Integer::sum);
            foundInInventory += canTakeFromSlot;
          }
        }
        if (foundInInventory >= totalRequired) break; // Found enough for this item type
      }

      if (foundInInventory < totalRequired) {
        canConsumeAll = false; // Cannot find enough of this specific item
        break;
      }
    }

    // Phase 2: Execute consumption if possible
    if (canConsumeAll) {
      for (Map.Entry<Integer, Integer> planEntry : consumptionPlan.entrySet()) {
        inv.consumeItem(planEntry.getKey(), planEntry.getValue());
      }
      // No need to manage persistent consumed map as it's done upfront
      return true;
    } else {
      // Do not consume anything if not all required items are available
      return false;
    }
  }


  /**
   * Checks if the inventory contains enough items to satisfy the recipe requirements.
   * Does NOT consume items.
   * @param recipe The ItemStack array representing the recipe input.
   * @param inv The machine's inventory menu.
   * @return true if enough items are present, false otherwise.
   */
  private boolean matchingRecipe(ItemStack[] recipe, BlockMenu inv) {
    if (recipe == null) return false;

    Map<ItemStackWrapper, Integer> requiredCounts = new HashMap<>();
    for (ItemStack item : recipe) {
      if (item != null && item.getAmount() > 0) { // Ensure valid item and amount
        requiredCounts.merge(new ItemStackWrapper(item), item.getAmount(), Integer::sum);
      }
    }

    if (requiredCounts.isEmpty()) {
      return true; // No input items required
    }


    Map<ItemStackWrapper, Integer> availableCounts = new HashMap<>();
    for (int slot : this.getInputSlots()) { // Only check input slots
      ItemStack itemInSlot = inv.getItemInSlot(slot);
      if (itemInSlot != null) {
        availableCounts.merge(new ItemStackWrapper(itemInSlot), itemInSlot.getAmount(), Integer::sum);
      }
    }

    // Check if available items meet or exceed required items
    for (Map.Entry<ItemStackWrapper, Integer> requiredEntry : requiredCounts.entrySet()) {
      ItemStackWrapper requiredWrapper = requiredEntry.getKey();
      int requiredAmount = requiredEntry.getValue();
      if (availableCounts.getOrDefault(requiredWrapper, 0) < requiredAmount) {
        return false; // Not enough of this item available
      }
    }

    return true; // All required items are available in sufficient quantities
  }


  // Removed isItemPresentInSlots as matchingRecipe covers the need

  // --- Display Item Helpers ---
  private ItemStack getDisplayOrInfo(ItemStack itemStack, String name) {
    ItemStack actualItemStack = itemStack != null ? itemStack.clone() : new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
    String displayName = (name != null && !name.trim().isEmpty()) ? name : " ";
    return new SlimefunItemStack(DISPLAY_INFO_ID, actualItemStack, displayName).item();
  }

  private ItemStack getDisplayOrWarn(ItemStack itemStack, String name) {
    ItemStack actualItemStack = itemStack != null ? itemStack.clone() : new ItemStack(Material.RED_STAINED_GLASS_PANE);
    String displayName = (name != null && !name.trim().isEmpty()) ? name : " ";
    return new SlimefunItemStack(DISPLAY_WARN_ID, actualItemStack, displayName).item();
  }

  // --- ItemStack Wrapper for Map Keys ---
  private static class ItemStackWrapper {
    private final ItemStack itemStack;
    private final int hashCode;

    public ItemStackWrapper(ItemStack itemStack) {
      // Clone and normalize amount for reliable comparison and hashing
      this.itemStack = itemStack.clone();
      this.itemStack.setAmount(1);
      this.hashCode = computeHashCode();
    }

    public ItemStack getItemStack() {
      // Return the normalized (amount=1) clone used for comparison
      return itemStack;
    }

    private int computeHashCode() {
      // Using SlimefunUtils.ItemStackSimilarity check is complex for hashCode.
      // A basic hash based on Material and potentially basic meta is a compromise.
      // Rely primarily on equals for accuracy.
      int result = itemStack.getType().hashCode();
      ItemMeta meta = itemStack.getItemMeta(); // Avoid multiple calls
      if (meta != null) {
        // Include basic meta properties if they exist
        result = 31 * result + (meta.hasDisplayName() ? meta.getDisplayName().hashCode() : 0);
        result = 31 * result + (meta.hasLore() ? meta.getLore().hashCode() : 0);
        // Caution: Adding more complex meta/NBT here can lead to issues.
      }
      return result;
    }


    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      ItemStackWrapper that = (ItemStackWrapper) o;
      // Use Slimefun's similarity check for equality, ignoring amount and durability (false, false)
      return SlimefunUtils.isItemSimilar(this.itemStack, that.itemStack, false, false);
    }

    @Override
    public int hashCode() {
      return hashCode; // Use precomputed hash code
    }
  }
}