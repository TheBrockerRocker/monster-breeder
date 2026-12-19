package net.brocker.monster_breeder.integration.rei;

import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.Renderer;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.brocker.monster_breeder.MonsterBreeder;
import net.brocker.monster_breeder.block.ModBlocks;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class BioReactionRecipeCategory implements DisplayCategory<BioReactionRecipeDisplay> {
    public static final Identifier TEXTURE = Identifier.of(MonsterBreeder.MOD_ID,
			"textures/gui/bio_reaction_chamber/jei.png");

	@Override
	public CategoryIdentifier<? extends BioReactionRecipeDisplay> getCategoryIdentifier() {
		return ReiServerPlugin.BIO_REACTION;
	}

	@Override
	public Text getTitle() {
		return Text.translatable("monster_breeder.bio_reaction");
	}

	@Override
	public Renderer getIcon() {
		return EntryStacks.of(ModBlocks.BIO_REACTION_CHAMBER);
	}

	@Override
	public List<Widget> setupDisplay(BioReactionRecipeDisplay display, Rectangle bounds) {
		Point startPoint = new Point(bounds.getMinX(), bounds.getMinY());
		List<Widget> widgets = new ArrayList<>();

		widgets.add(Widgets.createRecipeBase(bounds));
		widgets.add(Widgets.createTexturedWidget(
				TEXTURE,
				new Rectangle(startPoint.x, startPoint.y, getDisplayWidth(display), getDisplayHeight()),
				0,
				0,
				getDisplayWidth(display),
				getDisplayHeight()
		));

		widgets.add(Widgets.createSlot(new Point(startPoint.x + 17, startPoint.y + 17))
				.entries(display.getInputEntries().get(0)).disableBackground().markInput());

		widgets.add(Widgets.createSlot(new Point(startPoint.x + 17, startPoint.y + 53))
				.entries(display.getInputEntries().get(1)).disableBackground().markInput());

		widgets.add(Widgets.createSlot(new Point(startPoint.x + 77, startPoint.y + 35))
				.entries(display.getOutputEntries().getFirst()).disableBackground().markOutput());

		return widgets;
	}

	@Override
	public int getDisplayWidth(BioReactionRecipeDisplay display) {
		return 114;
	}

	@Override
	public int getDisplayHeight() {
		return 83;
	}
}
