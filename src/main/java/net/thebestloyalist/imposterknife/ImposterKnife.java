package net.thebestloyalist.imposterknife;

import net.fabricmc.api.ModInitializer;

import net.minecraft.item.Item;
import net.thebestloyalist.imposterknife.blocks.ModBlocks;
import net.thebestloyalist.imposterknife.component.ModComponents;
import net.thebestloyalist.imposterknife.effect.ModEffects;
import net.thebestloyalist.imposterknife.item.ModItemGroups;
import net.thebestloyalist.imposterknife.item.ModItems;
import net.thebestloyalist.imposterknife.item.ModToolMaterials;
import net.thebestloyalist.imposterknife.item.custom.ImposterKnifeItem;
import net.thebestloyalist.imposterknife.util.ModLootTableModifiers;

import java.util.logging.Logger;

import static java.util.logging.Logger.getLogger;


public class ImposterKnife implements ModInitializer {
	public static final String MOD_ID = "imposterknife";
	public static final Logger LOGGER = getLogger(MOD_ID);


	@Override
	public void onInitialize() {

		ModComponents.initialize();

		ModItemGroups.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		ModLootTableModifiers.modifyLootTables();

		ModEffects.registerEffects();
	}
}