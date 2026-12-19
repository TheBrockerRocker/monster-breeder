package net.brocker.monster_breeder.integration.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.brocker.monster_breeder.MonsterBreeder;
import net.brocker.monster_breeder.block.ModBlocks;
import net.brocker.monster_breeder.item.custom.DnaSampleItem;
import net.brocker.monster_breeder.recipe.BioReactionRecipe;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BioReactionRecipeCategory implements IRecipeCategory<BioReactionRecipe> {
	public static final RecipeType<BioReactionRecipe> RECIPE_TYPE = new RecipeType<>(
			Identifier.of(MonsterBreeder.MOD_ID, "bio_reaction"),
			BioReactionRecipe.class
	);

	public static final Identifier TEXTURE = Identifier.of(MonsterBreeder.MOD_ID,
			"textures/gui/bio_reaction_chamber/jei.png");

	private final IDrawable ICON;
	private final IDrawable BACKGROUND;

	public BioReactionRecipeCategory(IGuiHelper guiHelper) {
		ICON = guiHelper.createDrawableItemLike(ModBlocks.BIO_REACTION_CHAMBER);
		BACKGROUND = guiHelper.createDrawable(TEXTURE, 0, 0, getWidth(), getHeight());
	}

	@Override
	public @NotNull RecipeType<BioReactionRecipe> getRecipeType() {
		return RECIPE_TYPE;
	}

	@Override
	public @NotNull Text getTitle() {
		return Text.translatable("monster_breeder.bio_reaction");
	}

	@Override
	public @Nullable IDrawable getIcon() {
		return ICON;
	}

	@Override
	public int getWidth() {
		return 114;
	}

	@Override
	public int getHeight() {
		return 83;
	}

    @Override
    public void draw(BioReactionRecipe recipe, IRecipeSlotsView recipeSlotsView, DrawContext guiGraphics, double mouseX, double mouseY) {
        BACKGROUND.draw(guiGraphics);
    }

    @Override
	public void setRecipe(IRecipeLayoutBuilder builder, BioReactionRecipe recipe, IFocusGroup focuses) {
		builder.addInputSlot(17, 17).addItemStack(DnaSampleItem.createItemStack(recipe.inputItem1()));
		builder.addInputSlot(17, 53).addItemStack(DnaSampleItem.createItemStack(recipe.inputItem2()));
		builder.addOutputSlot(77, 35).addItemStack(DnaSampleItem.createItemStack(recipe.output()));
	}
}
