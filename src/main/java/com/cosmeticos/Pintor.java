package com.cosmeticos;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

// Dibuja cubos de colores con textura granulada. Medidas en píxeles.
public class Pintor {
    private static final ResourceLocation GRANO = CosmeticosMod.id("textures/block/grano.png");
    private static final int LUZ_PLENA = 0xF000F0;

    public final PoseStack pose;
    private final MultiBufferSource buffers;
    private final int luz;

    public Pintor(PoseStack pose, MultiBufferSource buffers, int luz) {
        this.pose = pose;
        this.buffers = buffers;
        this.luz = luz;
    }

    public void abrir(float x, float y, float z) {
        pose.pushPose();
        pose.translate(x / 16f, y / 16f, z / 16f);
    }

    public void cerrar() {
        pose.popPose();
    }

    public void girarX(float rad) {
        pose.mulPose(Axis.XP.rotation(rad));
    }

    public void girarY(float rad) {
        pose.mulPose(Axis.YP.rotation(rad));
    }

    public void girarZ(float rad) {
        pose.mulPose(Axis.ZP.rotation(rad));
    }

    // Cubo normal, con degradado (más oscuro abajo)
    public void caja(float x, float y, float z, float ancho, float alto, float fondo, int color) {
        dibujar(RenderType.entityCutoutNoCull(GRANO), x, y, z, ancho, alto, fondo,
                0xFF000000 | color, 0xFF000000 | oscurecer(color), luz);
    }

    // Cubo que brilla en la oscuridad, con halo
    public void luz(float x, float y, float z, float ancho, float alto, float fondo, int color) {
        dibujar(RenderType.entityCutoutNoCull(GRANO), x, y, z, ancho, alto, fondo,
                0xFF000000 | color, 0xFF000000 | color, LUZ_PLENA);
        float h = 0.35f;
        dibujar(RenderType.entityTranslucentEmissive(GRANO), x - h, y - h, z - h,
                ancho + 2 * h, alto + 2 * h, fondo + 2 * h,
                0x45000000 | color, 0x45000000 | color, LUZ_PLENA);
    }

    private static int oscurecer(int c) {
        int r = (int) (((c >> 16) & 255) * 0.72f);
        int g = (int) (((c >> 8) & 255) * 0.72f);
        int b = (int) ((c & 255) * 0.78f);
        return r << 16 | g << 8 | b;
    }

    private void dibujar(RenderType tipo, float x, float y, float z, float w, float h, float d,
                         int arriba, int abajo, int brillo) {
        VertexConsumer vc = buffers.getBuffer(tipo);
        float a = x / 16f, b = y / 16f, c = z / 16f;
        float e = (x + w) / 16f, f = (y + h) / 16f, g = (z + d) / 16f;
        // En el modelo, Y crece hacia abajo: "b" es la parte de arriba
        cara(vc, brillo, 0, -1, 0, w, d, new float[][]{{a, b, c}, {e, b, c}, {e, b, g}, {a, b, g}},
                arriba, arriba);
        cara(vc, brillo, 0, 1, 0, w, d, new float[][]{{a, f, g}, {e, f, g}, {e, f, c}, {a, f, c}},
                abajo, abajo);
        cara(vc, brillo, 0, 0, -1, w, h, new float[][]{{a, b, c}, {e, b, c}, {e, f, c}, {a, f, c}},
                arriba, abajo);
        cara(vc, brillo, 0, 0, 1, w, h, new float[][]{{e, b, g}, {a, b, g}, {a, f, g}, {e, f, g}},
                arriba, abajo);
        cara(vc, brillo, -1, 0, 0, d, h, new float[][]{{a, b, g}, {a, b, c}, {a, f, c}, {a, f, g}},
                arriba, abajo);
        cara(vc, brillo, 1, 0, 0, d, h, new float[][]{{e, b, c}, {e, b, g}, {e, f, g}, {e, f, c}},
                arriba, abajo);
    }

    private void cara(VertexConsumer vc, int brillo, float nx, float ny, float nz, float ancho, float alto,
                      float[][] v, int color1, int color2) {
        float u = Math.max(ancho, 1f) / 16f;
        float t = Math.max(alto, 1f) / 16f;
        float[][] uv = {{0, 0}, {u, 0}, {u, t}, {0, t}};
        PoseStack.Pose p = pose.last();
        for (int i = 0; i < 4; i++) {
            vc.addVertex(p, v[i][0], v[i][1], v[i][2])
                    .setColor(i < 2 ? color1 : color2)
                    .setUv(uv[i][0], uv[i][1])
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(brillo)
                    .setNormal(p, nx, ny, nz);
        }
    }
}
