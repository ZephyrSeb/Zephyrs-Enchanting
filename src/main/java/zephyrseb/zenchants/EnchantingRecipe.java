package zephyrseb.zenchants;

import java.util.Optional;

import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

public interface EnchantingRecipe extends Recipe<EnchantingRecipeInput> {

    @Override
    default RecipeType<EnchantingRecipe> getType() {
        return registry.ENCHANTING;
    }

    @Override
    default boolean isSpecial() {
        return true;
    }

    @Override
    default String group() {
        return "";
    }

    @Override
    default boolean showNotification() {
        return false;
    }

    default int craftCost(EnchantingRecipeInput enchantingRecipeInput) {
        return 0;
    }

    default boolean matches(EnchantingRecipeInput enchantingRecipeInput, Level world) {
        return Ingredient.testOptionalIngredient(this.base(), enchantingRecipeInput.base()) && Ingredient.testOptionalIngredient(this.addition(), enchantingRecipeInput.addition()) && Ingredient.testOptionalIngredient(this.itemCost(), enchantingRecipeInput.itemCost());
    }

    Optional<Ingredient> base();

    Optional<Ingredient> addition();

    Optional<Ingredient> itemCost();

    RecipeSerializer<? extends EnchantingRecipe> getSerializer();
}
