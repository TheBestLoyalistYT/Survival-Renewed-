package net.thebestloyalist.imposterknife.item.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.thebestloyalist.imposterknife.component.ModComponents;
import net.thebestloyalist.imposterknife.effect.ModEffects;
import net.thebestloyalist.imposterknife.item.ModItems;
import net.minecraft.nbt.NbtCompound;

import java.util.logging.Level;

public class ImposterKnifeItem extends Item {

    public ImposterKnifeItem(ToolMaterial material, float attackDamage, float attackSpeed, Settings settings) {
        super(settings.sword(material, attackDamage, attackSpeed));
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        PlayerEntity player = context.getPlayer();
        ItemStack stack = context.getStack();


        if (!world.isClient()) {
            BlockState clickedBlock = world.getBlockState(pos.up());
            if (clickedBlock.isOf(Blocks.WATER)) {
                context.getStack().remove(ModComponents.BLOODY_KNIFEY);

            }
        }

        return ActionResult.SUCCESS;

    }

    @Override
    public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        // Apply Shock for under 1 second. (18 ticks)
        target.addStatusEffect(new StatusEffectInstance(ModEffects.SHOCK, 18, 1), attacker);

        if (!target.getEntityWorld().isClient()) {
            stack.set(ModComponents.BLOODY_KNIFEY, true);

            target.dropItem((ServerWorld) target.getEntityWorld(), ModItems.BLOOD);
        }

        super.postHit(stack, target, attacker);
    }

}