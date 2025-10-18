package xxy.evolutioncraft.net.packet;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import org.apache.commons.lang3.tuple.Pair;
import xxy.evolutioncraft.entity.player.DiseaseProvider;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;

public class PacketDisease {
    private final Map<String, Pair<byte[],int[]>> disease;
    private final java.util.UUID UUID;

    public java.util.UUID getUUID() {
        return UUID;
    }

    public PacketDisease(Map<String, Pair<byte[],int[]>> disease, UUID uuid) {
        this.disease = disease;
        UUID = uuid;
    }
    public static void encode(PacketDisease packet, FriendlyByteBuf buf) {
        buf.writeMap(packet.disease,
                (buffer, key) -> buffer.writeUtf(key),
                (buffer, pair) -> {
                    buffer.writeByteArray(pair.getLeft());
                    buffer.writeVarIntArray(pair.getRight());
                });
        buf.writeUUID(packet.getUUID());
    }

    public static PacketDisease decode(FriendlyByteBuf buf) {
        Map<String, Pair<byte[], int[]>> map = buf.readMap(
                FriendlyByteBuf::readUtf,
                buffer -> Pair.of(
                        buffer.readByteArray(),
                        buffer.readVarIntArray()
                )
        );
        return new PacketDisease(map,buf.readUUID());
    }

    public Map<String, Pair<byte[], int[]>> getDisease() {
        return disease;
    }

    public static void handle(PacketDisease msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null && player.getUUID().equals(msg.UUID)) {
                player.getCapability(DiseaseProvider.capability).ifPresent(data -> {
                    // 将数据存入capability
                    data.setDisease(msg.getDisease());
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
