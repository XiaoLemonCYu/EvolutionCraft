package xxy.evolutioncraft.net.packet;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import xxy.evolutioncraft.entity.player.ThirstProvider;

import java.util.function.Supplier;

public class PacketThirst {
    private final float thirst;

    public PacketThirst(float thirst) {
        this.thirst = thirst;
    }
    public  PacketThirst(FriendlyByteBuf buf) {
        this.thirst = buf.readFloat();
    }
    public static void handle(PacketThirst msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            // 客户端更新数据
            Minecraft.getInstance().player.getCapability(ThirstProvider.ThirstManager).ifPresent(data -> {
                data.setThirst(msg.thirst);
            });
        });
        ctx.get().setPacketHandled(true);
    }
    public static void encode(PacketThirst msg, FriendlyByteBuf buf) {
        buf.writeFloat(msg.thirst);
    }

    public static PacketThirst decode(FriendlyByteBuf buf) {
        return new PacketThirst(buf.readFloat());
    }



}
