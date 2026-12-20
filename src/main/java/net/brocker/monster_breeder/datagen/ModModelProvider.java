package net.brocker.monster_breeder.datagen;

import net.brocker.monster_breeder.block.ModBlocks;
import net.brocker.monster_breeder.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Model;
import net.minecraft.util.Identifier;

import java.util.Optional;

class ModModelProvider extends FabricModelProvider {
    ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator generator) {
        generator.registerSimpleState(ModBlocks.DNA_ALTAR);
        generator.registerSimpleState(ModBlocks.BIO_REACTION_CHAMBER);

        generator.registerNorthDefaultHorizontalRotation(ModBlocks.GROWTH_CHAMBER);
        generator.registerNorthDefaultHorizontalRotation(ModBlocks.CENTRIFUGE);
    }

    @Override
    public void generateItemModels(ItemModelGenerator generator) {
        Model spawnEggModel = new Model(Optional.of(Identifier.of("item/template_spawn_egg")), Optional.empty());

        generator.register(ModItems.ENDER_CREEPER_SPAWN_EGG, spawnEggModel);
        generator.register(ModItems.ZOMBIE_CREEPER_SPAWN_EGG, spawnEggModel);
    }
}
