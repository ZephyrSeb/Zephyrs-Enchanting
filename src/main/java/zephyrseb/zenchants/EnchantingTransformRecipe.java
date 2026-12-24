package zephyrseb.zenchants;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

import static java.lang.Math.min;

public class EnchantingTransformRecipe implements EnchantingRecipe {
    public static final MapCodec<EnchantingTransformRecipe> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                            Ingredient.CODEC.optionalFieldOf("base").forGetter(recipe -> recipe.base),
                            Ingredient.CODEC.optionalFieldOf("ingredient").forGetter(recipe -> recipe.addition),
                            Ingredient.CODEC.optionalFieldOf("itemCost").forGetter(recipe -> recipe.itemCost),
                            ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.result)
                    )
                    .apply(instance, EnchantingTransformRecipe::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, EnchantingTransformRecipe> STREAM_CODEC;
    public static final RecipeSerializer<EnchantingTransformRecipe> SERIALIZER;
    final Optional<Ingredient> base;
    final Optional<Ingredient> addition;
    final Optional<Ingredient> itemCost;
    final ItemStackTemplate result;
    @Nullable
    private PlacementInfo ingredientPlacement;

    public EnchantingTransformRecipe(Optional<Ingredient> base, Optional<Ingredient> addition, Optional<Ingredient> itemCost, ItemStackTemplate result) {
        this.base = base;
        this.addition = addition;
        this.itemCost = itemCost;
        this.result = result;
    }

    public boolean matches(EnchantingRecipeInput enchantingRecipeInput, Level world) {
        return this.addition.get().test(enchantingRecipeInput.addition()) && this.itemCost.get().test(enchantingRecipeInput.itemCost());
    }

    public @NonNull PlacementInfo placementInfo() {
        if (this.ingredientPlacement == null) {
            this.ingredientPlacement = PlacementInfo.createFromOptionals(List.of(this.base, this.addition, this.itemCost));
        }

        return this.ingredientPlacement;
    }

    @Override
    public @NonNull RecipeBookCategory recipeBookCategory() {
        return registry.ENCHANT;
    }

    //Determines the output of the enchanting table
    public @NonNull ItemStack assemble(EnchantingRecipeInput enchantingRecipeInput) {
        ItemStack itemStack = enchantingRecipeInput.base().transmuteCopy(enchantingRecipeInput.getItem(0).getItem(), enchantingRecipeInput.getItem(0).getCount());
        //If the second slot contains a book
        if (enchantingRecipeInput.getItem(1).has(DataComponents.STORED_ENCHANTMENTS) && !isBook(itemStack)) {
            ItemEnchantments itemEnchantmentsComponent = enchantingRecipeInput.getItem(1).getComponents().get(DataComponents.STORED_ENCHANTMENTS);
            if (itemEnchantmentsComponent != null) {
                for (Object2IntMap.Entry<Holder<Enchantment>> entry : itemEnchantmentsComponent.entrySet()) {
                    Holder<Enchantment> registryEntry = entry.getKey();
                    Enchantment enchantment = registryEntry.value();
                    int level = enchantment.getMaxLevel();
                    boolean bl = true;
                    if (enchantingRecipeInput.getItem(0).getComponents().get(DataComponents.STORED_ENCHANTMENTS) != null) {
                        for (Object2IntMap.Entry<Holder<Enchantment>> entry2 : enchantingRecipeInput.getItem(0).getComponents().get(DataComponents.STORED_ENCHANTMENTS).entrySet()) {
                            if (enchantment.exclusiveSet().contains(entry2.getKey()) && entry2.getKey().value() != enchantment) {
                                bl = false;
                            }
                            if (entry2.getKey().value().exclusiveSet().contains(registryEntry) && entry2.getKey().value() != enchantment) {
                                bl = false;
                            }
                        }
                    }
                    if (enchantment.getSupportedItems().contains(BuiltInRegistries.ITEM.wrapAsHolder(enchantingRecipeInput.getItem(0).getItem())) && bl) {
                        int i = itemEnchantmentsComponent.getLevel(registryEntry);
                        int j = 0;
                        if (enchantingRecipeInput.getItem(0).getComponents().get(DataComponents.STORED_ENCHANTMENTS) != null) {
                            j = enchantingRecipeInput.getItem(0).getComponents().get(DataComponents.STORED_ENCHANTMENTS).getLevel(registryEntry);
                        }
                        if (j < level) {
                            itemStack.enchant(registryEntry, min(i + j, level));
                        }
                    }
                }
            }
        //If the first slot contains a book, but the second doesn't
        } else if (isBook(itemStack) && !enchantingRecipeInput.getItem(1).has(DataComponents.STORED_ENCHANTMENTS)) {
            if (itemStack.getItem() == Items.BOOK) itemStack = Items.ENCHANTED_BOOK.getDefaultInstance();
            ItemEnchantments itemEnchantmentsComponent = EnchantmentHelper.getEnchantmentsForCrafting(this.result.create());
            for (Object2IntMap.Entry<Holder<Enchantment>> entry : itemEnchantmentsComponent.entrySet()) {
                Holder<Enchantment> registryEntry = entry.getKey();
                Enchantment enchantment = registryEntry.value();
                int level = enchantment.getMaxLevel();
                boolean bl = true;
                if (enchantingRecipeInput.getItem(0).getComponents().get(DataComponents.STORED_ENCHANTMENTS) != null) {
                    for (Object2IntMap.Entry<Holder<Enchantment>> entry2 : enchantingRecipeInput.getItem(0).getComponents().get(DataComponents.STORED_ENCHANTMENTS).entrySet()) {
                        if (enchantment.exclusiveSet().contains(entry2.getKey()) && entry2.getKey().value() != enchantment) {
                            bl = false;
                        }
                        if (entry2.getKey().value().exclusiveSet().contains(registryEntry) && entry2.getKey().value() != enchantment) {
                            bl = false;
                        }
                    }
                }
                if (bl) {
                    int i = this.result.create().getEnchantments().getLevel(registryEntry);
                    int j = 0;
                    if (enchantingRecipeInput.getItem(0).getComponents().get(DataComponents.STORED_ENCHANTMENTS) != null) {
                        j = enchantingRecipeInput.getItem(0).getComponents().get(DataComponents.STORED_ENCHANTMENTS).getLevel(registryEntry);
                    }
                    if (j < level) {
                        itemStack.enchant(registryEntry, min(i + j, level));
                    }
                }
            }
        //Non-book related recipes
        } else {
            ItemEnchantments itemEnchantmentsComponent = EnchantmentHelper.getEnchantmentsForCrafting(this.result.create());
            for (Object2IntMap.Entry<Holder<Enchantment>> entry : itemEnchantmentsComponent.entrySet()) {
                Holder<Enchantment> registryEntry = entry.getKey();
                Enchantment enchantment = registryEntry.value();
                int level = enchantment.getMaxLevel();
                boolean bl = true;
                for (Object2IntMap.Entry<Holder<Enchantment>> entry2 : enchantingRecipeInput.getItem(0).getEnchantments().entrySet()) {
                    if (enchantment.exclusiveSet().contains(entry2.getKey()) && entry2.getKey().value() != enchantment) {
                        bl = false;
                    }
                    if (entry2.getKey().value().exclusiveSet().contains(registryEntry) && entry2.getKey().value() != enchantment) {
                        bl = false;
                    }
                }
                if (enchantment.getSupportedItems().contains(BuiltInRegistries.ITEM.wrapAsHolder(enchantingRecipeInput.getItem(0).getItem())) && bl) {
                    int i = this.result.create().getEnchantments().getLevel(registryEntry);
                    int j = enchantingRecipeInput.getItem(0).getEnchantments().getLevel(registryEntry);
                    if (j < level) {
                        itemStack.enchant(registryEntry, min(i + j, level));
                    }
                }
            }
        }
        return itemStack;
    }

    //Calculates the initial cost of the operation, based on how many levels of the enchantment are on the item
    public int craftCost (EnchantingRecipeInput enchantingRecipeInput) {
        int out = 0;
        ItemStack itemStack = enchantingRecipeInput.base().transmuteCopy(enchantingRecipeInput.getItem(0).getItem(), enchantingRecipeInput.getItem(0).getCount());
        if (enchantingRecipeInput.getItem(1).has(DataComponents.STORED_ENCHANTMENTS) && itemStack.getItem() != Items.BOOK) {
            ItemEnchantments itemEnchantmentsComponent = enchantingRecipeInput.getItem(1).getComponents().get(DataComponents.STORED_ENCHANTMENTS);
            if (itemEnchantmentsComponent != null) {
                for (Object2IntMap.Entry<Holder<Enchantment>> entry : itemEnchantmentsComponent.entrySet()) {
                    Holder<Enchantment> registryEntry = entry.getKey();
                    Enchantment enchantment = registryEntry.value();
                    int level = enchantment.getMaxLevel();
                    boolean bl = true;
                    for (Object2IntMap.Entry<Holder<Enchantment>> entry2 : enchantingRecipeInput.getItem(0).getEnchantments().entrySet()) {
                        if (enchantment.exclusiveSet().contains(entry2.getKey()) && entry2.getKey().value() != enchantment) {
                            bl = false;
                        }
                    }
                    if (enchantment.getSupportedItems().contains(BuiltInRegistries.ITEM.wrapAsHolder(enchantingRecipeInput.getItem(0).getItem())) && bl) {
                        int i = itemEnchantmentsComponent.getLevel(registryEntry);
                        int j = enchantingRecipeInput.getItem(0).getEnchantments().getLevel(registryEntry);
                        if (j < level) {
                            out += min(i + j, level);
                        }
                    }
                }
            }
        } else if (itemStack.getItem() == Items.BOOK && !enchantingRecipeInput.getItem(1).has(DataComponents.STORED_ENCHANTMENTS)) {
            ItemEnchantments itemEnchantmentsComponent = EnchantmentHelper.getEnchantmentsForCrafting(this.result.create());
            for (Object2IntMap.Entry<Holder<Enchantment>> entry : itemEnchantmentsComponent.entrySet()) {
                Holder<Enchantment> registryEntry = entry.getKey();
                Enchantment enchantment = registryEntry.value();
                int level = enchantment.getMaxLevel();
                boolean bl = true;
                for (Object2IntMap.Entry<Holder<Enchantment>> entry2 : enchantingRecipeInput.getItem(0).getEnchantments().entrySet()) {
                    if (enchantment.exclusiveSet().contains(entry2.getKey()) && entry2.getKey().value() != enchantment) {
                        bl = false;
                    }
                }
                if (bl) {
                    int i = this.result.create().getEnchantments().getLevel(registryEntry);
                    int j = 0;
                    if (j < level) {
                        out += min(i + j, level);
                    }
                }
            }
        } else {
            ItemEnchantments itemEnchantmentsComponent = EnchantmentHelper.getEnchantmentsForCrafting(this.result.create());
            for (Object2IntMap.Entry<Holder<Enchantment>> entry : itemEnchantmentsComponent.entrySet()) {
                Holder<Enchantment> registryEntry = entry.getKey();
                Enchantment enchantment = registryEntry.value();
                int level = enchantment.getMaxLevel();
                boolean bl = true;
                for (Object2IntMap.Entry<Holder<Enchantment>> entry2 : enchantingRecipeInput.getItem(0).getEnchantments().entrySet()) {
                    if (enchantment.exclusiveSet().contains(entry2.getKey()) && entry2.getKey().value() != enchantment) {
                        bl = false;
                    }
                }
                if (enchantment.getSupportedItems().contains(BuiltInRegistries.ITEM.wrapAsHolder(enchantingRecipeInput.getItem(0).getItem())) && bl) {
                    int i = this.result.create().getEnchantments().getLevel(registryEntry);
                    int j = enchantingRecipeInput.getItem(0).getEnchantments().getLevel(registryEntry);
                    if (j < level) {
                        out += min(i + j, level);
                    }
                }
            }
        }
        return out;
    }

    public @NonNull RecipeSerializer<EnchantingTransformRecipe> getSerializer() {
        return SERIALIZER;
    }

    private boolean isBook(ItemStack itemStack) {
        return itemStack.getItem() == Items.BOOK || itemStack.getItem() == Items.ENCHANTED_BOOK;
    }

    public Optional<Ingredient> base() {
        return this.base;
    }

    public Optional<Ingredient> addition() {
        return this.addition;
    }

    public Optional<Ingredient> itemCost() {
        return this.itemCost;
    }

    public ItemStackTemplate result() {
        return this.result;
    }

    static {
        STREAM_CODEC = StreamCodec.composite(
                Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC, EnchantingTransformRecipe::base,
                Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC, EnchantingTransformRecipe::addition,
                Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC, EnchantingTransformRecipe::itemCost,
                ItemStackTemplate.STREAM_CODEC, EnchantingTransformRecipe::result,
                EnchantingTransformRecipe::new);
        SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);
    }
}
