package net.brocker.monster_breeder;

import net.brocker.monster_breeder.api.Dna;
import net.brocker.monster_breeder.api.util.DnaUtil;
import net.brocker.monster_breeder.block.ModBlocks;
import net.brocker.monster_breeder.blockentity.ModBlockEntities;
import net.brocker.monster_breeder.blockentity.renderer.DnaAltarBlockEntityRenderer;
import net.brocker.monster_breeder.entity.ModEntities;
import net.brocker.monster_breeder.entity.client.*;
import net.brocker.monster_breeder.item.ModItems;
import net.brocker.monster_breeder.screen.ModScreenHandlers;
import net.brocker.monster_breeder.screen.custom.BioReactorChamberScreen;
import net.brocker.monster_breeder.screen.custom.GrowthChamberScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;

public class MonsterBreederClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        addScreenHandlers();
        addBlockEntityRenderers();
        addEntityRenderers();
        addRenderLayers();
        addColorProviders();
        addModelPredicates();
        addEntityModelLayers();
    }

    private void addScreenHandlers() {
        HandledScreens.register(ModScreenHandlers.BIO_REACTOR_CHAMBER_SCREEN_HANDLER, BioReactorChamberScreen::new);
        HandledScreens.register(ModScreenHandlers.GROWTH_CHAMBER_SCREEN_HANDLER, GrowthChamberScreen::new);
    }

    private void addBlockEntityRenderers() {
        BlockEntityRendererFactories.register(ModBlockEntities.DNA_ALTAR, DnaAltarBlockEntityRenderer::new);
    }

    private void addEntityRenderers() {
        EntityRendererRegistry.register(ModEntities.ENDER_CREEPER, EnderCreeperEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.ZOMBIE_CREEPER, ZombieCreeperEntityRenderer::new);

        EntityRendererRegistry.register(ModEntities.SYRINGE_ARROW, SyringeArrowEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.MINI_TNT, MiniTntEntityRenderer::new);
    }

    private void addRenderLayers() {
        BlockRenderLayerMap map = BlockRenderLayerMap.INSTANCE;
        RenderLayer translucent = RenderLayer.getTranslucent();

        map.putBlock(ModBlocks.BIO_REACTION_CHAMBER, translucent);
        map.putBlock(ModBlocks.GROWTH_CHAMBER, translucent);
    }

    private void addColorProviders() {
        ColorProviderRegistry.ITEM.register((stack, tintIndex) -> {
            if (tintIndex > 3) return -1;

            Dna.Color color = DnaUtil.getDna(stack).getColor();
            switch (tintIndex) {
                case 0 -> {
                    return color.color1();
                }
                case 1 -> {
                    return color.color2();
                }
                case 2 -> {
                    return color.color3();
                }
                case 3 -> {
                    return color.color4();
                }
                default -> {
                    return -1;
                }
            }
        }, ModItems.DNA_SAMPLE);
    }

    private void addModelPredicates() {
        ModelPredicateProviderRegistry.register(ModItems.USED_SYRINGE, MonsterBreeder.id("blood_level"), (stack, world, entity, seed) -> {
                    float purity = DnaUtil.getPurity(stack);
                    return (float) Math.ceil(purity / 12.5f) / 8f;
                });
    }

    private void addEntityModelLayers() {
        EntityModelLayerRegistry.registerModelLayer(ZombieCreeperModel.LAYER, ZombieCreeperModel::getTexturedModelData);
    }
}