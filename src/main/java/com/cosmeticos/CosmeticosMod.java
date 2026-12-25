package com.cosmeticos;

import com.google.common.collect.ImmutableSet;
import java.util.LinkedHashMap;
import java.util.Map;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.world.poi.PointOfInterestHelper;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class CosmeticosMod implements ModInitializer {
    public static final Map<String, CosmeticoItem> COSMETICOS = new LinkedHashMap<>();

    public static final Block TOCADOR = new TocadorBlock(BlockBehaviour.Properties.of()
            .strength(2f).sound(SoundType.WOOD).noOcclusion().lightLevel(s -> 9));
    public static final ResourceKey<PoiType> POI =
            ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, id("tocador"));
    public static final VillagerProfession ESTILISTA = new VillagerProfession("estilista",
            p -> p.is(POI), p -> p.is(POI), ImmutableSet.of(), ImmutableSet.of(),
            SoundEvents.VILLAGER_WORK_LEATHERWORKER);

    static {
        nuevo("auriculares", Ranura.CABEZA);
        nuevo("gafas", Ranura.CARA);
        nuevo("capucha", Ranura.CABEZA);
        nuevo("mochila", Ranura.ESPALDA);
        nuevo("bufanda", Ranura.CUELLO);
        nuevo("cola", Ranura.CINTURA);
        nuevo("nube", Ranura.COMPA);
        nuevo("sombrero", Ranura.CABEZA);
        nuevo("corona", Ranura.CABEZA);
        nuevo("aureola", Ranura.CABEZA);
        nuevo("alas_mariposa", Ranura.ESPALDA);
        nuevo("alas_dragon", Ranura.ESPALDA);
    }

    private static void nuevo(String id, Ranura ranura) {
        COSMETICOS.put(id, new CosmeticoItem(id, ranura));
    }

    @Override
    public void onInitialize() {
        COSMETICOS.forEach((n, item) -> Registry.register(BuiltInRegistries.ITEM, id(n), item));
        Item tocador = new BlockItem(TOCADOR, new Item.Properties());
        Registry.register(BuiltInRegistries.BLOCK, id("tocador"), TOCADOR);
        Registry.register(BuiltInRegistries.ITEM, id("tocador"), tocador);
        PointOfInterestHelper.register(id("tocador"), 1, 1, TOCADOR);
        Registry.register(BuiltInRegistries.VILLAGER_PROFESSION, id("estilista"), ESTILISTA);

        Guardado.registrar();
        Tienda.registrar();

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(e -> {
            e.accept(tocador);
            COSMETICOS.values().forEach(e::accept);
        });
    }

    public static ResourceLocation id(String nombre) {
        return ResourceLocation.fromNamespaceAndPath("cosmeticos", nombre);
    }
}
