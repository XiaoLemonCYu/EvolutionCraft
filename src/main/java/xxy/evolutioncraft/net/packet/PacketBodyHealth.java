package xxy.evolutioncraft.net.packet;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import xxy.evolutioncraft.entity.player.BodyHealth;
import xxy.evolutioncraft.entity.player.BodyHealthProvider;
import xxy.evolutioncraft.entity.player.PlayerWightProvider;

import java.util.UUID;
import java.util.function.Supplier;

public class PacketBodyHealth {
    private final float[] bodyHealth;
    private final UUID uuid;

    public PacketBodyHealth(float[] bodyHealth,UUID uuid) {
        this.bodyHealth = bodyHealth;
        this.uuid = uuid;
    }

    public UUID getUuid() {
        return uuid;
    }

    public static void handle(PacketBodyHealth msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null && player.getUUID().equals(msg.uuid)) {
                player.getCapability(BodyHealthProvider.bh).ifPresent(data -> {
                    if (msg.bodyHealth.length == 6) {
                        data.setHead(msg.bodyHealth[0]);
                        data.setBody(msg.bodyHealth[1]);
                        data.setLeft_arm(msg.bodyHealth[2]);
                        data.setRight_arm(msg.bodyHealth[3]);
                        data.setLeft_leg(msg.bodyHealth[4]);
                        data.setRight_leg(msg.bodyHealth[5]);
                    }else {
                        data.setHead(BodyHealth.MAX_IM);
                        data.setBody(BodyHealth.MAX_IM);
                        data.setLeft_leg(BodyHealth.MAX_UN);
                        data.setRight_leg(BodyHealth.MAX_UN);
                        data.setRight_arm(BodyHealth.MAX_UN);
                        data.setLeft_arm(BodyHealth.MAX_UN);
                    }
                });

            }
            // 客户端更新数据

        });
        ctx.get().setPacketHandled(true);
    }
    public static void encode(PacketBodyHealth msg, FriendlyByteBuf buf) {
        buf.writeUUID(msg.uuid);
        for (float f : msg.bodyHealth) {
            buf.writeFloat(f);
        }
    }

    public static PacketBodyHealth decode(FriendlyByteBuf buf) {
        float[] health = new float[6];
        for (int i = 0;i<health.length;i++) {
            health[i] = buf.readFloat();
        }
        return new PacketBodyHealth(health,buf.readUUID());
    }

    public float[] getBodyHealth() {
        return bodyHealth;
    }

}
