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

public class GrowthRecipeCategory implements DisplayCategory<GrowthRecipeDisplay> {
    public static final Identifier TEXTURE = Identifier.of(MonsterBreeder.MOD_ID,
			"textures/gui/growth_chamber/jei.png");

	@Override
	public CategoryIdentifier<? extends GrowthRecipeDisplay> getCategoryIdentifier() {
		return ReiServerPlugin.GROWTH;
	}

	@Override
	public Text getTitle() {
		return Text.translatable("monster_breeder.growth");
	}

	@Override
	public Renderer getIcon() {
		return EntryStacks.of(ModBlocks.GROWTH_CHAMBER);
	}

	@Override
	public List<Widget> setupDisplay(GrowthRecipeDisplay display, Rectangle bounds) {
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

		widgets.add(Widgets.createSlot(new Point(startPoint.x + 15, startPoint.y + 17))
				.entries(display.getInputEntries().getFirst()).disableBackground().markInput());

		widgets.add(Widgets.createSlot(new Point(startPoint.x + 69, startPoint.y + 17))
				.entries(display.getOutputEntries().getFirst()).disableBackground().markOutput());

		return widgets;
	}

	@Override
	public int getDisplayWidth(GrowthRecipeDisplay display) {
		return 102;
	}

	@Override
	public int getDisplayHeight() {
		return 50;
	}
}
