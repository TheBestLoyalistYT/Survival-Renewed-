package net.thebestloyalist.imposterknife.datagen;

import com.ibm.icu.text.Normalizer2;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.*;
import net.minecraft.client.item.ItemAsset;
import net.minecraft.client.render.item.model.ConditionItemModel;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.item.model.SelectItemModel;
import net.minecraft.client.render.item.property.bool.HasComponentProperty;
import net.minecraft.client.render.item.property.select.DisplayContextProperty;
import net.minecraft.client.render.model.json.ModelVariant;
import net.minecraft.client.render.model.json.WeightedVariant;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Pool;
import net.thebestloyalist.imposterknife.ImposterKnife;
import net.thebestloyalist.imposterknife.blocks.ModBlocks;
import net.thebestloyalist.imposterknife.component.ModComponents;
import net.thebestloyalist.imposterknife.item.ModArmorMaterials;
import net.thebestloyalist.imposterknife.item.ModItems;
import net.thebestloyalist.imposterknife.item.ModToolMaterials;
import net.thebestloyalist.imposterknife.item.custom.ImposterKnifeItem;

import java.util.List;
import java.util.Map;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

        blockStateModelGenerator.registerWoolAndCarpet(ModBlocks.SPECIAL_BLOCK, ModBlocks.BLOOD_BLOCK);

    }


    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {

        itemModelGenerator.register(ModItems.GRASS_THREADS, Models.GENERATED);
        itemModelGenerator.register(ModItems.FLINT_SHARD, Models.GENERATED);
        itemModelGenerator.register(ModItems.FLINT_SIFT, Models.GENERATED);
        itemModelGenerator.register(ModItems.FLINT_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.FLINT_DAGGER, Models.HANDHELD);
        itemModelGenerator.register(ModItems.FLINT_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.FLINT_SHOVEL, Models.HANDHELD);

        itemModelGenerator.register(ModItems.BLOOD, Models.HANDHELD);

        itemModelGenerator.registerArmor(ModItems.FLINT_AND_THREAD_CHESTPLATE, ModArmorMaterials.FLINT_AND_THREAD_KEY, ItemModelGenerator.CHESTPLATE_TRIM_ID_PREFIX, false);
        itemModelGenerator.registerArmor(ModItems.FLINT_AND_THREAD_LEGGINGS, ModArmorMaterials.FLINT_AND_THREAD_KEY, ItemModelGenerator.LEGGINGS_TRIM_ID_PREFIX, false);
        itemModelGenerator.registerArmor(ModItems.FLINT_AND_THREAD_BOOTS, ModArmorMaterials.FLINT_AND_THREAD_KEY, ItemModelGenerator.BOOTS_TRIM_ID_PREFIX, false);


        ItemModel.Unbaked ImposterKnife = ItemModels.basic(itemModelGenerator.upload(ModItems.IMPOSTER_ITEM, Models.HANDHELD));
        ItemModel.Unbaked UsedImposterKnife = ItemModels.basic(itemModelGenerator.registerSubModel(ModItems.IMPOSTER_ITEM, "_used", Models.HANDHELD));

        ConditionItemModel.Unbaked conditionalModel = new ConditionItemModel.Unbaked(
                new HasComponentProperty(ModComponents.BLOODY_KNIFEY, true),
                UsedImposterKnife,  // on_true -> bloody
                ImposterKnife    // on_false -> clean
        );

        itemModelGenerator.output.accept(
                ModItems.IMPOSTER_ITEM,
                new ItemAsset(conditionalModel, new ItemAsset.Properties(false, false, 1f)).model()
        );
    }
}