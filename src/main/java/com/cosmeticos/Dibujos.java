package com.cosmeticos;

import net.minecraft.util.Mth;

// La forma de cada cosmético. Y negativa = arriba, Z negativa = frente.
public class Dibujos {
    static void dibujar(Pintor p, String id, float t, float andar) {
        switch (id) {
            case "auriculares" -> auriculares(p, t);
            case "gafas" -> gafas(p);
            case "capucha" -> capucha(p, t);
            case "mochila" -> mochila(p, t);
            case "bufanda" -> bufanda(p, t, andar);
            case "cola" -> cola(p, t, andar);
            case "nube" -> nube(p, t);
            case "sombrero" -> sombrero(p, t);
            case "corona" -> corona(p, t);
            case "aureola" -> aureola(p, t);
            case "alas_mariposa" -> alas(p, t, andar, MARIPOSA);
            case "alas_dragon" -> alas(p, t, andar, DRAGON);
            default -> { }
        }
    }

    private static void auriculares(Pintor p, float t) {
        int neon = Mth.hsvToRgb((t * 0.01f) % 1f, 0.8f, 1f);
        p.caja(-5.2f, -9.6f, -1.5f, 10.4f, 1.2f, 3, 0x2b2b38);
        p.caja(-3.5f, -10.2f, -1, 7, 0.8f, 2, 0x5a5a6e);
        for (int s = -1; s <= 1; s += 2) {
            p.caja(s * 5f - 0.5f, -9, -1, 1, 4, 2, 0x8d8da0);
            p.caja(s * 5.3f - 0.9f, -6.5f, -2.5f, 1.8f, 5, 5, 0x262633);
            p.caja(s * 4.6f - 0.4f, -6, -2, 0.8f, 4, 4, 0x6b4a3a);
            p.luz(s * 6.4f - 0.2f, -5.8f, -1.8f, 0.4f, 0.6f, 3.6f, neon);
            p.luz(s * 6.4f - 0.2f, -2.8f, -1.8f, 0.4f, 0.6f, 3.6f, neon);
            p.luz(s * 6.4f - 0.2f, -4.4f, -0.6f, 0.4f, 1.2f, 1.2f, neon);
        }
    }

    private static final String[] CORAZON = {".bb.bb.", "bcabaab", "baaaaab", ".baaab.", "..bab..", "...b..."};

    private static void gafas(Pintor p) {
        for (int s = -1; s <= 1; s += 2) {
            pixeles(p, CORAZON, s * 2.2f - 1.75f, -5.4f, -4.9f, 0.5f, 0.4f);
            p.caja(s * 4.4f - 0.2f, -4.6f, -4.7f, 0.4f, 0.5f, 5, 0xd9a441);
        }
        p.caja(-0.7f, -4.6f, -4.8f, 1.4f, 0.4f, 0.4f, 0xf2c14e);
    }

    private static void capucha(Pintor p, float t) {
        p.caja(-4.8f, -9.2f, -4.6f, 9.6f, 1.2f, 9.4f, 0xd96c25);
        p.caja(-4.8f, -8, 3.9f, 9.6f, 8.4f, 1, 0xc75d1c);
        for (int s = -1; s <= 1; s += 2) {
            p.caja(s * 4.5f - 0.5f, -8, -3.5f, 1, 8.2f, 7.6f, 0xce651f);
            p.caja(s * 4.5f - 0.6f, -3, -4.4f, 1.2f, 3.4f, 1.4f, 0xf4ead8);
            p.abrir(s * 3, -9, -0.5f);
            p.girarZ(s * (0.18f + Math.max(0, Mth.sin(t * 0.07f) - 0.9f) * 2));
            p.caja(-1.8f, -2, -0.8f, 3.6f, 2, 1.8f, 0xd96c25);
            p.caja(-1.2f, -3.4f, -0.7f, 2.4f, 1.4f, 1.6f, 0xc75d1c);
            p.caja(-0.6f, -4.4f, -0.6f, 1.2f, 1, 1.4f, 0x3a2418);
            p.caja(-0.9f, -2.4f, -1, 1.8f, 2, 0.3f, 0xf6b8a8);
            p.cerrar();
            p.caja(s * 2.2f - 0.6f, -9.3f, -4.9f, 1.2f, 0.9f, 0.4f, 0x241a16);
        }
        p.caja(-1.5f, -9.5f, -5.6f, 3, 1.2f, 1.4f, 0xf4ead8);
        p.caja(-0.6f, -9.7f, -5.9f, 1.2f, 0.7f, 0.5f, 0x241a16);
    }

