package net.thebestloyalist.imposterknife.item;

import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.BlockTags;
import net.thebestloyalist.imposterknife.util.ModTags;

import java.util.function.Supplier;

public class ModToolMaterials {
    public static ToolMaterial FLINT_DAGGER = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL,
            51, 2.0F, 1.0F, 22, ModTags.Items.TRANSFORMABLE_ITEMS);

    public static ToolMaterial IMPOSTER_KNIFE = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL,
            21, 2.0F, 1.0F, 22, ModTags.Items.TRANSFORMABLE_ITEMS);

    public static ToolMaterial FLINT_AXE = new ToolMaterial(ModTags.Blocks.INCORRECT_FLINT_TOOL,
            51, 2.0F, 1.0F, 22, ModTags.Items.TRANSFORMABLE_ITEMS);

    public static ToolMaterial FLINT_SHOVEL = new ToolMaterial(ModTags.Blocks.INCORRECT_FLINT_TOOL,
            51, 2.0F, 1.0F, 22, ModTags.Items.TRANSFORMABLE_ITEMS);

    public static ToolMaterial FLINT_PICKAXE = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL,
            51, 2.0F, 1.0F, 22, ModTags.Items.TRANSFORMABLE_ITEMS);

    public static ToolMaterial FLINT_SIFT = new ToolMaterial(ModTags.Blocks.INCORRECT_FLINT_TOOL,
            51, 2.0F, 1.0F, 22, ModTags.Items.TRANSFORMABLE_ITEMS);

    public static ToolMaterial FLINT_SPEAR = new ToolMaterial(ModTags.Blocks.INCORRECT_FLINT_TOOL,
            41, 2.0F, 1.0F, 22, ModTags.Items.TRANSFORMABLE_ITEMS);


}