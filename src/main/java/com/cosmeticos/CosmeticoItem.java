package com.cosmeticos;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class CosmeticoItem extends Item {
    public final String id;
    public final Ranura ranura;

    public CosmeticoItem(String id, Ranura ranura) {
        super(new Item.Properties().stacksTo(1));
        this.id = id;
        this.ranura = ranura;
    }

    // Clic derecho: se equipa directamente
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player instanceof ServerPlayer sp) {
            int hueco = hand == InteractionHand.MAIN_HAND ? sp.getInventory().selected : 40;
            Guardado.equipar(sp, hueco);
        }
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
    }
}
