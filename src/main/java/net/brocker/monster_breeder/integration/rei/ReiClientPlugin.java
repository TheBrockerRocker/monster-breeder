package net.brocker.monster_breeder.integration.rei;

import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.client.registry.entry.CollapsibleEntryRegistry;
import me.shedaniel.rei.api.client.registry.entry.EntryRegistry;
import me.shedaniel.rei.api.client.registry.screen.ScreenRegistry;
import me.shedaniel.rei.api.client.registry.transfer.TransferHandlerRegistry;
import me.shedaniel.rei.api.client.registry.transfer.simple.SimpleTransferHandler;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.entry.comparison.EntryComparator;
import me.shedaniel.rei.api.common.entry.comparison.ItemComparatorRegistry;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.plugin.common.displays.DefaultInformationDisplay;
import net.brocker.monster_breeder.MonsterBreeder;
import net.brocker.monster_breeder.api.Dna;
import net.brocker.monster_breeder.api.util.DnaUtil;
import net.brocker.monster_breeder.block.ModBlocks;
import net.brocker.monster_breeder.component.ModComponents;
import net.brocker.monster_breeder.dna.ModDna;
import net.brocker.monster_breeder.item.ModItems;
import net.brocker.monster_breeder.item.custom.DnaSampleItem;
import net.brocker.monster_breeder.item.custom.SyringeArrowItem;
import net.brocker.monster_breeder.item.custom.SyringeItem;
import net.brocker.monster_breeder.recipe.BioReactionRecipe;
import net.brocker.monster_breeder.recipe.GrowthRecipe;
import net.brocker.monster_breeder.recipe.ModRecipes;
import net.brocker.monster_breeder.screen.custom.BioReactorChamberScreen;
import net.brocker.monster_breeder.screen.custom.BioReactorChamberScreenHandler;
import net.brocker.monster_breeder.screen.custom.GrowthChamberScreen;
import net.brocker.monster_breeder.screen.custom.GrowthChamberScreenHandler;
import net.minecraft.component.ComponentMap;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;

import java.util.*;
import java.util.stream.Collectors;

public class ReiClientPlugin implements REIClientPlugin {
	@Override
	public void registerCategories(CategoryRegistry registry) {
		registry.add(new BioReactionRecipeCategory());
		registry.add(new GrowthRecipeCategory());

		registry.addWorkstations(ReiServerPlugin.BIO_REACTION, EntryStacks.of(ModBlocks.BIO_REACTION_CHAMBER));
		registry.addWorkstations(ReiServerPlugin.GROWTH, EntryStacks.of(ModBlocks.GROWTH_CHAMBER));
	}

	@Override
	public void registerDisplays(DisplayRegistry registry) {
		registry.registerRecipeFiller(BioReactionRecipe.class, ModRecipes.BIO_REACTION_TYPE,
				BioReactionRecipeDisplay::new);
		registry.registerRecipeFiller(GrowthRecipe.class, ModRecipes.GROWTH_TYPE,
				GrowthRecipeDisplay::new);

		registerInfo(registry, ModBlocks.DNA_ALTAR, Text.translatable("block.monster_breeder.dna_altar.description"));
		registerInfo(registry, ModBlocks.CENTRIFUGE, Text.translatable("block.monster_breeder.centrifuge.description"));
		registerInfo(registry, ModBlocks.BIO_REACTION_CHAMBER, Text.translatable("block.monster_breeder.bio_reaction_chamber.description"));
		registerInfo(registry, ModBlocks.GROWTH_CHAMBER, Text.translatable("block.monster_breeder.growth_chamber.description"));

		registerInfo(registry, ModItems.DNA_EXTRACTOR, Text.translatable("monster_breeder.click_to_extract_dna"));
		registerInfo(registry, ModItems.SYRINGE, Text.translatable("monster_breeder.click_to_extract"));
		registerInfo(registry, ModItems.SYRINGE_ARROW, Text.translatable("monster_breeder.shoot_to_extract"));
	}

	public void registerInfo(DisplayRegistry registry, ItemConvertible itemConvertible, Text text) {
		registry.add(DefaultInformationDisplay.createFromEntry(EntryStacks.of(itemConvertible), itemConvertible.asItem().getName()).lines(text));
	}

    @Override
    public void registerScreens(ScreenRegistry registry) {
        registry.registerContainerClickArea(
                new Rectangle(80, 35, 22, 16),
                BioReactorChamberScreen.class,
                ReiServerPlugin.BIO_REACTION
        );
        registry.registerContainerClickArea(
                new Rectangle(77, 35, 22, 16),
                GrowthChamberScreen.class,
                ReiServerPlugin.GROWTH
        );
    }

    @SuppressWarnings("UnstableApiUsage")
    @Override
    public void registerTransferHandlers(TransferHandlerRegistry registry) {
        registry.register(SimpleTransferHandler.create(
                BioReactorChamberScreenHandler.class,
                ReiServerPlugin.BIO_REACTION,
                new SimpleTransferHandler.IntRange(0, 2)
        ));
        registry.register(SimpleTransferHandler.create(
                GrowthChamberScreenHandler.class,
                ReiServerPlugin.GROWTH,
                new SimpleTransferHandler.IntRange(0, 1)
        ));
    }

    @Override
	public void registerEntries(EntryRegistry registry) {
		registry.removeEntry(EntryStacks.of(new ItemStack(ModItems.USED_SYRINGE)));
		registry.removeEntry(EntryStacks.of(new ItemStack(ModItems.USED_SYRINGE_ARROW)));

		Collection<EntryStack<ItemStack>> usedSyringes = new HashSet<>();
		Collection<EntryStack<ItemStack>> usedSyringeArrows = new HashSet<>();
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
							usedSyringes.add(EntryStacks.of(SyringeItem.createItemStack(identifier, 100)));
							usedSyringeArrows.add(EntryStacks.of(SyringeArrowItem.createItemStack(identifier, 100)));
						})
				);
		registry.addEntries(usedSyringes);
		registry.addEntries(usedSyringeArrows);
	}

	@SuppressWarnings("UnstableApiUsage")
    @Override
	public void registerCollapsibleEntries(CollapsibleEntryRegistry registry) {
		registry.group(
				MonsterBreeder.identifier("dna_samples"),
				Text.translatable("monster_breeder.dna_samples"),
				DnaUtil.getRegistry()
						.getKeys()
						.stream()
						.map(RegistryKey::getValue)
						.filter(identifier -> !identifier.equals(ModDna.UNKNOWN))
						.map(DnaSampleItem::createItemStack)
						.map(EntryStacks::of)
						.collect(Collectors.toList())
		);

		List<EntryStack<ItemStack>> bloodSampleEntryStacks = new ArrayList<>();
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
							bloodSampleEntryStacks.add(EntryStacks.of(SyringeItem.createItemStack(identifier, 100)));
							bloodSampleEntryStacks.add(EntryStacks.of(SyringeArrowItem.createItemStack(identifier, 100)));
						})
				);
		registry.group(
				MonsterBreeder.identifier("blood_samples"),
				Text.translatable("monster_breeder.blood_samples"),
				bloodSampleEntryStacks
		);
	}

	@Override
	public void registerItemComparators(ItemComparatorRegistry registry) {
		registry.registerComponents(ModItems.DNA_SAMPLE);

		EntryComparator<ComponentMap> componentHasher = EntryComparator.component(ModComponents.PURITY_COMPONENT); // Used to ignore purity
		registry.register((context, stack) -> componentHasher.hash(context, stack.getComponents()), ModItems.USED_SYRINGE, ModItems.USED_SYRINGE_ARROW);
	}
}
