package dev.rzclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class RzClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Config.cargar();

        KeyBinding menu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Abrir menú de RzClient", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, "RzClient"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menu.wasPressed()) client.setScreen(new MenuScreen());
            if (Modulo.SPRINT.activo && client.player != null
                    && client.currentScreen == null && client.options.forwardKey.isPressed()) {
                client.player.setSprinting(!client.player.isSneaking()
                        && !client.player.isUsingItem()
                        && !client.player.horizontalCollision
                        && client.player.getHungerManager().getFoodLevel() > 6);
            }
        });

        Hud hud = new Hud();
        HudRenderCallback.EVENT.register((context, delta) -> hud.dibujar(context));
    }
}
