package twentyoneh.ru.testmod.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import org.apache.logging.log4j.core.config.builder.api.ComponentBuilder;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import twentyoneh.ru.testmod.ui.MessageScreen;

public class TestmodClient implements ClientModInitializer {
    private static KeyMapping OPEN_KEY;

    @Override
    public void onInitializeClient() {
        OPEN_KEY = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.testmod.open",
                GLFW.GLFW_KEY_P,
                "key.categories.misc"
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (OPEN_KEY.consumeClick()) {
                if (client.player != null) client.setScreen(new MessageScreen(Component.literal("ProtoChat")));
            }
        });
    }
}
