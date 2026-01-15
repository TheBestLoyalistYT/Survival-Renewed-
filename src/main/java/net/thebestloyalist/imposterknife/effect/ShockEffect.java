package net.thebestloyalist.imposterknife.effect;

import com.google.common.collect.Sets;
import net.fabricmc.loader.impl.lib.sat4j.core.Vec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.command.PlaceCommand;
import net.minecraft.server.dedicated.management.OutgoingRpcMethod;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.rule.GameRules;
import net.thebestloyalist.imposterknife.blocks.ModBlocks;
import net.thebestloyalist.imposterknife.item.ModItems;
import org.lwjgl.openal.SOFTPauseDevice;
import net.minecraft.util.math.random.Random;

import java.util.Set;
import java.util.function.ToIntFunction;
import java.util.jar.Attributes;

public class ShockEffect extends StatusEffect {
    public ShockEffect(StatusEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyUpdateEffect(ServerWorld world, LivingEntity entity, int amplifier) {
        if (entity.verticalCollision){
            Vec3d initialVec = entity.getMovement();
            Vec3d pauseVed = new Vec3d(0.0D, 0.0D, 0.0D);


            if (!world.isClient()) {
                BlockPos pos = new BlockPos(
                        (int)  Math.floor(entity.getX()),
                        (int)  Math.floor(entity.getY()),
                        (int)  Math.floor(entity.getZ())
                );
                Set<Block> nonoBlocks = Set.of(Blocks.AIR, Blocks.WATER, ModBlocks.BLOOD_BLOCK);
                if (nonoBlocks.contains(world.getBlockState(pos.down()).getBlock())) {

                }
                else

                 world.setBlockState(pos, ModBlocks.BLOOD_BLOCK.getDefaultState());
            }

            return true;
        }

        return super.applyUpdateEffect(world, entity, amplifier);
    }


    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {return true;}
}

//add speed fov effect when get hit for adredilen. like your in fight or flight mode