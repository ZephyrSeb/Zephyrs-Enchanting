package zephyrseb.zenchants;

import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.ItemCombinerMenu;
import net.minecraft.world.inventory.ItemCombinerMenuSlotDefinition;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.OptionalInt;

public class ZenchantingScreenHandler extends ItemCombinerMenu {
    public static final int SLOT_0_X = 8 + 24;
    public static final int SLOT_1_X = 26 + 24;
    public static final int SLOT_2_X = 44 + 24;
    private static final int OUTPUT_X = 98 + 24;
    public static final int SLOT_Y = 48;
    private final Level world;
    @Nullable
    private RecipeHolder<EnchantingRecipe> currentRecipe;
    public int errorCode = 0;
    private final DataSlot levelCost;

    public ZenchantingScreenHandler(int syncId, Inventory playerInventory) {
        this(syncId, playerInventory, ContainerLevelAccess.NULL);
    }

    public ZenchantingScreenHandler(int syncId, Inventory playerInventory, ContainerLevelAccess context) {
        super(registry.ENCHANTING_SCREEN_HANDLER, syncId, playerInventory, context, createForgingSlotsManager());
        this.world = playerInventory.player.level();
        this.levelCost = DataSlot.standalone();
        this.addDataSlot(this.levelCost);
    }

    //Creates slots, using tag lists to determine what can go into the slots
    protected static ItemCombinerMenuSlotDefinition createForgingSlotsManager() {
        ItemCombinerMenuSlotDefinition.Builder var10000 = ItemCombinerMenuSlotDefinition.create();
        var10000 = var10000.withSlot(0, SLOT_0_X, SLOT_Y, x -> x.is(registry.ZENCHANTING_ENCHANTABLE));
        var10000 = var10000.withSlot(1, SLOT_1_X, SLOT_Y, x -> x.is(registry.ZENCHANTING_INGREDIENTS));
        return var10000.withSlot(2, SLOT_2_X, SLOT_Y, x -> x.is(registry.ZENCHANTING_CONDUITS)).withResultSlot(3, OUTPUT_X, SLOT_Y).build();
    }

    @Override
    protected boolean isValidBlock(BlockState state) {
        return state.is(registry.ENCHANTING_TABLE);
    }

    @Override
    protected boolean mayPickup(Player player, boolean present) {
        return this.currentRecipe != null && this.currentRecipe.value().matches(this.createRecipeInput(), this.world);
    }

    //Runs when the player takes to proposed output, consuming resources and levels
    @Override
    protected void onTake(Player player, ItemStack stack) {
        stack.onCraftedBy(player, stack.getCount());
        this.decrementStack(0);
        this.decrementStack(1);
        this.decrementStack(2);
        this.access.execute((world, pos) -> {
                    if (!player.hasInfiniteMaterials()) {
                        player.onEnchantmentPerformed(stack, getLevelCost());
                    }
                    player.awardStat(Stats.ENCHANT_ITEM);
                    if (player instanceof ServerPlayer serverPlayer) {
                        CriteriaTriggers.ENCHANTED_ITEM.trigger(serverPlayer, stack, getLevelCost());
                    }
                });
        world.playSound(null, player.blockPosition(), SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.1F + 0.9F);
    }

    private EnchantingRecipeInput createRecipeInput() {
        return new EnchantingRecipeInput(this.inputSlots.getItem(0), this.inputSlots.getItem(1), this.inputSlots.getItem(2));
    }

    private void decrementStack(int slot) {
        ItemStack itemStack = this.inputSlots.getItem(slot);
        if (!itemStack.isEmpty()) {
            itemStack.shrink(1);
            this.inputSlots.setItem(slot, itemStack);
        }
    }

