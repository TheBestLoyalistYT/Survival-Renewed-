package net.thebestloyalist.imposterknife.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.thebestloyalist.imposterknife.ImposterKnife;

public class ModItemGroups {
    public static final ItemGroup SURVIVAL_RENEWED_ITEMS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(ImposterKnife.MOD_ID, "survival_renewed_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.FLINT_SHARD))
                    .displayName(Text.translatable("itemgroup.imposter-knife.survival_renewed_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.FLINT_DAGGER);
                        entries.add(ModItems.FLINT_PICKAXE);
                        entries.add(ModItems.FLINT_SHOVEL);
                        entries.add(ModItems.FLINT_AXE);

                        entries.add(ModItems.FLINT_SHARD);
                        entries.add(ModItems.FLINT_SIFT);
                        entries.add(ModItems.GRASS_THREADS);


                        entries.add(ModItems.FLINT_AND_THREAD_CHESTPLATE);
                        entries.add(ModItems.FLINT_AND_THREAD_LEGGINGS);
                        entries.add(ModItems.FLINT_AND_THREAD_BOOTS);

                    }).build());


    public static void registerItemGroups() {
        ImposterKnife.LOGGER.info("Registering Item Groups for " + ImposterKnife.MOD_ID);
    }
}
