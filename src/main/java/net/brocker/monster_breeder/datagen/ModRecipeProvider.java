package net.brocker.monster_breeder.datagen;

import net.brocker.monster_breeder.MonsterBreeder;
import net.brocker.monster_breeder.api.datagen.BioReactionRecipeJsonBuilder;
import net.brocker.monster_breeder.api.datagen.GrowthRecipeJsonBuilder;
import net.brocker.monster_breeder.block.ModBlocks;
import net.brocker.monster_breeder.dna.ModDna;
import net.brocker.monster_breeder.dna.VanillaDna;
import net.brocker.monster_breeder.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

class ModRecipeProvider extends FabricRecipeProvider {
	ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	public void generate(RecipeExporter exporter) {
		ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModItems.MINI_TNT)
				.pattern("#X")
				.pattern("X#")
				.input('#', Ingredient.ofItems(Items.SAND, Items.RED_SAND))
				.input('X', Items.GUNPOWDER)
				.criterion(hasItem(Items.GUNPOWDER), conditionsFromItem(Items.GUNPOWDER))
				.offerTo(exporter, MonsterBreeder.id("mini_tnt"));

		ShapedRecipeJsonBuilder.create(RecipeCategory.REDSTONE, ModItems.MINI_TNT)
				.pattern("X#")
				.pattern("#X")
				.input('#', Ingredient.ofItems(Items.SAND, Items.RED_SAND))
				.input('X', Items.GUNPOWDER)
				.criterion(hasItem(Items.GUNPOWDER), conditionsFromItem(Items.GUNPOWDER))
				.offerTo(exporter, MonsterBreeder.id("mini_tnt_2"));

		ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DNA_ALTAR)
				.pattern("BGB")
				.pattern("GEG")
				.pattern("SSS")
				.input('G', Items.GOLD_BLOCK)
				.input('B', Items.BOOK)
				.input('S', Items.CRACKED_STONE_BRICKS)
				.input('E', Items.ENCHANTING_TABLE)
				.criterion(hasItem(Items.ENCHANTING_TABLE), conditionsFromItem(Items.ENCHANTING_TABLE))
				.offerTo(exporter, MonsterBreeder.id("dna_altar"));

		ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.CENTRIFUGE)
				.pattern(" B ")
				.pattern("BiB")
				.pattern("III")
				.input('I', Items.IRON_BLOCK)
				.input('i', Items.IRON_INGOT)
				.input('B', Items.GLASS_BOTTLE)
				.criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
				.offerTo(exporter, MonsterBreeder.id("centrifuge"));

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.BIO_REACTION_CHAMBER)
                .pattern("QQQ")
                .pattern("TDT")
                .pattern("III")
                .input('I', Items.IRON_BLOCK)
                .input('Q', Items.SMOOTH_QUARTZ)
                .input('T', Items.TINTED_GLASS)
                .input('D', Items.DIAMOND)
                .criterion(hasItem(Items.DIAMOND), conditionsFromItem(Items.DIAMOND))
                .offerTo(exporter, MonsterBreeder.id("bio_reaction_chamber"));

		ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.GROWTH_CHAMBER)
				.pattern("IBI")
				.pattern("BEB")
				.pattern("IBI")
				.input('I', Items.IRON_BLOCK)
				.input('B', Items.IRON_BARS)
				.input('E', Items.EMERALD_BLOCK)
				.criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
				.offerTo(exporter, MonsterBreeder.id("growth_chamber"));

		ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.SYRINGE)
				.pattern("  I")
				.pattern(" G ")
				.pattern("N  ")
				.input('I', Items.IRON_INGOT)
				.input('G', Items.GLASS)
				.input('N', Items.IRON_NUGGET)
				.criterion(hasItem(Items.GLASS), conditionsFromItem(Items.GLASS))
				.offerTo(exporter, MonsterBreeder.id("syringe"));

		ShapelessRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.SYRINGE_ARROW)
				.input(Items.ARROW)
				.input(ModItems.SYRINGE)
				.criterion(hasItem(Items.ARROW), conditionsFromItem(Items.ARROW))
				.offerTo(exporter, MonsterBreeder.id("syringe_arrow"));

		ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.DNA_EXTRACTOR)
				.pattern("GAG")
				.pattern("DSD")
				.pattern("GAG")
				.input('S', ModItems.SYRINGE)
				.input('G', Items.GOLD_INGOT)
				.input('D', Items.DIAMOND_BLOCK)
				.input('A', Items.AMETHYST_SHARD)
				.criterion(hasItem(ModItems.SYRINGE), conditionsFromItem(ModItems.SYRINGE))
				.offerTo(exporter, MonsterBreeder.id("dna_extractor"));

		BioReactionRecipeJsonBuilder.create(VanillaDna.MULE, VanillaDna.HORSE, VanillaDna.DONKEY)
				.criterion(hasItem(ModBlocks.BIO_REACTION_CHAMBER), conditionsFromItem(ModBlocks.BIO_REACTION_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("mule_dna"));

		BioReactionRecipeJsonBuilder.create(VanillaDna.SKELETON_HORSE, VanillaDna.HORSE, VanillaDna.SKELETON)
				.criterion(hasItem(ModBlocks.BIO_REACTION_CHAMBER), conditionsFromItem(ModBlocks.BIO_REACTION_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("skeleton_horse_dna"));

		BioReactionRecipeJsonBuilder.create(VanillaDna.ZOMBIE_HORSE, VanillaDna.HORSE, VanillaDna.ZOMBIE)
				.criterion(hasItem(ModBlocks.BIO_REACTION_CHAMBER), conditionsFromItem(ModBlocks.BIO_REACTION_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("zombie_horse_dna"));

		BioReactionRecipeJsonBuilder.create(VanillaDna.ZOGLIN, VanillaDna.HOGLIN, VanillaDna.ZOMBIE)
				.criterion(hasItem(ModBlocks.BIO_REACTION_CHAMBER), conditionsFromItem(ModBlocks.BIO_REACTION_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("zoglin_dna"));

		BioReactionRecipeJsonBuilder.create(VanillaDna.ZOMBIE_VILLAGER, VanillaDna.VILLAGER, VanillaDna.ZOMBIE)
				.criterion(hasItem(ModBlocks.BIO_REACTION_CHAMBER), conditionsFromItem(ModBlocks.BIO_REACTION_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("zombie_villager_dna"));

		BioReactionRecipeJsonBuilder.create(VanillaDna.ZOMBIFIED_PIGLIN, VanillaDna.PIGLIN, VanillaDna.ZOMBIE)
				.criterion(hasItem(ModBlocks.BIO_REACTION_CHAMBER), conditionsFromItem(ModBlocks.BIO_REACTION_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("zombified_piglin_dna"));

		BioReactionRecipeJsonBuilder.create(VanillaDna.SHULKER, VanillaDna.PHANTOM, VanillaDna.ENDERMAN)
				.criterion(hasItem(ModBlocks.BIO_REACTION_CHAMBER), conditionsFromItem(ModBlocks.BIO_REACTION_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("shulker_dna"));

		BioReactionRecipeJsonBuilder.create(ModDna.ENDER_CREEPER, VanillaDna.CREEPER, VanillaDna.ENDERMAN)
				.criterion(hasItem(ModBlocks.BIO_REACTION_CHAMBER), conditionsFromItem(ModBlocks.BIO_REACTION_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("ender_creeper_dna"));

		BioReactionRecipeJsonBuilder.create(ModDna.ZOMBIE_CREEPER, VanillaDna.CREEPER, VanillaDna.ZOMBIE)
				.criterion(hasItem(ModBlocks.BIO_REACTION_CHAMBER), conditionsFromItem(ModBlocks.BIO_REACTION_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("zombie_creeper_dna"));

		GrowthRecipeJsonBuilder.create(VanillaDna.ALLAY, VanillaDna.VEX)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("allay_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.VEX, VanillaDna.ALLAY)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("vex_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.ENDERMAN, VanillaDna.ENDERMITE)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("enderman_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.ZOMBIE, VanillaDna.DROWNED)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("zombie_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.MOOSHROOM, VanillaDna.COW)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("mooshroom_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.HORSE, VanillaDna.DONKEY)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("horse_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.ELDER_GUARDIAN, VanillaDna.GUARDIAN)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("elder_guardian_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.EVOKER, VanillaDna.VINDICATOR)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("evoker_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.VINDICATOR, VanillaDna.PILLAGER)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("vindicator_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.PILLAGER, VanillaDna.VILLAGER)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("pillager_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.VILLAGER, VanillaDna.ZOMBIE_VILLAGER)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("villager_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.PIGLIN_BRUTE, VanillaDna.PIGLIN)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("piglin_brute_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.PIGLIN, VanillaDna.ZOMBIFIED_PIGLIN)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("piglin_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.PIGLIN, VanillaDna.PIG)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("piglin_dna_from_pig_dna_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.GLOW_SQUID, VanillaDna.SQUID)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("glow_squid_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.FROG, VanillaDna.TADPOLE)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("frog_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.BOGGED, VanillaDna.SKELETON)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("bogged_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.BLAZE, VanillaDna.BREEZE)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("blaze_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.CAVE_SPIDER, VanillaDna.SPIDER)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("cave_spider_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.HOGLIN, VanillaDna.ZOGLIN)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("hoglin_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.OCELOT, VanillaDna.CAT)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("ocelot_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.LLAMA, VanillaDna.SHEEP)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("llama_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.GUARDIAN, VanillaDna.PUFFERFISH)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("guardian_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.PARROT, VanillaDna.CHICKEN)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("parrot_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.DOLPHIN, VanillaDna.COD)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("dolphin_dna_from_growth"));

		GrowthRecipeJsonBuilder.create(VanillaDna.AXOLOTL, VanillaDna.TROPICAL_FISH)
				.criterion(hasItem(ModBlocks.GROWTH_CHAMBER), conditionsFromItem(ModBlocks.GROWTH_CHAMBER))
				.offerTo(exporter, MonsterBreeder.id("axolotl_dna_from_growth"));
	}
}
