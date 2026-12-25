package com.cosmeticos;

import java.util.List;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class Red {
    // Servidor -> clientes: qué lleva puesto un jugador
    public record Estado(int entidad, List<String> ids) implements CustomPacketPayload {
        public static final Type<Estado> TIPO = new Type<>(CosmeticosMod.id("estado"));
        public static final StreamCodec<RegistryFriendlyByteBuf, Estado> CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, Estado::entidad,
                ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), Estado::ids,
                Estado::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TIPO;
        }
    }

    // Cliente -> servidor: equipar (hueco del inventario) o quitar (ranura)
    public record Accion(boolean quitar, int numero) implements CustomPacketPayload {
        public static final Type<Accion> TIPO = new Type<>(CosmeticosMod.id("accion"));
        public static final StreamCodec<RegistryFriendlyByteBuf, Accion> CODEC = StreamCodec.composite(
                ByteBufCodecs.BOOL, Accion::quitar,
                ByteBufCodecs.VAR_INT, Accion::numero,
                Accion::new);

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TIPO;
        }
    }
}
