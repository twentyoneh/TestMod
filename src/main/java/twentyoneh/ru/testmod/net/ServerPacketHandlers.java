package twentyoneh.ru.testmod.net;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;

import java.util.UUID;

public final class ServerPacketHandlers {
    public static void register() {
        ServerPlayNetworking.registerGlobalReceiver(NetworkConstants.CHANNEL_MESSAGE, (server, player, handler, buf, responseSender) -> {
            byte[] data = buf.readByteArray();
            server.execute(() -> handle(player, data));
        });
    }

    private static void handle(ServerPlayer player, byte[] data) {
        try {
            MessageOuterClass.Message msg = MessageOuterClass.Message.parseFrom(data);
            UUID uuid = player.getUUID();
            String text = msg.getText();
            Database.insertMessage(uuid, text);
        } catch (Exception e) {
            System.err.println("[TestMod] Failed to process message: " + e);
        }
    }
}
