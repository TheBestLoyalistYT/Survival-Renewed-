package net.thebestloyalist.imposterknife.component;

import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.BuiltinRegistries;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.thebestloyalist.imposterknife.ImposterKnife;

public class ModComponents {
    public static void initialize() {
        ImposterKnife.LOGGER.info("Registering {} Components");
    }

    public static final ComponentType<Boolean> BLOODY_KNIFEY = Registry.register(
            Registries.DATA_COMPONENT_TYPE,
            Identifier.of(ImposterKnife.MOD_ID, "bloody_knifey"),
            ComponentType.<Boolean>builder().codec(Codec.BOOL).packetCodec(PacketCodecs.BOOLEAN).build()
    );

}
