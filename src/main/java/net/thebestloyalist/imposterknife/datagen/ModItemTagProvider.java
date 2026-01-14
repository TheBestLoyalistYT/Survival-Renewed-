package net.thebestloyalist.imposterknife.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.world.gen.feature.OreConfiguredFeatures;
import net.minecraft.world.gen.feature.OreFeature;
import net.minecraft.world.gen.feature.OreFeatureConfig;
import net.minecraft.world.gen.feature.OrePlacedFeatures;
import net.thebestloyalist.imposterknife.item.ModItems;
import net.thebestloyalist.imposterknife.util.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        valueLookupBuilder(ItemTags.SWORDS)
                .add(ModItems.FLINT_DAGGER);

        valueLookupBuilder(ItemTags.PICKAXES)
                .add(ModItems.FLINT_PICKAXE);

        valueLookupBuilder(ItemTags.SHOVELS)
                .add(ModItems.FLINT_SHOVEL);

        valueLookupBuilder(ItemTags.AXES)
                .add(ModItems.FLINT_AXE);

        valueLookupBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.FLINT_AND_THREAD_CHESTPLATE)
                .add(ModItems.FLINT_AND_THREAD_LEGGINGS)
                .add(ModItems.FLINT_AND_THREAD_BOOTS);
    }
}