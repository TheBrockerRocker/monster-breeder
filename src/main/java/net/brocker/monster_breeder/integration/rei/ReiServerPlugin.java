package net.brocker.monster_breeder.integration.rei;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.DisplaySerializerRegistry;
import me.shedaniel.rei.api.common.display.basic.BasicDisplay;
import me.shedaniel.rei.api.common.entry.comparison.EntryComparator;
import me.shedaniel.rei.api.common.entry.comparison.ItemComparatorRegistry;
import me.shedaniel.rei.api.common.plugins.REIServerPlugin;
import net.brocker.monster_breeder.MonsterBreeder;
import net.brocker.monster_breeder.component.ModComponents;
import net.brocker.monster_breeder.item.ModItems;
import net.minecraft.component.ComponentMap;

public class ReiServerPlugin implements REIServerPlugin {
    public static final CategoryIdentifier<BioReactionRecipeDisplay> BIO_REACTION =
            CategoryIdentifier.of(MonsterBreeder.MOD_ID, "bio_reaction");
    public static final CategoryIdentifier<GrowthRecipeDisplay> GROWTH =
            CategoryIdentifier.of(MonsterBreeder.MOD_ID, "growth");

    @Override
	public void registerItemComparators(ItemComparatorRegistry registry) {
		registry.registerComponents(ModItems.DNA_SAMPLE);

		EntryComparator<ComponentMap> componentHasher = EntryComparator.component(ModComponents.PURITY_COMPONENT); // Used to ignore purity
		registry.register((context, stack) -> componentHasher.hash(context, stack.getComponents()), ModItems.USED_SYRINGE, ModItems.USED_SYRINGE_ARROW);
	}

    @Override
    public void registerDisplaySerializer(DisplaySerializerRegistry registry) {
        registry.register(BIO_REACTION,
                BasicDisplay.Serializer.ofSimple(BioReactionRecipeDisplay::new)
        );
        registry.register(GROWTH,
                BasicDisplay.Serializer.ofSimple(GrowthRecipeDisplay::new)
        );
    }
}