    private static void mochila(Pintor p, float t) {
        p.caja(-3.5f, 2, 2.2f, 7, 8.5f, 3.4f, 0x58a83c);
        p.caja(-2.5f, 5.5f, 5.6f, 5, 4, 0.7f, 0xd8ee9a);
        p.caja(-2.2f, 4.6f, 5.6f, 4.4f, 0.4f, 0.5f, 0x2f5a24);
        p.caja(-3.9f, 9.6f, 2.6f, 2, 1.6f, 3, 0x3f8a2e);
        p.caja(1.9f, 9.6f, 2.6f, 2, 1.6f, 3, 0x3f8a2e);
        boolean cerrado = t % 70 < 4;
        for (int s = -1; s <= 1; s += 2) {
            p.caja(s * 2.2f - 1.4f, -0.2f, 2.8f, 2.8f, 2.4f, 2.6f, 0x6cbf48);
            if (cerrado) {
                p.caja(s * 2.2f - 0.9f, 1, 5.4f, 1.8f, 0.3f, 0.3f, 0x1d2b16);
            } else {
                p.caja(s * 2.2f - 1, 0.1f, 5.3f, 2, 1.8f, 0.4f, 0xf7f7ee);
                p.caja(s * 2.2f - 0.5f, 0.5f, 5.6f, 1, 1.1f, 0.3f, 0x14140f);
            }
            p.caja(s * 2.4f - 0.5f, 3.4f, 5.6f, 1, 0.6f, 0.4f, 0xf08aa0);
            p.caja(s * 2.8f - 0.5f, -0.3f, -2.4f, 1, 9, 0.4f, 0x7a5230);
            p.caja(s * 2.8f - 0.5f, -0.4f, -2.4f, 1, 0.4f, 4.8f, 0x7a5230);
        }
    }

    private static void bufanda(Pintor p, float t, float andar) {
        p.caja(-4.6f, -0.6f, -2.9f, 9.2f, 2.4f, 1, 0xb82e3a);
        p.caja(-4.6f, -0.6f, 1.9f, 9.2f, 2.4f, 1, 0xa82833);
        p.caja(-4.8f, -0.5f, -2, 1, 2.2f, 4, 0xb02b37);
        p.caja(3.8f, -0.5f, -2, 1, 2.2f, 4, 0xb02b37);
        p.caja(-4.6f, 0.4f, -3.05f, 9.2f, 0.5f, 0.2f, 0xf2dfb0);
        p.caja(0.6f, 1.6f, -3, 2.4f, 4.6f, 0.7f, 0xb82e3a);
        p.caja(0.6f, 5, -3.1f, 2.4f, 0.6f, 0.9f, 0xf2dfb0);
        // Cola trasera que ondea
        p.abrir(-2, 1, 2.8f);
        for (int i = 0; i < 6; i++) {
            p.girarX(0.08f + andar * 0.18f + Mth.sin(t * 0.18f - i * 0.8f) * 0.12f);
            p.caja(-1.5f, 0, 0, 3, 2.2f, 0.7f, i % 2 == 0 ? 0xb82e3a : 0xf2dfb0);
            p.pose.translate(0, 2 / 16f, 0);
        }
        for (int i = 0; i < 3; i++) p.caja(-1.5f + i * 1.2f, 0, 0.1f, 0.6f, 1.4f, 0.5f, 0x8f1f2a);
        p.cerrar();
    }

    private static void cola(Pintor p, float t, float andar) {
        float[] grosor = {1.8f, 2.8f, 3.6f, 3.8f, 3f, 1.8f};
        int[] color = {0xb9531a, 0xcc631f, 0xdc7228, 0xe07c30, 0xf1dcc0, 0xfbf4e6};
        p.abrir(0, 10.5f, 2);
        for (int i = 0; i < grosor.length; i++) {
            p.girarY(Mth.sin(t * 0.12f - i * 0.6f) * (0.14f + andar * 0.12f));
            p.girarX(i < 2 ? -0.1f : 0.16f);
            float g = grosor[i];
            p.caja(-g / 2, -g / 2, 0, g, g, 2.6f, color[i]);
            if (i > 0 && i < 4) p.caja(-g / 4, -g / 2 - 0.4f, 0.4f, g / 2, 0.5f, 1.8f, 0xa84a16);
            p.pose.translate(0, 0, 2.2f / 16f);
        }
        p.cerrar();
    }

