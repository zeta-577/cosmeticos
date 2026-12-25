package com.cosmeticos;

import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.networking.v1.EntityTrackingEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;

public class Guardado {
    private static final AttachmentType<List<String>> PUESTOS = AttachmentRegistry.<List<String>>builder()
            .persistent(Codec.STRING.listOf())
            .copyOnDeath()
            .buildAndRegister(CosmeticosMod.id("puestos"));

    static List<String> leer(ServerPlayer p) {
        List<String> lista = new ArrayList<>(p.getAttachedOrElse(PUESTOS, Collections.emptyList()));
        while (lista.size() < Ranura.values().length) lista.add("");
        return lista;
    }

    static void equipar(ServerPlayer p, int hueco) {
        if (hueco < 0 || hueco >= p.getInventory().getContainerSize()) return;
        ItemStack stack = p.getInventory().getItem(hueco);
        if (!(stack.getItem() instanceof CosmeticoItem c)) return;

        List<String> lista = leer(p);
        String anterior = lista.get(c.ranura.ordinal());
        lista.set(c.ranura.ordinal(), c.id);
        // El anterior queda en el mismo hueco, así nunca se pierde
        CosmeticoItem viejo = CosmeticosMod.COSMETICOS.get(anterior);
        p.getInventory().setItem(hueco, viejo == null ? ItemStack.EMPTY : new ItemStack(viejo));
        cambiar(p, lista);
    }

    static void quitar(ServerPlayer p, int ranura) {
        List<String> lista = leer(p);
        if (ranura < 0 || ranura >= lista.size()) return;
        CosmeticoItem item = CosmeticosMod.COSMETICOS.get(lista.get(ranura));
        if (item == null) return;
        lista.set(ranura, "");
        p.getInventory().placeItemBackInInventory(new ItemStack(item));
        cambiar(p, lista);
    }

    private static void cambiar(ServerPlayer p, List<String> lista) {
        p.setAttached(PUESTOS, List.copyOf(lista));
        p.level().playSound(null, p.blockPosition(), SoundEvents.ARMOR_EQUIP_LEATHER.value(),
                SoundSource.PLAYERS, 1f, 1.2f);
        Red.Estado estado = new Red.Estado(p.getId(), lista);
        ServerPlayNetworking.send(p, estado);
        for (ServerPlayer otro : PlayerLookup.tracking(p)) {
            if (otro != p) ServerPlayNetworking.send(otro, estado);
        }
    }

    static void registrar() {
        PayloadTypeRegistry.playS2C().register(Red.Estado.TIPO, Red.Estado.CODEC);
        PayloadTypeRegistry.playC2S().register(Red.Accion.TIPO, Red.Accion.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(Red.Accion.TIPO, (a, ctx) -> {
            if (a.quitar()) quitar(ctx.player(), a.numero());
            else equipar(ctx.player(), a.numero());
        });
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer p = handler.getPlayer();
            sender.sendPacket(new Red.Estado(p.getId(), leer(p)));
        });
        ServerPlayerEvents.AFTER_RESPAWN.register((viejo, nuevo, vivo) ->
                ServerPlayNetworking.send(nuevo, new Red.Estado(nuevo.getId(), leer(nuevo))));
        EntityTrackingEvents.START_TRACKING.register((entidad, quien) -> {
            if (entidad instanceof ServerPlayer p) {
                ServerPlayNetworking.send(quien, new Red.Estado(p.getId(), leer(p)));
            }
        });
    }
}