    //Updates the output slot to show the result of crafting
    @Override
    public void createResult() {
        EnchantingRecipeInput zenchantingRecipeInput = this.createRecipeInput();
        Optional<RecipeHolder<EnchantingRecipe>> list;
        if (this.world instanceof ServerLevel serverWorld) {
             list = serverWorld.recipeAccess().getRecipeFor(registry.ENCHANTING, zenchantingRecipeInput, this.world);
        }
        else {
            list = Optional.empty();
        }

        int level = this.player.experienceLevel;
        if (list.isEmpty()) {
            this.resultSlots.setItem(0, ItemStack.EMPTY);
            this.errorCode = 1;
        } else if (this.inputSlots.getItem(0).getItem() == Items.BOOK && this.inputSlots.getItem(1).getItem() == Items.ENCHANTED_BOOK) {
            this.resultSlots.setItem(0, ItemStack.EMPTY);
            this.errorCode = 1;
        } else {
            //Sets the output itemstack to show the result of enchanting
            boolean bl = true;
            ItemStack stack1 = this.inputSlots.getItem(0);
            RecipeHolder<EnchantingRecipe> recipeEntry = list.get();
            ItemEnchantments storedEnchantmentsComponent = stack1.getComponents().get(DataComponents.STORED_ENCHANTMENTS);
            ItemEnchantments resultEnchantmentsComponent = recipeEntry.value().assemble(zenchantingRecipeInput).getComponents().get(DataComponents.STORED_ENCHANTMENTS);
            if (stack1.getEnchantments() == recipeEntry.value().assemble(zenchantingRecipeInput).getEnchantments() && storedEnchantmentsComponent == resultEnchantmentsComponent) {
                bl = false;
                this.errorCode = 2;
            }
            if ((getLevelCost() > level && !this.player.hasInfiniteMaterials())) {
                bl = false;
                this.errorCode = 3;
            }
            if (bl) {
                ItemStack itemStack = recipeEntry.value().assemble(zenchantingRecipeInput);
                if (itemStack.isItemEnabled(this.world.enabledFeatures())) {
                    this.currentRecipe = recipeEntry;
                    this.resultSlots.setRecipeUsed(recipeEntry);
                    this.resultSlots.setItem(0, itemStack);
                }
            } else {
                this.resultSlots.setItem(0, ItemStack.EMPTY);
            }

            //Determines the experience cost of the enchantment
            if (this.resultSlots.getItem(0) != ItemStack.EMPTY) {
                this.access.execute((world, pos) -> {
                    if (recipeEntry.value().craftCost(zenchantingRecipeInput) > 0) {
                        setLevelCost(recipeEntry.value().craftCost(zenchantingRecipeInput));
                    }
                    int ix = 0;
                    //Apply bookshelf discount
                    for (BlockPos blockPos : ZenchantingTableBlock.POWER_PROVIDER_OFFSETS) {
                        if (ZenchantingTableBlock.canAccessPowerProvider(world, pos, blockPos)) {
                            ix++;
                        }
                    }
                    ix = Math.min(ix, 15);
                    setLevelCost((int) Math.ceil(getLevelCost() * ((61d - (3 * ix)) / 64d)));

                    this.broadcastChanges();
                });
            }
        }
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return slot.container != this.resultSlots && super.canTakeItemForPickAll(stack, slot);
    }

    @Override
    public boolean canMoveIntoInputSlots(ItemStack stack) {
        return this.getQuickMoveSlot(stack).isPresent();
    }

    private OptionalInt getQuickMoveSlot(ItemStack stack) {
        if (stack.is(registry.ZENCHANTING_ENCHANTABLE)) return OptionalInt.of(0);
        else if (stack.is(registry.ZENCHANTING_INGREDIENTS)) return OptionalInt.of(1);
        else if (stack.is(registry.ZENCHANTING_CONDUITS)) return OptionalInt.of(2);
        else return OptionalInt.of(0);
    }

    public int getErrorCode() {
        return errorCode;
    }

    public int getLevelCost() {
        return this.levelCost.get();
    }

    public void setLevelCost(int i) {
        this.levelCost.set(i);
    }

    public Player getPlayer() {
        return this.player;
    }
}