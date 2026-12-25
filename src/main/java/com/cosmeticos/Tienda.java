package com.cosmeticos;

import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.ItemLike;

public class Tienda {
    static void registrar() {
        // Antes de abrir el comercio se completan las ofertas de su nivel
        UseEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
            if (!level.isClientSide() && entity instanceof Villager v && !v.isBaby()
                    && v.getVillagerData().getProfession() == CosmeticosMod.ESTILISTA) {
                completar(v);
            }
            return InteractionResult.PASS;
        });
    }

    private static void completar(Villager v) {
        int nivel = v.getVillagerData().getLevel();
        MerchantOffers o = v.getOffers();
        compra(o, Items.WHITE_WOOL, 12);
        compra(o, Items.STRING, 14);
        venta(o, "auriculares", 8);
        venta(o, "gafas", 8);
        if (nivel >= 2) {
            compra(o, Items.PINK_DYE, 10);
            venta(o, "capucha", 14);
            venta(o, "mochila", 14);
            venta(o, "bufanda", 14);
        }
        if (nivel >= 3) {
            venta(o, "cola", 20);
            venta(o, "nube", 20);
            venta(o, "sombrero", 20);
        }
        if (nivel >= 4) {
            venta(o, "corona", 28);
            venta(o, "aureola", 28);
        }
        if (nivel >= 5) {
            venta(o, "alas_mariposa", 45);
            venta(o, "alas_dragon", 45);
        }
    }

    private static void venta(MerchantOffers ofertas, String id, int precio) {
        ItemStack premio = new ItemStack(CosmeticosMod.COSMETICOS.get(id));
        if (ofertas.stream().anyMatch(m -> m.getResult().is(premio.getItem()))) return;
        ofertas.add(new MerchantOffer(new ItemCost(Items.EMERALD, precio), premio, 4, 10, 0.05f));
    }

    private static void compra(MerchantOffers ofertas, ItemLike item, int cantidad) {
        if (ofertas.stream().anyMatch(m -> m.getItemCostA().item().value() == item.asItem())) return;
        ofertas.add(new MerchantOffer(new ItemCost(item, cantidad),
                new ItemStack(Items.EMERALD), 16, 5, 0.05f));
    }
}
