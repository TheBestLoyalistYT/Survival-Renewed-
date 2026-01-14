package net.thebestloyalist.imposterknife;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.block.Block;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.util.Identifier;
import net.thebestloyalist.imposterknife.blocks.ModBlocks;
import net.thebestloyalist.imposterknife.component.ModComponents;
import net.thebestloyalist.imposterknife.item.ModItems;

public class ImposterKnifeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        BlockRenderLayerMap.putBlock(ModBlocks.BLOOD_BLOCK, BlockRenderLayer.TRANSLUCENT);
        BlockRenderLayerMap.putBlock(ModBlocks.SPECIAL_BLOCK, BlockRenderLayer.TRANSLUCENT);

        }
    }
