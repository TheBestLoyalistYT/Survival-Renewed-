package net.thebestloyalist.imposterknife.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.*;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import net.thebestloyalist.imposterknife.ImposterKnife;
import net.thebestloyalist.imposterknife.item.ModToolMaterials;
import net.thebestloyalist.imposterknife.item.custom.ImposterKnifeItem;
import net.thebestloyalist.imposterknife.util.ModTags;


import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class ModItems {

    public static final Item GRASS_THREADS = registerItem("grass_threads", Item::new);
    public static final Item FLINT_SHARD = registerItem("flint_shard", Item::new);
    public static final Item BLOOD = registerItem("blood", Item::new);

    public static final Item IMPOSTER_ITEM = registerItem("imposter_knife",
            setting -> new ImposterKnifeItem(ModToolMaterials.IMPOSTER_KNIFE, 5, 5.7f, setting));

    public static final Item FLINT_DAGGER = registerItem("flint_dagger",
            settings -> new Item(settings.sword(ModToolMaterials.FLINT_DAGGER, 3, -0.8f)));

    public static final Item FLINT_AXE = registerItem("flint_axe",
            setting -> new AxeItem(ModToolMaterials.FLINT_AXE, 4, -2.9f, setting));

    public static final Item FLINT_PICKAXE = registerItem("flint_pickaxe",
            setting -> new Item(setting.pickaxe(ModToolMaterials.FLINT_PICKAXE, 1, -2.4f)));

    public static final Item FLINT_SHOVEL = registerItem("flint_shovel",
            setting -> new ShovelItem(ModToolMaterials.FLINT_SHOVEL, 2, -2.4f, setting));

    public static final Item FLINT_SPEAR = registerItem("flint_spear",
            settings -> new Item(settings.spear(ModToolMaterials.FLINT_SPEAR, 2, 0.8F,
                    2.4F, 7, 1, 9,
                    2, 12, 1)));

    public static final Item FLINT_SIFT = registerItem("flint_sift",
            setting -> new Item(setting.shovel(ModToolMaterials.FLINT_SIFT, 1, -3.2f)));


    public static final Item FLINT_AND_THREAD_CHESTPLATE = registerItem("flint_and_thread_chestplate",
            setting -> new Item(setting.armor(ModArmorMaterials.INSTANCE, EquipmentType.CHESTPLATE)));

    public static final Item FLINT_AND_THREAD_LEGGINGS = registerItem("flint_and_thread_leggings",
            setting -> new Item(setting.armor(ModArmorMaterials.INSTANCE, EquipmentType.LEGGINGS)));

    public static final Item FLINT_AND_THREAD_BOOTS = registerItem("flint_and_thread_boots",
            setting -> new Item(setting.armor(ModArmorMaterials.INSTANCE, EquipmentType.BOOTS)));


    private static Item registerItem(String name, Function<Item.Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(ImposterKnife.MOD_ID, name),
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(ImposterKnife.MOD_ID, name)))));
    }

    public static void registerModItems() {
        ImposterKnife.LOGGER.info("Registering Mod Items for " + ImposterKnife.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(FLINT_DAGGER);
            entries.add(FLINT_PICKAXE);
            entries.add(FLINT_SHOVEL);
            entries.add(FLINT_AXE);
            entries.add(FLINT_SPEAR);
        });
    }
}

