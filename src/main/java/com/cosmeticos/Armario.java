package com.cosmeticos;

import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class Armario extends Screen {
    public Armario() {
        super(Component.literal("Tus cosméticos"));
    }

    void actualizar() {
        rebuildWidgets();
    }

    @Override
    protected void init() {
        List<String> ids = CosmeticosCliente.PUESTOS.getOrDefault(minecraft.player.getId(), List.of());
        // Izquierda: lo que llevas puesto (clic para quitar)
        for (Ranura r : Ranura.values()) {
            String id = r.ordinal() < ids.size() ? ids.get(r.ordinal()) : "";
            CosmeticoItem item = CosmeticosMod.COSMETICOS.get(id);
            Component texto = Component.literal(r.nombre + ": ")
                    .append(item == null ? Component.literal("-") : item.getDescription());
            Button b = Button.builder(texto,
                            x -> ClientPlayNetworking.send(new Red.Accion(true, r.ordinal())))
                    .bounds(10, 36 + r.ordinal() * 22, 140, 20).build();
            b.active = item != null;
            addRenderableWidget(b);
        }
        // Derecha: lo que tienes en el inventario (clic para ponerte)
        int n = 0;
        var inv = minecraft.player.getInventory();
        for (int i = 0; i < inv.getContainerSize() && n < 12; i++) {
            ItemStack s = inv.getItem(i);
            if (!(s.getItem() instanceof CosmeticoItem item)) continue;
            int hueco = i;
            addRenderableWidget(Button.builder(item.getDescription(),
                            x -> ClientPlayNetworking.send(new Red.Accion(false, hueco)))
                    .bounds(width - 130, 36 + n * 17, 120, 16).build());
            n++;
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float parcial) {
        super.render(g, mouseX, mouseY, parcial);
        g.drawCenteredString(font, title, width / 2, 14, 0xFFFFFF);
        InventoryScreen.renderEntityInInventoryFollowsMouse(g, width / 2 - 50, 30, width / 2 + 50,
                height - 20, Math.min(60, height / 4), 0.0625f, mouseX, mouseY, minecraft.player);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
