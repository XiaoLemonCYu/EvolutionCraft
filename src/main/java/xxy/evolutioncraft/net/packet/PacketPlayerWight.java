package xxy.evolutioncraft.net.packet;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import xxy.evolutioncraft.entity.player.PlayerWightProvider;

import java.util.function.Supplier;

public class PacketPlayerWight {
    private final float wight;

    public PacketPlayerWight(float wight) {
        this.wight = wight;
    }
    public static void handle(PacketPlayerWight msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            // 客户端更新数据
            Minecraft.getInstance().player.getCapability(PlayerWightProvider.W).ifPresent(data -> {
                data.setWight(msg.getWight());
            });
        });
        ctx.get().setPacketHandled(true);
    }
    public static void encode(PacketPlayerWight msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.wight);
    }

    public static PacketPlayerWight decode(FriendlyByteBuf buf) {
        return new PacketPlayerWight(buf.readFloat());
    }

    public float getWight() {
        return wight;
    }
}
