package net.brocker.monster_breeder.integration.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.registration.*;
import net.brocker.monster_breeder.MonsterBreeder;
import net.brocker.monster_breeder.api.Dna;
import net.brocker.monster_breeder.api.util.DnaUtil;
import net.brocker.monster_breeder.block.ModBlocks;
import net.brocker.monster_breeder.dna.ModDna;
import net.brocker.monster_breeder.item.ModItems;
import net.brocker.monster_breeder.item.custom.SyringeArrowItem;
import net.brocker.monster_breeder.item.custom.SyringeItem;
import net.brocker.monster_breeder.recipe.BioReactionRecipe;
import net.brocker.monster_breeder.recipe.GrowthRecipe;
import net.brocker.monster_breeder.recipe.ModRecipes;
import net.brocker.monster_breeder.screen.ModScreenHandlers;
import net.brocker.monster_breeder.screen.custom.BioReactorChamberScreen;
import net.brocker.monster_breeder.screen.custom.BioReactorChamberScreenHandler;
import net.brocker.monster_breeder.screen.custom.GrowthChamberScreen;
import net.brocker.monster_breeder.screen.custom.GrowthChamberScreenHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public class JeiPlugin implements IModPlugin {
	@Override
	public @NotNull Identifier getPluginUid() {
		return Identifier.of(MonsterBreeder.MOD_ID, "jei_integration");
	}

	@Override
	public void registerCategories(IRecipeCategoryRegistration registration) {
		registration.addRecipeCategories(new BioReactionRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
		registration.addRecipeCategories(new GrowthRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
	}

	@Override
	public void registerRecipes(IRecipeRegistration registration) {
        ClientWorld world = Objects.requireNonNull(MinecraftClient.getInstance().world);
        RecipeManager manager = world.getRecipeManager();

		registration.addIngredientInfo(ModBlocks.DNA_ALTAR, Text.translatable("block.monster_breeder.dna_altar.description"));
		registration.addIngredientInfo(ModBlocks.CENTRIFUGE, Text.translatable("block.monster_breeder.centrifuge.description"));
		registration.addIngredientInfo(ModBlocks.BIO_REACTION_CHAMBER, Text.translatable("block.monster_breeder.bio_reaction_chamber.description"));
		registration.addIngredientInfo(ModBlocks.GROWTH_CHAMBER, Text.translatable("block.monster_breeder.growth_chamber.description"));

		registration.addIngredientInfo(ModItems.DNA_EXTRACTOR, Text.translatable("monster_breeder.click_to_extract_dna"));
		registration.addIngredientInfo(ModItems.SYRINGE, Text.translatable("monster_breeder.click_to_extract"));
		registration.addIngredientInfo(ModItems.SYRINGE_ARROW, Text.translatable("monster_breeder.shoot_to_extract"));

		List<BioReactionRecipe> bioReactionRecipes = manager
				.listAllOfType(ModRecipes.BIO_REACTION_TYPE)
				.stream()
				.map(RecipeEntry::value)
				.toList();
		List<GrowthRecipe> growthRecipes = manager
				.listAllOfType(ModRecipes.GROWTH_TYPE)
				.stream()
				.map(RecipeEntry::value)
				.toList();

		registration.addRecipes(BioReactionRecipeCategory.RECIPE_TYPE, bioReactionRecipes);
		registration.addRecipes(GrowthRecipeCategory.RECIPE_TYPE, growthRecipes);
	}

	@Override
	public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
		registration.addRecipeCatalyst(ModBlocks.BIO_REACTION_CHAMBER, BioReactionRecipeCategory.RECIPE_TYPE);
		registration.addRecipeCatalyst(ModBlocks.GROWTH_CHAMBER, GrowthRecipeCategory.RECIPE_TYPE);
	}

    @Override
    public void registerRecipeTransferHandlers(IRecipeTransferRegistration registration) {
        registration.addRecipeTransferHandler(
                BioReactorChamberScreenHandler.class,
                ModScreenHandlers.BIO_REACTOR_CHAMBER_SCREEN_HANDLER,
                BioReactionRecipeCategory.RECIPE_TYPE,
                0,
                2,
                3,
                36
        );
        registration.addRecipeTransferHandler(
                GrowthChamberScreenHandler.class,
                ModScreenHandlers.GROWTH_CHAMBER_SCREEN_HANDLER,
                GrowthRecipeCategory.RECIPE_TYPE,
                0,
                1,
                2,
                36
        );
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(
                BioReactorChamberScreen.class,
                80, 35, 22, 16,
                BioReactionRecipeCategory.RECIPE_TYPE
        );
        registration.addRecipeClickArea(
                GrowthChamberScreen.class,
                77, 35, 22, 16,
                GrowthRecipeCategory.RECIPE_TYPE
        );
    }

    @Override
	public void registerExtraIngredients(IExtraIngredientRegistration registration) {
		Collection<ItemStack> usedSyringes = new HashSet<>();
		Collection<ItemStack> usedSyringeArrows = new HashSet<>();
		DnaUtil.getRegistry()
				.getKeys()
				.stream()
				.map(RegistryKey::getValue)
				.filter(identifier -> !identifier.equals(ModDna.UNKNOWN))
				.map(identifier -> DnaUtil.getRegistry().get(identifier))
				.filter(Objects::nonNull)
				.map(Dna::getSourceMobs)
				.forEach(sources -> sources
						.stream()
						.map(mob -> DnaUtil.getEntityRegistry().getId(mob))
						.forEach(identifier -> {
							usedSyringes.add(SyringeItem.createItemStack(identifier, 100));
							usedSyringeArrows.add(SyringeArrowItem.createItemStack(identifier, 100));
						})
				);
		registration.addExtraItemStacks(usedSyringes);
		registration.addExtraItemStacks(usedSyringeArrows);
	}

	@Override
	public void registerItemSubtypes(ISubtypeRegistration registration) {
		registration.registerSubtypeInterpreter(ModItems.USED_SYRINGE, new BloodTypeSubtypeInterpreter());
		registration.registerSubtypeInterpreter(ModItems.USED_SYRINGE_ARROW, new BloodTypeSubtypeInterpreter());
		registration.registerSubtypeInterpreter(ModItems.DNA_SAMPLE, new DnaSubtypeInterpreter());
	}

	private static class BloodTypeSubtypeInterpreter implements ISubtypeInterpreter<ItemStack> {
		@Override
		public @Nullable Object getSubtypeData(ItemStack ingredient, UidContext context) {
			return getLegacyStringSubtypeInfo(ingredient, context);
		}

		@Override
		public @NotNull String getLegacyStringSubtypeInfo(ItemStack ingredient, UidContext context) {
			return DnaUtil.getBloodTypeIdentifier(ingredient).toString();
		}
	}

	private static class DnaSubtypeInterpreter implements ISubtypeInterpreter<ItemStack> {
		@Override
		public @Nullable Object getSubtypeData(ItemStack ingredient, UidContext context) {
			return getLegacyStringSubtypeInfo(ingredient, context);
		}

		@Override
		public @NotNull String getLegacyStringSubtypeInfo(ItemStack ingredient, UidContext context) {
			return DnaUtil.getDnaIdentifier(ingredient).toString();
		}
	}
}
