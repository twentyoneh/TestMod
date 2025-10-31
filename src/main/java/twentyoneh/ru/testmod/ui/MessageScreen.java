package twentyoneh.ru.testmod.ui;

import com.google.protobuf.Message;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import twentyoneh.ru.testmod.net.NetworkConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import io.netty.buffer.Unpooled;

public class MessageScreen extends Screen {
    private EditBox input;
    private Button sendBtn;

    public MessageScreen(Component title) { super(title); }

    @Override
    protected void init() {
        int w = this.width, h = this.height;
        int boxW = Math.min(300, w - 40);
        input = new EditBox(this.font, (w - boxW) / 2, h / 2 - 10, boxW, 20, Component.literal("message"));
        input.setMaxLength(256);
        addRenderableWidget(input);

        sendBtn = Button.builder(Component.literal("Send"), b -> send())
                .bounds((w - 80) / 2, h / 2 + 20, 80, 20).build();
        addRenderableWidget(sendBtn);

        setInitialFocus(input);
    }

    private void send() {
        String text = input.getValue();
        if (text == null) text = "";
        try {
            Message msg = Message.Builder.merge;
            byte[] bytes = msg.toByteArray();
            FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
            buf.writeByteArray(bytes);
            ClientPlayNetworking.send(buf);
            Minecraft.getInstance().setScreen(null); // закрыть экран
        } catch (Exception e) {
            System.err.println("[TestMod] Failed to send message: " + e);
        }
    }
}
