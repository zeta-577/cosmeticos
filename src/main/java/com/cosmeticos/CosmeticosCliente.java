package com.cosmeticos;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import org.lwjgl.glfw.GLFW;

public class CosmeticosCliente implements ClientModInitializer {
    static final Map<Integer, List<String>> PUESTOS = new HashMap<>();
    private static float tiempo = 0;

    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(Red.Estado.TIPO, (estado, ctx) -> {
            PUESTOS.put(estado.entidad(), estado.ids());
            if (ctx.client().screen instanceof Armario armario) armario.actualizar();
        });
        ClientPlayConnectionEvents.DISCONNECT.register((h, mc) -> PUESTOS.clear());

        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((tipo, render, ayuda, ctx) -> {
            if (render instanceof PlayerRenderer jugador) ayuda.register(new Capa(jugador));
        });

        // Los objetos se ven en 3D también en el inventario y en la mano
        CosmeticosMod.COSMETICOS.values().forEach(item ->
                BuiltinItemRendererRegistry.INSTANCE.register(item,
                        (stack, modo, pose, buffers, luz, overlay) -> objeto(item.id, pose, buffers, luz)));

        KeyMapping tecla = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.cosmeticos.armario", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_K, "category.cosmeticos"));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (!mc.isPaused()) tiempo++;
            while (tecla.consumeClick()) {
                if (mc.player != null && mc.screen == null) mc.setScreen(new Armario());
            }
            if (mc.level == null || mc.isPaused()) return;
            // La nube a veces llueve
            for (Player pl : mc.level.players()) {
                List<String> ids = PUESTOS.get(pl.getId());
                if (ids == null || !ids.contains("nube") || pl.isInvisible() || tiempo % 200 > 60) continue;
                float giro = pl.yBodyRot * ((float) Math.PI / 180f);
                // Lado derecho del jugador
                double x = pl.getX() - Math.cos(giro) * 0.62 + (pl.getRandom().nextDouble() - 0.5) * 0.3;
                double z = pl.getZ() - Math.sin(giro) * 0.62 + (pl.getRandom().nextDouble() - 0.5) * 0.3;
                mc.level.addParticle(ParticleTypes.FALLING_WATER, x, pl.getY() + 1.75, z, 0, 0, 0);
            }
        });
    }

    private static float ahora() {
        return tiempo + net.minecraft.client.Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false);
    }

    private static void objeto(String id, PoseStack pose, MultiBufferSource buffers, int luz) {
        // centro x, y, z y tamaño de cada modelo, en píxeles
        float[] m = switch (id) {
            case "auriculares" -> new float[]{0, -6, 0, 14};
            case "gafas" -> new float[]{0, -4, -4, 10};
            case "capucha" -> new float[]{0, -6, 0, 16};
            case "mochila" -> new float[]{0, 5, 2, 14};
            case "bufanda" -> new float[]{0, 5, 0, 15};
            case "cola" -> new float[]{0, 9, 8, 16};
            case "nube" -> new float[]{-10, -7, 1, 11};
            case "sombrero" -> new float[]{0, -15, 2, 19};
            case "corona" -> new float[]{0, -11, 0, 16};
            case "aureola" -> new float[]{0, -12, 0, 12};
            default -> new float[]{0, 2, 4, 32};
        };
        boolean trasero = id.equals("mochila") || id.equals("cola") || id.startsWith("alas");
        pose.pushPose();
        pose.translate(0.5, 0.5, 0.5);
        float k = 14f / m[3];
        pose.scale(k, -k, -k);
        if (trasero) pose.mulPose(Axis.YP.rotationDegrees(180));
        pose.translate(-m[0] / 16f, -m[1] / 16f, -m[2] / 16f);
        Dibujos.dibujar(new Pintor(pose, buffers, luz), id, ahora(), 0);
        pose.popPose();
    }

    static class Capa extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
        Capa(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> padre) {
            super(padre);
        }

        @Override
        public void render(PoseStack pose, MultiBufferSource buffers, int luz, AbstractClientPlayer jugador,
                           float paso, float fuerza, float parcial, float edad, float giro, float inclinacion) {
            List<String> ids = PUESTOS.get(jugador.getId());
            if (ids == null || jugador.isInvisible()) return;
            for (int i = 0; i < ids.size() && i < Ranura.values().length; i++) {
                if (ids.get(i).isEmpty()) continue;
                pose.pushPose();
                Ranura r = Ranura.values()[i];
                if (r == Ranura.CABEZA || r == Ranura.CARA) getParentModel().head.translateAndRotate(pose);
                else if (r != Ranura.COMPA) getParentModel().body.translateAndRotate(pose);
                Dibujos.dibujar(new Pintor(pose, buffers, luz), ids.get(i), edad, Math.min(fuerza, 1f));
                pose.popPose();
            }
        }
    }
}
