package net.thebestloyalist.imposterknife.blocks;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.thebestloyalist.imposterknife.ImposterKnife;

import java.util.function.Function;

public class ModBlocks {

    public static final Block BLOOD_BLOCK = registerBlock("blood_block",
            properties -> new CarpetBlock(properties.strength(1f).nonOpaque()));

    public static final Block SPECIAL_BLOCK = registerBlock("special_block",
            properties -> new Block(properties.strength(2f).nonOpaque()));

    private static Block registerBlock(String name, Function<AbstractBlock.Settings, Block> function) {
        Block toRegister = function.apply(AbstractBlock.Settings.create().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(ImposterKnife.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(Registries.BLOCK, Identifier.of(ImposterKnife.MOD_ID, name), toRegister);
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<AbstractBlock.Settings, Block> function) {
        return Registry.register(Registries.BLOCK, Identifier.of(ImposterKnife.MOD_ID, name),
                function.apply(AbstractBlock.Settings.create().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(ImposterKnife.MOD_ID, name)))));
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(ImposterKnife.MOD_ID, name),
                new BlockItem(block, new Item.Settings().useBlockPrefixedTranslationKey()
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(ImposterKnife.MOD_ID, name)))));
    }


    public static void registerModBlocks() {
        ImposterKnife.LOGGER.info("Registering Mod Blocks for " + ImposterKnife.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
entries.add(ModBlocks.BLOOD_BLOCK);
entries.add(ModBlocks.SPECIAL_BLOCK);
        });

    };
}
