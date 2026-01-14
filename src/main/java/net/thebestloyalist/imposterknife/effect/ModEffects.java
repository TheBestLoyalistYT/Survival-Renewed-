package net.thebestloyalist.imposterknife.effect;

import imposterknife.ImposterKnife;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModEffects {
    public static final RegistryEntry<StatusEffect> SHOCK = registerStatusEffect("shock",
            new ShockEffect(StatusEffectCategory.HARMFUL, 0xfc2c03)
                    .addAttributeModifier(EntityAttributes.MOVEMENT_SPEED,
                            Identifier.of(ImposterKnife.MOD_ID, "shock"), -1.00f,
                            EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                    .addAttributeModifier(EntityAttributes.JUMP_STRENGTH,
                            Identifier.of(ImposterKnife.MOD_ID, "shock"), -1.00f,
                            EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                    .addAttributeModifier(EntityAttributes.CAMERA_DISTANCE,
                            Identifier.of(ImposterKnife.MOD_ID, "shock"), 1.00f,
                            EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));


    private static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(ImposterKnife.MOD_ID, name), statusEffect);
    }

    public static void registerEffects() {}
}
