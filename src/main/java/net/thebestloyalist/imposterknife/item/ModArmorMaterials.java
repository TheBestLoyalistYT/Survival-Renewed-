package net.thebestloyalist.imposterknife.item;

import net.minecraft.item.Item;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundCategory;
import net.thebestloyalist.imposterknife.ImposterKnife;
import net.thebestloyalist.imposterknife.util.ModTags;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.EnumMap;
import java.util.Map;

public class ModArmorMaterials {


    public static final int BASE_DURABILITY = 7;

    public static final TagKey<Item> REPAIRS_FLINT_ARMOR = TagKey.of(Registries.ITEM.getKey(), Identifier.of(ImposterKnife.MOD_ID, "repairs_flint_armor"));

    public static final RegistryKey<EquipmentAsset> FLINT_AND_THREAD_KEY = RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(ImposterKnife.MOD_ID, "flint_and_thread"));

    public static final ArmorMaterial INSTANCE = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    EquipmentType.CHESTPLATE, 2,
                    EquipmentType.LEGGINGS, 2,
                    EquipmentType.BOOTS, 1
            ),
            1,
            SoundEvents.ITEM_ARMOR_EQUIP_GENERIC,
            0.0F,
            -500.0F,
            REPAIRS_FLINT_ARMOR,
            FLINT_AND_THREAD_KEY
    );
}
