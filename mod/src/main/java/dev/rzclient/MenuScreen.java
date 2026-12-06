package dev.rzclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

final class MenuScreen extends Screen {
    MenuScreen() { super(Text.literal("RzClient")); }

    @Override
    protected void init() {
        int y = height / 2 - 70;
        for (Modulo m : Modulo.values()) {
            addDrawableChild(ButtonWidget.builder(etiqueta(m), boton -> {
                m.activo = !m.activo;
                boton.setMessage(etiqueta(m));
                Config.guardar();
            }).dimensions(width / 2 - 100, y, 200, 20).build());
            y += 24;
        }
    }

    private static Text etiqueta(Modulo m) {
        return Text.literal(m.nombre + ": " + (m.activo ? "§aSí" : "§cNo"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 90, 0xFFC084FC);
    }

    @Override
    public boolean shouldPause() { return false; }
}
