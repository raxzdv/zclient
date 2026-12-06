package dev.rzclient;

import java.util.ArrayDeque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

final class Hud {
    private final Clics izquierdo = new Clics(GLFW.GLFW_MOUSE_BUTTON_LEFT);
    private final Clics derecho = new Clics(GLFW.GLFW_MOUSE_BUTTON_RIGHT);

    void dibujar(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        long ventana = mc.getWindow().getHandle();
        boolean jugando = mc.currentScreen == null;
        int cpsIzq = izquierdo.contar(ventana, jugando);
        int cpsDer = derecho.contar(ventana, jugando);
        if (mc.options.hudHidden) return;

        int y = 4;
        if (Modulo.FPS.activo) y = linea(ctx, mc, "FPS: " + mc.getCurrentFps(), y);
        if (Modulo.CPS.activo) y = linea(ctx, mc, "CPS: " + cpsIzq + " | " + cpsDer, y);
        if (Modulo.COORDENADAS.activo) {
            y = linea(ctx, mc, String.format("XYZ: %.1f %.1f %.1f",
                    mc.player.getX(), mc.player.getY(), mc.player.getZ()), y);
        }
        if (Modulo.PING.activo && mc.getNetworkHandler() != null) {
            PlayerListEntry yo = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            if (yo != null) y = linea(ctx, mc, "Ping: " + yo.getLatency() + " ms", y);
        }
        if (Modulo.TECLAS.activo) {
            y += 4;
            tecla(ctx, mc, "W", mc.options.forwardKey, 26, y, 20);
            tecla(ctx, mc, "A", mc.options.leftKey, 4, y + 22, 20);
            tecla(ctx, mc, "S", mc.options.backKey, 26, y + 22, 20);
            tecla(ctx, mc, "D", mc.options.rightKey, 48, y + 22, 20);
            tecla(ctx, mc, "ESPACIO", mc.options.jumpKey, 4, y + 44, 64);
        }
    }

    private int linea(DrawContext ctx, MinecraftClient mc, String texto, int y) {
        ctx.fill(4, y, 8 + mc.textRenderer.getWidth(texto), y + 12, 0x90000000);
        ctx.drawText(mc.textRenderer, texto, 6, y + 2, 0xFFFFFFFF, true);
        return y + 14;
    }

    private void tecla(DrawContext ctx, MinecraftClient mc, String texto, KeyBinding k,
                       int x, int y, int ancho) {
        ctx.fill(x, y, x + ancho, y + 20, k.isPressed() ? 0xC0A855F7 : 0x90000000);
        ctx.drawText(mc.textRenderer, texto,
                x + (ancho - mc.textRenderer.getWidth(texto)) / 2, y + 6, 0xFFFFFFFF, true);
    }

    /** Clics del último segundo, detectados en cada fotograma. */
    private static final class Clics {
        private final int boton;
        private final ArrayDeque<Long> momentos = new ArrayDeque<>();
        private boolean antes;

        Clics(int boton) { this.boton = boton; }

        int contar(long ventana, boolean jugando) {
            long ahora = System.currentTimeMillis();
            boolean pulsado = GLFW.glfwGetMouseButton(ventana, boton) == GLFW.GLFW_PRESS;
            if (jugando && pulsado && !antes) momentos.add(ahora);
            antes = pulsado;
            while (!momentos.isEmpty() && ahora - momentos.peek() > 1000) momentos.remove();
            return momentos.size();
        }
    }
}