    private static void nube(Pintor p, float t) {
        p.abrir(-10, -7 + Mth.sin(t * 0.1f) * 1.2f, 1);
        p.caja(-3.5f, -1, -2, 7, 3, 4, 0xf4f7fc);
        p.caja(-2.5f, -3, -1.5f, 3.5f, 2.2f, 3, 0xffffff);
        p.caja(0.3f, -2.4f, -1.2f, 2.6f, 1.8f, 2.6f, 0xf9fbff);
        p.caja(-4.8f, -0.2f, -1.4f, 1.8f, 2, 2.8f, 0xe4eaf6);
        p.caja(3, -0.4f, -1.3f, 1.8f, 2.2f, 2.6f, 0xe4eaf6);
        p.caja(-2.8f, 1.8f, -1.6f, 5.6f, 0.8f, 3.2f, 0xbcc8e0);
        for (int s = -1; s <= 1; s += 2) {
            p.caja(s * 1.4f - 0.4f, -0.3f, -2.3f, 0.8f, 1.1f, 0.4f, 0x1e2438);
            p.luz(s * 1.4f - 0.1f, -0.2f, -2.45f, 0.3f, 0.3f, 0.2f, 0xffffff);
            p.caja(s * 2.5f - 0.5f, 0.8f, -2.2f, 1, 0.5f, 0.3f, 0xf7a1b5);
        }
        p.caja(-0.5f, 0.9f, -2.25f, 1, 0.4f, 0.3f, 0x4a3050);
        if (t % 90 < 8) {
            p.luz(-0.2f, 2.8f, 0, 0.8f, 1.6f, 0.6f, 0xffe45c);
            p.luz(-0.8f, 4.2f, 0, 0.8f, 1.6f, 0.6f, 0xffd21f);
        }
        p.cerrar();
    }

    private static void sombrero(Pintor p, float t) {
        p.caja(-7, -8.8f, -7, 14, 1, 14, 0x2e1e46);
        p.caja(-7.3f, -8.6f, -4, 14.6f, 0.6f, 8, 0x251838);
        p.caja(-4.4f, -11, -4.4f, 8.8f, 2.4f, 8.8f, 0x3a2759);
        p.caja(-4.6f, -10.2f, -4.6f, 9.2f, 1.2f, 9.2f, 0x8a3fa8);
        p.luz(-1.2f, -10.5f, -4.9f, 2.4f, 1.8f, 0.3f, 0xffc93c);
        p.caja(-0.5f, -10, -5.1f, 1, 0.8f, 0.2f, 0x3a2759);
        p.abrir(0, -11, 0);
        float[] ancho = {6.8f, 5f, 3.4f, 2f, 1.1f};
        for (float a : ancho) {
            p.girarX(0.13f);
            p.girarZ(0.05f);
            p.caja(-a / 2, -2.4f, -a / 2, a, 2.6f, a, 0x382556);
            p.pose.translate(0, -2.2f / 16f, 0);
        }
        p.luz(-0.7f, -1.2f, -0.7f, 1.4f, 1.4f, 1.4f, Mth.sin(t * 0.15f) > 0 ? 0xfff2a0 : 0xffd84a);
        p.cerrar();
    }

