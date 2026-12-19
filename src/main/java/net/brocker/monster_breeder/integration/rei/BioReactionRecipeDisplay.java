package net.brocker.monster_breeder.integration.rei;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.basic.BasicDisplay;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import net.brocker.monster_breeder.item.custom.DnaSampleItem;
import net.brocker.monster_breeder.recipe.BioReactionRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.util.Identifier;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class BioReactionRecipeDisplay extends BasicDisplay {
    public BioReactionRecipeDisplay(RecipeEntry<BioReactionRecipe> recipeEntry) {
        super(
                List.of(
                        EntryIngredients.of(DnaSampleItem.createItemStack(recipeEntry.value().inputItem1())),
                        EntryIngredients.of(DnaSampleItem.createItemStack(recipeEntry.value().inputItem2()))
                ),
                Collections.singletonList(
                        EntryIngredients.of(DnaSampleItem.createItemStack(recipeEntry.value().output()))
                ),
                Optional.of(recipeEntry.id())
        );
    }

    public BioReactionRecipeDisplay(List<EntryIngredient> inputs, List<EntryIngredient> outputs, Optional<Identifier> location) {
        super(inputs, outputs, location);
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return ReiServerPlugin.BIO_REACTION;
    }
}