    private static void corona(Pintor p, float t) {
        for (int s = -1; s <= 1; s += 2) {
            p.caja(-4.5f, -10, s * 4.2f - 0.4f, 9, 1.8f, 0.8f, 0xf2bd33);
            p.caja(s * 4.2f - 0.4f, -10, -3.8f, 0.8f, 1.8f, 7.6f, 0xe0a826);
            for (int i = -1; i <= 1; i++) {
                float h = i == 0 ? 2.6f : 1.8f;
                p.caja(i * 3.6f - 0.6f, -10 - h, s * 4.2f - 0.35f, 1.2f, h, 0.7f, 0xffd04a);
                p.luz(i * 3.6f - 0.4f, -10.8f - h, s * 4.2f - 0.35f, 0.8f, 0.8f, 0.7f, 0x9ee7ff);
            }
        }
        p.luz(-0.8f, -9.8f, -5, 1.6f, 1.4f, 0.4f, 0xe0408f);
        int[] gemas = {0x66e0ff, 0xc77dff, 0xff7ac8, 0x8affb0, 0xffe066};
        for (int i = 0; i < gemas.length; i++) {
            float a = t * 0.06f + i * Mth.TWO_PI / gemas.length;
            p.abrir(Mth.cos(a) * 7, -13 + Mth.sin(t * 0.1f + i) * 0.8f, Mth.sin(a) * 7);
            p.girarY(t * 0.1f);
            p.girarZ(0.78f);
            p.luz(-0.6f, -0.6f, -0.6f, 1.2f, 1.2f, 1.2f, gemas[i]);
            p.cerrar();
        }
    }

    private static void aureola(Pintor p, float t) {
        p.abrir(0, -12 + Mth.sin(t * 0.08f) * 0.6f, 0);
        p.girarY(t * 0.02f);
        for (int i = 0; i < 20; i++) {
            p.abrir(0, 0, 0);
            p.girarY(i * Mth.TWO_PI / 20);
            p.luz(-0.9f, -0.5f, 4.4f, 1.8f, 1, 1.1f, i % 5 == 0 ? 0xfffbe0 : 0xffd858);
            p.cerrar();
        }
        p.cerrar();
    }

    // n = borde, a y b = colores, c = brillante, . = vacío
    private static final String[] MARIPOSA = {
            "......nnnn..", "....nnaaaan.", "..nnaacaaaan", ".naaabbbacan", "naabbppbbaan",
            "nabbpcpbbaan", ".nbbbbbbaan.", "..nnbbbnnn..", ".naabbbaan..", ".nacappaan..",
            "..naapcaan..", "...nnaann...", ".....nn....."};
    private static final String[] DRAGON = {
            "......hh......", "....hhrrhhh...", "..hhrrhrrrrhh.", ".hrrrhrrhrrrrh", "hrrrhrrrrhrrrh",
            "hrrhrrrrrrhrrh", "hrhrrrhrrrrhrh", "hhrrr.hrr.rrhh", "hrr...hr...rrh", "h.....h.....rh",
            "............h."};

    private static void alas(Pintor p, float t, float andar, String[] forma) {
        float rapidez = forma == MARIPOSA ? 0.25f : 0.14f;
        float abrir = 0.4f + Mth.sin(t * (rapidez + andar * 0.2f)) * 0.35f;
        for (int s = -1; s <= 1; s += 2) {
            p.abrir(s * 0.8f, 0, 2.6f);
            p.girarY(-s * abrir);
            pixeles(p, forma, 0, -5, 0, 1.15f * s, 0.5f);
            p.cerrar();
        }
    }

    // Dibuja un diseño de píxeles con volumen; si "paso" es negativo, lo espeja
    private static void pixeles(Pintor p, String[] filas, float x, float y, float z, float paso, float grosor) {
        float lado = Math.abs(paso);
        for (int f = 0; f < filas.length; f++) {
            for (int c = 0; c < filas[f].length(); c++) {
                char k = filas[f].charAt(c);
                if (k == '.') continue;
                float px = paso > 0 ? x + c * lado : x - (c + 1) * lado;
                float py = y + f * lado;
                // Variación de tono para que no se vea liso
                int v = ((c * 7 + f * 13) % 5) * 0x060606;
                if (k == 'c') {
                    p.luz(px, py, z - 0.1f, lado, lado, grosor + 0.2f, filas == CORAZON ? 0xffffff : 0xeaffff);
                } else {
                    int base = switch (k) {
                        case 'n' -> 0x1b1636;
                        case 'a' -> filas == CORAZON ? 0xe8487c : 0x3fc9e8;
                        case 'b' -> filas == CORAZON ? 0xb01f58 : 0x3566d6;
                        case 'p' -> 0x9a4fd6;
                        case 'h' -> 0x2a1a1e;
                        default -> 0x8e2430;
                    };
                    p.caja(px, py, z, lado, lado, grosor, base + v);
                }
            }
        }
    }
}
